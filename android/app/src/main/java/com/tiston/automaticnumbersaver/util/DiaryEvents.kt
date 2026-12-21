package com.tiston.automaticnumbersaver.util

// Tells the open screen that the diary changed. Does nothing when the app UI is closed.
object DiaryEvents {

    @Volatile
    private var listener: (() -> Unit)? = null

    fun setListener(newListener: (() -> Unit)?) {
        listener = newListener
    }

    fun notifyChanged() {
        try {
            listener?.invoke()
        } catch (e: Exception) {
            // A UI problem must never break saving a number.
        }
    }
}
