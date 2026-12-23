package com.tiston.automaticnumbersaver.plugin

import android.Manifest
import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import androidx.activity.result.ActivityResult
import androidx.core.content.FileProvider
import androidx.core.content.pm.PackageInfoCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.getcapacitor.JSArray
import com.getcapacitor.JSObject
import com.getcapacitor.Plugin
import com.getcapacitor.PluginCall
import com.getcapacitor.PluginMethod
import com.getcapacitor.annotation.ActivityCallback
import com.getcapacitor.annotation.CapacitorPlugin
import com.getcapacitor.annotation.Permission
import com.getcapacitor.annotation.PermissionCallback
import com.tiston.automaticnumbersaver.MainActivity
import com.tiston.automaticnumbersaver.backup.BackupFormat
import com.tiston.automaticnumbersaver.data.ContactEntity
import com.tiston.automaticnumbersaver.data.DiaryRepository
import com.tiston.automaticnumbersaver.export.ExportFormat
import com.tiston.automaticnumbersaver.export.ExportFormats
import com.tiston.automaticnumbersaver.util.CallLogScanner
import com.tiston.automaticnumbersaver.util.DiaryEvents
import com.tiston.automaticnumbersaver.worker.CallLogScanWorker
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.concurrent.Executors

// The bridge between the web UI (www/js/app.js) and the native code.
@CapacitorPlugin(
    name = "DiaryNative",
    permissions = [
        Permission(alias = "phoneState", strings = [Manifest.permission.READ_PHONE_STATE]),
        Permission(alias = "callLog", strings = [Manifest.permission.READ_CALL_LOG])
    ]
)
class DiaryNativePlugin : Plugin() {

    // Database and file work never runs on the main thread.
    private val executor = Executors.newSingleThreadExecutor()

    // The backup the user picked, waiting for confirmation.
    @Volatile
    private var pendingRestore: BackupFormat.Parsed? = null

    override fun load() {
        super.load()
        DiaryEvents.setListener { notifyListeners("diaryChanged", JSObject()) }
        executor.execute {
            try {
                deleteOldExports()
            } catch (e: Exception) {
                // Old export files are cleaned up next time.
            }
        }
    }

    fun emitBackPressed() {
        notifyListeners("backPressed", JSObject())
    }

    // ---------- diary list ----------

    @PluginMethod
    fun getContacts(call: PluginCall) {
        val query = call.getString("query", "") ?: ""
        val limit = (call.getInt("limit", DEFAULT_PAGE_SIZE) ?: DEFAULT_PAGE_SIZE).coerceIn(1, MAX_LIMIT)
        val offset = (call.getInt("offset", 0) ?: 0).coerceAtLeast(0)

        executor.execute {
            try {
                val page = DiaryRepository.search(context, query, limit, offset)
                val items = JSArray()
                for (contact in page.contacts) items.put(contactToJs(contact))
                val result = JSObject()
                result.put("contacts", items)
                result.put("matchCount", page.matchCount)
                result.put("totalCount", page.totalCount)
                call.resolve(result)
            } catch (e: Exception) {
                call.reject("Could not read the diary: ${e.message}", e)
            }
        }
    }

    @PluginMethod
    fun getMatchingIds(call: PluginCall) {
        val query = call.getString("query", "") ?: ""
        executor.execute {
            try {
                val array = JSArray()
                for (id in DiaryRepository.searchIds(context, query)) array.put(id)
                val result = JSObject()
                result.put("ids", array)
                call.resolve(result)
            } catch (e: Exception) {
                call.reject("Could not select all: ${e.message}", e)
            }
        }
    }

    @PluginMethod
    fun renameContact(call: PluginCall) {
        val id = call.getLong("id")
        if (id == null) {
            call.reject("Missing id.")
            return
        }
        val name = call.getString("name", "") ?: ""
        executor.execute {
            try {
                val updated = DiaryRepository.rename(context, id, name)
                if (updated == null) call.reject("This entry no longer exists.") else call.resolve(contactToJs(updated))
            } catch (e: Exception) {
                call.reject("Could not rename: ${e.message}", e)
            }
        }
    }

    @PluginMethod
    fun deleteContact(call: PluginCall) {
        val id = call.getLong("id")
        if (id == null) {
            call.reject("Missing id.")
            return
        }
        executor.execute {
            try {
                val result = JSObject()
                result.put("deleted", DiaryRepository.delete(context, id))
                call.resolve(result)
            } catch (e: Exception) {
                call.reject("Could not delete: ${e.message}", e)
            }
        }
    }

    // ---------- call, SMS, WhatsApp ----------

