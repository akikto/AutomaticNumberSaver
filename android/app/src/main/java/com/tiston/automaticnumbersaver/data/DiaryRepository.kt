package com.tiston.automaticnumbersaver.data

import android.content.Context
import com.tiston.automaticnumbersaver.backup.BackupFormat
import com.tiston.automaticnumbersaver.util.DiaryEvents
import com.tiston.automaticnumbersaver.util.PhoneNumberNormalizer
import com.tiston.automaticnumbersaver.util.SearchQuery
import java.util.concurrent.Callable

// The only place that writes to the diary. Every write runs under one lock and in one transaction.
object DiaryRepository {

    enum class SaveResult { SAVED, EXISTS, INVALID }

    data class ContactPage(val contacts: List<ContactEntity>, val matchCount: Int, val totalCount: Int)
    data class Snapshot(val contacts: List<ContactEntity>, val nextSerial: Int)
    data class RestoreResult(val added: Int, val kept: Int, val namesUpdated: Int)

    private const val NAME_PREFIX = "Customer "
    private const val MAX_NAME_LENGTH = 40

    private val lock = Any()

    fun saveIfNew(context: Context, rawNumber: String?): SaveResult {
        val number = PhoneNumberNormalizer.normalize(rawNumber) ?: return SaveResult.INVALID
        val db = AppDatabase.get(context)

        val result = synchronized(lock) {
            db.runInTransaction(Callable<SaveResult> {
                if (db.contactDao().findByPhone(number) != null) {
                    return@Callable SaveResult.EXISTS
                }
                val serial = db.settingsDao().get()?.nextSerial ?: 1
                val rowId = db.contactDao().insertIgnore(
                    ContactEntity(
                        phoneNumber = number,
                        displayName = NAME_PREFIX + serial,
                        isCustomName = false,
                        serialNo = serial,
                        createdAt = System.currentTimeMillis()
                    )
                )
                if (rowId == -1L) {
                    return@Callable SaveResult.EXISTS
                }
                db.settingsDao().setNextSerial(serial + 1)
                SaveResult.SAVED
            })
        }

        if (result == SaveResult.SAVED) DiaryEvents.notifyChanged()
        return result
    }

    // An empty name switches the entry back to its automatic "Customer N" name.
    // Returns null when the entry no longer exists.
    fun rename(context: Context, id: Long, rawName: String?): ContactEntity? {
        val db = AppDatabase.get(context)

        val updated = synchronized(lock) {
            db.runInTransaction(Callable<ContactEntity?> {
                val current = db.contactDao().findById(id) ?: return@Callable null
                val cleaned = cleanName(rawName)
                val next = if (cleaned.isNotEmpty()) {
                    current.copy(displayName = cleaned, isCustomName = true)
                } else {
                    val serial = current.serialNo ?: takeNextSerial(db)
                    current.copy(displayName = NAME_PREFIX + serial, isCustomName = false, serialNo = serial)
                }
                db.contactDao().update(next)
                next
            })
        }

        if (updated != null) DiaryEvents.notifyChanged()
        return updated
    }

    fun delete(context: Context, id: Long): Boolean {
        val db = AppDatabase.get(context)
        val deleted = synchronized(lock) { db.contactDao().deleteById(id) > 0 }
        if (deleted) DiaryEvents.notifyChanged()
        return deleted
    }

    fun search(context: Context, rawQuery: String?, limit: Int, offset: Int): ContactPage {
        val db = AppDatabase.get(context)
        val parsed = SearchQuery.parse(rawQuery)
        return db.runInTransaction(Callable<ContactPage> {
            ContactPage(
                contacts = db.contactDao().search(parsed.namePattern, parsed.digits, limit, offset),
                matchCount = db.contactDao().countMatching(parsed.namePattern, parsed.digits),
                totalCount = db.contactDao().count()
            )
        })
    }

    fun searchIds(context: Context, rawQuery: String?): List<Long> {
        val parsed = SearchQuery.parse(rawQuery)
        return AppDatabase.get(context).contactDao().searchIds(parsed.namePattern, parsed.digits)
    }

    fun getAll(context: Context): List<ContactEntity> =
        AppDatabase.get(context).contactDao().getAllOldestFirst()

