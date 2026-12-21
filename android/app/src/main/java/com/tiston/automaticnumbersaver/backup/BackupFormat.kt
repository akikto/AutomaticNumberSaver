package com.tiston.automaticnumbersaver.backup

import com.tiston.automaticnumbersaver.data.ContactEntity
import com.tiston.automaticnumbersaver.util.PhoneNumberNormalizer
import org.json.JSONArray
import org.json.JSONObject

// The JSON backup file format.
object BackupFormat {

    const val FORMAT_NAME = "automatic-number-saver-backup"

    // Backups made by the old My Medical Phone Diary app can still be restored.
    private const val LEGACY_FORMAT_NAME = "my-medical-phone-diary-backup"
    const val FORMAT_VERSION = 1
    const val MAX_FILE_BYTES = 20L * 1024 * 1024
    private const val MAX_SERIAL = 1_000_000_000

    // The message is shown to the user as it is.
    class BackupException(message: String) : Exception(message)

    data class Entry(
        val phoneNumber: String,
        val displayName: String,
        val isCustomName: Boolean,
        val serialNo: Int?,
        val createdAt: Long
    )

    data class Parsed(val entries: List<Entry>, val invalidCount: Int, val nextSerial: Int)

    fun build(contacts: List<ContactEntity>, nextSerial: Int, appVersion: String, now: Long): String {
        val array = JSONArray()
        for (contact in contacts) {
            val item = JSONObject()
            item.put("phone_number", contact.phoneNumber)
            item.put("display_name", contact.displayName)
            item.put("is_custom_name", contact.isCustomName)
            if (contact.serialNo != null) item.put("serial_no", contact.serialNo)
            item.put("created_at", contact.createdAt)
            array.put(item)
        }
        val root = JSONObject()
        root.put("format", FORMAT_NAME)
        root.put("format_version", FORMAT_VERSION)
        root.put("app_version", appVersion)
        root.put("created_at", now)
        root.put("next_serial", nextSerial)
        root.put("contacts", array)
        return root.toString(2)
    }

    fun parse(text: String): Parsed {
        val root = try {
            JSONObject(text.trimStart('\uFEFF'))
        } catch (e: Exception) {
            throw BackupException("This is not a valid backup file.")
        }

        val format = root.optString("format")
        if (format != FORMAT_NAME && format != LEGACY_FORMAT_NAME) {
            throw BackupException("This file is not an Automatic Number Saver backup.")
        }
        if (root.optInt("format_version", -1) != FORMAT_VERSION) {
            throw BackupException("This backup was made by a newer or unknown version of the app.")
        }
        val array = root.optJSONArray("contacts")
            ?: throw BackupException("The backup has no contacts list.")

        val seen = HashSet<String>()
        val entries = ArrayList<Entry>()
        var invalid = 0
        var highestSerial = 0

        for (i in 0 until array.length()) {
            val item = array.optJSONObject(i)
            val number = PhoneNumberNormalizer.normalize(
                if (item == null || item.isNull("phone_number")) null else item.optString("phone_number", "")
            )
            if (item == null || number == null) {
                invalid++
                continue
            }
            if (!seen.add(number)) continue

            val serial = item.optInt("serial_no", 0).takeIf { it in 1..MAX_SERIAL }
            if (serial != null && serial > highestSerial) highestSerial = serial

            entries.add(
                Entry(
                    phoneNumber = number,
                    displayName = if (item.isNull("display_name")) "" else item.optString("display_name", ""),
                    isCustomName = item.optBoolean("is_custom_name", false),
                    serialNo = serial,
                    createdAt = item.optLong("created_at", 0L)
                )
            )
        }

        val declared = root.optInt("next_serial", 1)
        val nextSerial = maxOf(declared.coerceIn(1, MAX_SERIAL), highestSerial + 1)
        return Parsed(entries, invalid, nextSerial)
    }
}