    @PluginMethod
    fun openDialer(call: PluginCall) {
        val phone = validPhone(call) ?: return
        launch(call, Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone")), "No phone app found on this device.")
    }

    @PluginMethod
    fun openSms(call: PluginCall) {
        val phone = validPhone(call) ?: return
        launch(call, Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:$phone")), "No SMS app found on this device.")
    }

    @PluginMethod
    fun openWhatsApp(call: PluginCall) {
        val phone = validPhone(call) ?: return
        val url = "https://wa.me/" + phone.substring(1)
        for (packageName in WHATSAPP_PACKAGES) {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                .setPackage(packageName)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            try {
                context.startActivity(intent)
                call.resolve()
                return
            } catch (e: ActivityNotFoundException) {
                // Try the next WhatsApp package.
            }
        }
        call.reject("WhatsApp is not installed on this phone.")
    }

    // ---------- share ----------

    @PluginMethod
    fun shareContacts(call: PluginCall) {
        val formats = ExportFormat.fromKey(call.getString("format", "vcf"))
        if (formats == null) {
            call.reject("Unknown format.")
            return
        }
        val shareAll = call.getBoolean("all", false) == true
        val idsArray = call.getArray("ids")

        executor.execute {
            try {
                val contacts = if (shareAll) {
                    DiaryRepository.getAll(context)
                } else {
                    DiaryRepository.getByIds(context, readIds(idsArray))
                }
                if (contacts.isEmpty()) {
                    call.reject("There are no entries to share.")
                    return@execute
                }
                openChooser(call, writeExportFiles(formats, contacts), formats, contacts.size)
            } catch (e: Exception) {
                call.reject("Could not prepare the file: ${e.message}", e)
            }
        }
    }

    private fun readIds(array: JSArray?): List<Long> {
        if (array == null) return emptyList()
        val ids = ArrayList<Long>(array.length())
        for (i in 0 until array.length()) ids.add(array.optLong(i))
        return ids
    }

    private fun writeExportFiles(formats: List<ExportFormat>, contacts: List<ContactEntity>): List<Uri> {
        val dir = File(context.cacheDir, EXPORT_DIR)
        dir.mkdirs()
        deleteOldExports()
        val stamp = ExportFormats.fileStamp(System.currentTimeMillis())
        return formats.map { format ->
            val file = File(dir, "automatic-number-saver-$stamp.${format.extension}")
            file.writeBytes(ExportFormats.build(format, contacts))
            FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        }
    }

    // Recent files are kept because the receiving app may still be reading them.
    private fun deleteOldExports() {
        val cutoff = System.currentTimeMillis() - MAX_EXPORT_AGE_MS
        File(context.cacheDir, EXPORT_DIR).listFiles()?.forEach { file ->
            if (file.isFile && file.lastModified() < cutoff) file.delete()
        }
    }

    private fun openChooser(call: PluginCall, uris: List<Uri>, formats: List<ExportFormat>, count: Int) {
        val act = activity
        if (act == null) {
            call.reject("The screen is not available.")
            return
        }

        val send = if (uris.size == 1) {
            Intent(Intent.ACTION_SEND).apply {
                type = formats[0].mimeType
                putExtra(Intent.EXTRA_STREAM, uris[0])
            }
        } else {
            Intent(Intent.ACTION_SEND_MULTIPLE).apply {
                type = "*/*"
                putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(uris))
            }
        }
        send.putExtra(Intent.EXTRA_SUBJECT, "Automatic Number Saver")
        send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)

        val clip = ClipData.newRawUri("Diary export", uris[0])
        for (i in 1 until uris.size) clip.addItem(ClipData.Item(uris[i]))
        send.clipData = clip

        val chooser = Intent.createChooser(send, "Share diary").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)

