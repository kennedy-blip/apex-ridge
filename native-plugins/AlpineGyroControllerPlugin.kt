package com.apexridge.app.plugins

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager

/** Device-orientation sampler used by the mobile game input layer. */
class AlpineGyroControllerPlugin(context: Context) : SensorEventListener {
    private val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    @Volatile var pitch: Float = 0f
        private set
    @Volatile var roll: Float = 0f
        private set

    fun start() {
        val sensor = manager.getDefaultSensor(Sensor.TYPE_GAME_ROTATION_VECTOR) ?: return
        manager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_GAME)
    }
    fun stop() = manager.unregisterListener(this)
    override fun onSensorChanged(event: SensorEvent) {
        val matrix = FloatArray(9)
        SensorManager.getRotationMatrixFromVector(matrix, event.values)
        val angles = FloatArray(3)
        SensorManager.getOrientation(matrix, angles)
        pitch = angles[1]
        roll = angles[2]
    }
    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
}