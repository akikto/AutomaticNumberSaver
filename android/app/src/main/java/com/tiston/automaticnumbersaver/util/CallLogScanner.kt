package com.tiston.automaticnumbersaver.util

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.provider.CallLog
import android.util.Log
import androidx.core.content.ContextCompat
import com.tiston.automaticnumbersaver.data.DiaryRepository

// Reads incoming, missed and rejected calls that ended after the last checkpoint and saves new numbers.
object CallLogScanner {

    private const val TAG = "CallLogScanner"
    private const val LOOKBACK_MS = 6 * 60 * 60 * 1000L

    @Synchronized
    fun scan(context: Context): Int {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.READ_CALL_LOG)
            != PackageManager.PERMISSION_GRANTED
        ) {
            Log.w(TAG, "READ_CALL_LOG not granted, scan skipped")
            return 0
        }

        DiaryRepository.ensureCheckpoint(context)
        val checkpoint = DiaryRepository.getCheckpoint(context)
        var newest = checkpoint
        var saved = 0

        // DATE is the start time of a call. Look back so that a long call is compared by its end time.
        val windowStart = (checkpoint - LOOKBACK_MS).coerceAtLeast(0L)
        val projection = arrayOf(CallLog.Calls.NUMBER, CallLog.Calls.DATE, CallLog.Calls.DURATION)
        val selection = "${CallLog.Calls.DATE} > ? AND ${CallLog.Calls.TYPE} IN (?, ?, ?)"
        val args = arrayOf(
            windowStart.toString(),
            CallLog.Calls.INCOMING_TYPE.toString(),
            CallLog.Calls.MISSED_TYPE.toString(),
            CallLog.Calls.REJECTED_TYPE.toString()
        )

        context.contentResolver.query(
            CallLog.Calls.CONTENT_URI,
            projection,
            selection,
            args,
            "${CallLog.Calls.DATE} ASC"
        )?.use { cursor ->
            val numberIndex = cursor.getColumnIndexOrThrow(CallLog.Calls.NUMBER)
            val dateIndex = cursor.getColumnIndexOrThrow(CallLog.Calls.DATE)
            val durationIndex = cursor.getColumnIndexOrThrow(CallLog.Calls.DURATION)

            while (cursor.moveToNext()) {
                val end = cursor.getLong(dateIndex) + cursor.getLong(durationIndex) * 1000
                if (end <= checkpoint) continue
                if (DiaryRepository.saveIfNew(context, cursor.getString(numberIndex)) == DiaryRepository.SaveResult.SAVED) {
                    saved++
                }
                if (end > newest) newest = end
            }
        }

        // Never move the checkpoint into the future.
        DiaryRepository.advanceCheckpoint(context, minOf(newest, System.currentTimeMillis()))
        Log.i(TAG, "Scan finished, new numbers saved: $saved")
        return saved
    }
}
