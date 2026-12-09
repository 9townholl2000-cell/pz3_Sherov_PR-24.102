package com.sherov.pz3

import android.util.Log

/** Пишет отладочные сообщения в Logcat с одним тегом. */
object DebugLog {
    fun d(message: String) {
        Log.d("Pz3", message)
    }
}