    // Read in chunks because SQLite limits the number of bound arguments.
    fun getByIds(context: Context, ids: List<Long>): List<ContactEntity> {
        val dao = AppDatabase.get(context).contactDao()
        return ids.distinct().chunked(500).flatMap { dao.getByIds(it) }
            .sortedWith(compareBy({ it.createdAt }, { it.id }))
    }

    fun snapshot(context: Context): Snapshot {
        val db = AppDatabase.get(context)
        return db.runInTransaction(Callable<Snapshot> {
            Snapshot(
                contacts = db.contactDao().getAllOldestFirst(),
                nextSerial = db.settingsDao().get()?.nextSerial ?: 1
            )
        })
    }

    // Merges a backup into the diary. Existing numbers are kept and never duplicated.
    fun restore(context: Context, parsed: BackupFormat.Parsed): RestoreResult {
        val db = AppDatabase.get(context)

        val result = synchronized(lock) {
            db.runInTransaction(Callable<RestoreResult> {
                var added = 0
                var kept = 0
                var namesUpdated = 0
                var nextSerial = maxOf(db.settingsDao().get()?.nextSerial ?: 1, parsed.nextSerial)
                val now = System.currentTimeMillis()

                for (entry in parsed.entries) {
                    val existing = db.contactDao().findByPhone(entry.phoneNumber)
                    val cleaned = cleanName(entry.displayName)

                    if (existing != null) {
                        kept++
                        if (!existing.isCustomName && entry.isCustomName && cleaned.isNotEmpty()) {
                            db.contactDao().update(existing.copy(displayName = cleaned, isCustomName = true))
                            namesUpdated++
                        }
                        continue
                    }

                    var serial = entry.serialNo
                    val automaticName = !(entry.isCustomName && cleaned.isNotEmpty())

                    // A serial number that is already used here gets a new one.
                    if (serial != null && db.contactDao().countBySerial(serial) > 0) {
                        serial = nextSerial++
                    }
                    val name = if (!automaticName) {
                        cleaned
                    } else {
                        if (serial == null) serial = nextSerial++
                        NAME_PREFIX + serial
                    }
                    val rowId = db.contactDao().insertIgnore(
                        ContactEntity(
                            phoneNumber = entry.phoneNumber,
                            displayName = name,
                            isCustomName = entry.isCustomName && cleaned.isNotEmpty(),
                            serialNo = serial,
                            createdAt = if (entry.createdAt > 0) entry.createdAt else now
                        )
                    )
                    if (rowId != -1L) added++
                }

                db.settingsDao().setNextSerial(nextSerial)
                RestoreResult(added, kept, namesUpdated)
            })
        }

        DiaryEvents.notifyChanged()
        return result
    }

    // ---------- call log checkpoint ----------

    fun ensureCheckpoint(context: Context) {
        val db = AppDatabase.get(context)
        synchronized(lock) {
            val current = db.settingsDao().get()?.lastCallLogCheckpoint ?: 0L
            if (current == 0L) db.settingsDao().setCheckpoint(System.currentTimeMillis())
        }
    }

    fun getCheckpoint(context: Context): Long =
        AppDatabase.get(context).settingsDao().get()?.lastCallLogCheckpoint ?: 0L

    // The checkpoint only moves forward.
    fun advanceCheckpoint(context: Context, timestamp: Long) {
        val db = AppDatabase.get(context)
        synchronized(lock) {
            val current = db.settingsDao().get()?.lastCallLogCheckpoint ?: 0L
            if (timestamp > current) db.settingsDao().setCheckpoint(timestamp)
        }
    }

    // ---------- helpers ----------

    private fun takeNextSerial(db: AppDatabase): Int {
        val serial = db.settingsDao().get()?.nextSerial ?: 1
        db.settingsDao().setNextSerial(serial + 1)
        return serial
    }

    // Removes control characters and limits the length without splitting an emoji.
    private fun cleanName(raw: String?): String {
        val trimmed = (raw ?: "").filter { !it.isISOControl() }.trim()
        val codePoints = trimmed.codePoints().toArray()
        val limited = if (codePoints.size > MAX_NAME_LENGTH) codePoints.copyOf(MAX_NAME_LENGTH) else codePoints
        return buildString { for (cp in limited) appendCodePoint(cp) }.trim()
    }
}
