package com.apexridge.app.plugins

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager

/** Short, opt-in haptic cues for game events. */
class AlpineTactileHapticPlugin(context: Context) {
    private val vibrator: Vibrator = if (Build.VERSION.SDK_INT >= 31) {
        (context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager).defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }

    fun pulse(durationMs: Long = 24L) {
        if (!vibrator.hasVibrator()) return
        val duration = durationMs.coerceIn(10L, 80L)
        if (Build.VERSION.SDK_INT >= 26) vibrator.vibrate(VibrationEffect.createOneShot(duration, 70))
        else legacyPulse(duration)
    }

    @Suppress("DEPRECATION")
    private fun legacyPulse(duration: Long) = vibrator.vibrate(duration)
    fun stop() = vibrator.cancel()
}