        act.runOnUiThread {
            try {
                act.startActivity(chooser)
                val result = JSObject()
                result.put("count", count)
                call.resolve(result)
            } catch (e: ActivityNotFoundException) {
                call.reject("No app found to share with.")
            }
        }
    }

    // ---------- backup ----------

    @PluginMethod
    fun createBackup(call: PluginCall) {
        val stamp = ExportFormats.fileStamp(System.currentTimeMillis())
        val intent = Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "application/json"
            putExtra(Intent.EXTRA_TITLE, "automatic-number-saver-backup-$stamp.json")
        }
        startActivityForResult(call, intent, "createBackupResult")
    }

    @ActivityCallback
    private fun createBackupResult(call: PluginCall?, result: ActivityResult) {
        if (call == null) return
        val uri = result.data?.data
        if (result.resultCode != Activity.RESULT_OK || uri == null) {
            call.reject("Cancelled.", "cancelled")
            return
        }
        executor.execute {
            try {
                val snapshot = DiaryRepository.snapshot(context)
                val json = BackupFormat.build(
                    snapshot.contacts, snapshot.nextSerial, appVersionName(), System.currentTimeMillis()
                )
                val stream = context.contentResolver.openOutputStream(uri, "wt")
                    ?: throw IllegalStateException("Could not open the file for writing.")
                stream.use { it.write(json.toByteArray(Charsets.UTF_8)) }
                val out = JSObject()
                out.put("count", snapshot.contacts.size)
                call.resolve(out)
            } catch (e: Exception) {
                call.reject("Could not save the backup: ${e.message}", e)
            }
        }
    }

    // ---------- restore: pick, then confirm ----------

    @PluginMethod
    fun pickBackup(call: PluginCall) {
        pendingRestore = null
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "*/*"
            putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("application/json", "text/plain", "application/octet-stream"))
        }
        startActivityForResult(call, intent, "pickBackupResult")
    }

    @ActivityCallback
    private fun pickBackupResult(call: PluginCall?, result: ActivityResult) {
        if (call == null) return
        val uri = result.data?.data
        if (result.resultCode != Activity.RESULT_OK || uri == null) {
            call.reject("Cancelled.", "cancelled")
            return
        }
        executor.execute {
            try {
                val text = readLimited(uri)
                val parsed = BackupFormat.parse(text)
                pendingRestore = parsed
                val out = JSObject()
                out.put("validCount", parsed.entries.size)
                out.put("invalidCount", parsed.invalidCount)
                call.resolve(out)
            } catch (e: BackupFormat.BackupException) {
                call.reject(e.message ?: "Invalid backup file.")
            } catch (e: Exception) {
                call.reject("Could not read the file: ${e.message}", e)
            }
        }
    }

    @PluginMethod
    fun applyRestore(call: PluginCall) {
        val parsed = pendingRestore
        if (parsed == null) {
            call.reject("No backup is waiting. Choose the file again.")
            return
        }
        executor.execute {
            try {
                val outcome = DiaryRepository.restore(context, parsed)
                pendingRestore = null
                val out = JSObject()
                out.put("added", outcome.added)
                out.put("kept", outcome.kept)
                out.put("namesUpdated", outcome.namesUpdated)
                out.put("skipped", parsed.invalidCount)
                call.resolve(out)
            } catch (e: Exception) {
                call.reject("Restore failed: ${e.message}", e)
            }
        }
    }

    @PluginMethod
    fun cancelRestore(call: PluginCall) {
        pendingRestore = null
        call.resolve()
    }

    private fun readLimited(uri: Uri): String {
        val input = context.contentResolver.openInputStream(uri)
            ?: throw IllegalStateException("Could not open the file.")
        input.use { stream ->
            val buffer = ByteArrayOutputStream()
            val chunk = ByteArray(16 * 1024)
            while (true) {
                val read = stream.read(chunk)
                if (read < 0) break
                buffer.write(chunk, 0, read)
                if (buffer.size() > BackupFormat.MAX_FILE_BYTES) {
                    throw BackupFormat.BackupException("This file is too large to be a backup (over 20 MB).")
                }
            }
            return buffer.toString("UTF-8")
        }
    }

    private fun appVersionCode(): Long = try {
        PackageInfoCompat.getLongVersionCode(context.packageManager.getPackageInfo(context.packageName, 0))
    } catch (e: Exception) {
        0L
    }

    private fun appVersionName(): String = try {
        context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "1.0"
    } catch (e: Exception) {
        "1.0"
    }

    // ---------- setup: permissions and battery ----------

    @PluginMethod
    fun getSetupStatus(call: PluginCall) {
        val pm = context.getSystemService(PowerManager::class.java)
        val result = permissionStatus()
        result.put("batteryExempt", pm?.isIgnoringBatteryOptimizations(context.packageName) == true)
        result.put("sdkInt", Build.VERSION.SDK_INT)
        result.put("manufacturer", Build.MANUFACTURER ?: "")
        result.put("appVersion", appVersionName())
        result.put("buildNumber", appVersionCode())
        call.resolve(result)
    }

    @PluginMethod
    fun openEmail(call: PluginCall) {
        val email = (call.getString("email", "") ?: "").trim()
        if (!EMAIL_REGEX.matches(email)) {
            call.reject("Invalid email address.")
            return
        }
        val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email"))
            .putExtra(Intent.EXTRA_SUBJECT, "Automatic Number Saver")
        launch(call, intent, "No email app found on this device.")
    }

    @PluginMethod
    fun requestCallPermissions(call: PluginCall) {
        if (hasRequiredPermissions()) {
            CallLogScanWorker.runNow(context)
            call.resolve(permissionStatus())
            return
        }
        requestPermissionForAliases(arrayOf("phoneState", "callLog"), call, "onCallPermissionsResult")
    }

    @PermissionCallback
    private fun onCallPermissionsResult(call: PluginCall) {
        if (hasRequiredPermissions()) CallLogScanWorker.runNow(context)
        call.resolve(permissionStatus())
    }

    @PluginMethod
    fun openAppSettings(call: PluginCall) {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.packageName, null))
        launch(call, intent, "Settings are not available.")
    }

    @PluginMethod
    fun openBatterySettings(call: PluginCall) {
        try {
            context.startActivity(
                Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
            call.resolve()
        } catch (e: Exception) {
            // Some phones do not have this screen, so App info is opened instead.
            try {
                context.startActivity(
                    Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.packageName, null))
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                )
                val result = JSObject()
                result.put("fallback", true)
                call.resolve(result)
            } catch (e2: Exception) {
                call.reject("Settings are not available.")
            }
        }
    }

    @PluginMethod
    fun scanCallLogNow(call: PluginCall) {
        executor.execute {
            try {
                val result = JSObject()
                result.put("saved", CallLogScanner.scan(context))
                call.resolve(result)
            } catch (e: Exception) {
                call.reject("Call log scan failed: ${e.message}", e)
            }
        }
    }

    // ---------- Back button, exit, window insets ----------

    @PluginMethod
    fun setBackIntercept(call: PluginCall) {
        (activity as? MainActivity)?.interceptBack = call.getBoolean("enabled", false) == true
        call.resolve()
    }

    @PluginMethod
    fun exitApp(call: PluginCall) {
        call.resolve()
        activity?.runOnUiThread { activity?.finish() }
    }

    // Returns only the part of the system bars that really covers the web view, in CSS pixels.
    @PluginMethod
    fun getSafeArea(call: PluginCall) {
        val act = activity
        val webView = bridge?.webView
        if (act == null || webView == null) {
            val result = JSObject()
            result.put("top", 0)
            result.put("bottom", 0)
            call.resolve(result)
            return
        }
        act.runOnUiThread {
            val root = act.window.decorView
            if (webView.height == 0) {
                val early = JSObject()
                early.put("top", 0)
                early.put("bottom", 0)
                call.resolve(early)
                return@runOnUiThread
            }
            val insets = ViewCompat.getRootWindowInsets(root)
            val top = insets?.getInsets(WindowInsetsCompat.Type.statusBars() or WindowInsetsCompat.Type.displayCutout())?.top ?: 0
            val bottom = insets?.getInsets(WindowInsetsCompat.Type.navigationBars() or WindowInsetsCompat.Type.displayCutout())?.bottom ?: 0

            val location = IntArray(2)
            webView.getLocationInWindow(location)
            val gapAbove = location[1]
            val gapBelow = (root.height - (location[1] + webView.height)).coerceAtLeast(0)

            val density = act.resources.displayMetrics.density
            val result = JSObject()
            result.put("top", (top - gapAbove).coerceAtLeast(0) / density)
            result.put("bottom", (bottom - gapBelow).coerceAtLeast(0) / density)
            call.resolve(result)
        }
    }

    // ---------- helpers ----------

    private fun validPhone(call: PluginCall): String? {
        val phone = (call.getString("phone", "") ?: "").trim()
        if (!PHONE_REGEX.matches(phone)) {
            call.reject("Invalid phone number.")
            return null
        }
        return phone
    }

    private fun launch(call: PluginCall, intent: Intent, notFoundMessage: String) {
        try {
            context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
            call.resolve()
        } catch (e: ActivityNotFoundException) {
            call.reject(notFoundMessage)
        }
    }

    private fun contactToJs(contact: ContactEntity): JSObject {
        val item = JSObject()
        item.put("id", contact.id)
        item.put("phoneNumber", contact.phoneNumber)
        item.put("displayName", contact.displayName)
        item.put("isCustomName", contact.isCustomName)
        contact.serialNo?.let { item.put("serialNo", it) }
        return item
    }

    private fun hasDiaryPermissions(): Boolean =
        hasPermission(Manifest.permission.READ_PHONE_STATE) && hasPermission(Manifest.permission.READ_CALL_LOG)

    private fun permissionStatus(): JSObject {
        val result = JSObject()
        result.put("phoneState", hasPermission(Manifest.permission.READ_PHONE_STATE))
        result.put("callLog", hasPermission(Manifest.permission.READ_CALL_LOG))
        return result
    }

    override fun handleOnDestroy() {
        DiaryEvents.setListener(null)
        executor.shutdown()
        super.handleOnDestroy()
    }

    companion object {
        private const val EXPORT_DIR = "exports"
        private const val MAX_EXPORT_AGE_MS = 60 * 60 * 1000L
        private const val DEFAULT_PAGE_SIZE = 50
        private const val MAX_LIMIT = 10_000
        private val EMAIL_REGEX = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")
        private val PHONE_REGEX = Regex("^\\+[0-9]{7,15}$")
        private val WHATSAPP_PACKAGES = listOf("com.whatsapp", "com.whatsapp.w4b")
    }
}
