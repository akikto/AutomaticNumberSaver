package com.tiston.automaticnumbersaver.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import android.util.Log
import com.tiston.automaticnumbersaver.data.DiaryRepository
import com.tiston.automaticnumbersaver.worker.CallLogScanWorker

// Saves the number while the phone rings. After the call ends, a call log scan catches anything missed.
class PhoneStateReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != TelephonyManager.ACTION_PHONE_STATE_CHANGED) return
        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE) ?: return
        val appContext = context.applicationContext

        when (state) {
            TelephonyManager.EXTRA_STATE_RINGING -> {
                // Android sends this broadcast twice. Only one of them may contain the number.
                @Suppress("DEPRECATION")
                val number = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)
                if (number.isNullOrBlank()) return
                val pending = goAsync()
                Thread {
                    try {
                        val result = DiaryRepository.saveIfNew(appContext, number)
                        Log.i(TAG, "Ringing. Result=$result")
                    } catch (e: Exception) {
                        Log.e(TAG, "Saving the number failed", e)
                    } finally {
                        pending.finish()
                    }
                }.start()
            }
            TelephonyManager.EXTRA_STATE_IDLE -> {
                CallLogScanWorker.runAfterCall(appContext)
                Log.i(TAG, "Call ended. Scan scheduled.")
            }
        }
    }

    companion object {
        private const val TAG = "PhoneStateReceiver"
    }
}
