package com.tiston.automaticnumbersaver.worker

import android.content.Context
import android.util.Log
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.tiston.automaticnumbersaver.util.CallLogScanner
import java.util.concurrent.TimeUnit

class CallLogScanWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    override fun doWork(): Result {
        return try {
            CallLogScanner.scan(applicationContext)
            Result.success()
        } catch (e: Exception) {
            Log.e(TAG, "Call log scan failed", e)
            Result.retry()
        }
    }

    companion object {
        private const val TAG = "CallLogScanWorker"
        private const val PERIODIC_NAME = "call_log_periodic_scan"
        private const val ONE_TIME_NAME = "call_log_one_time_scan"
        private const val AFTER_CALL_NAME = "call_log_after_call_scan"
        private const val AFTER_CALL_DELAY_SECONDS = 5L
        private const val PERIODIC_MINUTES = 15L

        fun schedulePeriodic(context: Context) {
            val request = PeriodicWorkRequest.Builder(
                CallLogScanWorker::class.java, PERIODIC_MINUTES, TimeUnit.MINUTES
            ).build()
            WorkManager.getInstance(context)
                .enqueueUniquePeriodicWork(PERIODIC_NAME, ExistingPeriodicWorkPolicy.KEEP, request)
        }

        // The system needs a moment to write the call log after a call ends.
        fun runAfterCall(context: Context) {
            val request = OneTimeWorkRequest.Builder(CallLogScanWorker::class.java)
                .setInitialDelay(AFTER_CALL_DELAY_SECONDS, TimeUnit.SECONDS)
                .build()
            WorkManager.getInstance(context)
                .enqueueUniqueWork(AFTER_CALL_NAME, ExistingWorkPolicy.REPLACE, request)
        }

        fun runNow(context: Context) {
            val request = OneTimeWorkRequest.Builder(CallLogScanWorker::class.java).build()
            WorkManager.getInstance(context)
                .enqueueUniqueWork(ONE_TIME_NAME, ExistingWorkPolicy.REPLACE, request)
        }
    }
}
