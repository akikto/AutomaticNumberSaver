package com.tiston.automaticnumbersaver

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import com.getcapacitor.BridgeActivity
import com.tiston.automaticnumbersaver.plugin.DiaryNativePlugin
import com.tiston.automaticnumbersaver.worker.CallLogScanWorker

class MainActivity : BridgeActivity() {

    // Set from JavaScript. When true, the Back button is handled by the web UI.
    @Volatile
    var interceptBack: Boolean = false

    private var backCallbackAdded = false

    override fun onCreate(savedInstanceState: Bundle?) {
        // Custom plugins must be registered before super.onCreate().
        registerPlugin(DiaryNativePlugin::class.java)
        super.onCreate(savedInstanceState)
        CallLogScanWorker.schedulePeriodic(this)
    }

    override fun onStart() {
        super.onStart()
        // Added after Capacitor's own callback so that this one is asked first.
        if (!backCallbackAdded) {
            backCallbackAdded = true
            onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    val plugin = bridge?.getPlugin("DiaryNative")?.instance as? DiaryNativePlugin
                    if (interceptBack && plugin != null) {
                        plugin.emitBackPressed()
                    } else {
                        finish()
                    }
                }
            })
        }
    }

    override fun onResume() {
        super.onResume()
        CallLogScanWorker.runNow(this)
    }
}
