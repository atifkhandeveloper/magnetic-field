package com.atifs.magenticfield.science

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.icu.text.SimpleDateFormat
import java.io.File
import java.io.FileWriter
import java.util.Date
import java.util.Locale
import kotlin.math.sqrt

class SensorHelper(private val context: Context) : SensorEventListener {
    interface Listener {
        fun onMagneticUpdated(x: Float, y: Float, z: Float, magnitude: Float, heading: Float)
        fun onStatus(msg: String)
    }


    var listener: Listener? = null

    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val magnet = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)
    private val accel = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)


    private val alpha = 0.12f
    private val smoothMag = FloatArray(3)
    private val smoothAcc = FloatArray(3)


    private var logging = false
    private var csvFile: File? = null
    private var writer: FileWriter? = null

    fun start() {
        if (magnet == null) { listener?.onStatus("Magnetometer not available") ; return }
        sensorManager.registerListener(this, magnet, SensorManager.SENSOR_DELAY_UI)
        sensorManager.registerListener(this, accel, SensorManager.SENSOR_DELAY_UI)
        listener?.onStatus("Listening to sensors...")
    }


    fun stop() {
        sensorManager.unregisterListener(this)
        stopLogging()
        listener?.onStatus("Stopped")
    }

    fun startLogging(filename: String = "magnetlog_${'$'}{System.currentTimeMillis()}.csv") {
        try {
            csvFile = File(context.getExternalFilesDir(null), filename)
            writer = FileWriter(csvFile!!)
            writer?.append("timestamp,x,y,z,magnitude,heading\n")
            logging = true
            listener?.onStatus("Logging to ${csvFile!!.absolutePath}")
        } catch (e: Exception) { listener?.onStatus("Error opening file: ${'$'}{e.localizedMessage}") }
    }


    fun stopLogging() {
        try { writer?.flush(); writer?.close() } catch (_: Exception) {}
        logging = false
    }


override fun onSensorChanged(event: SensorEvent?) {
    event ?: return
    when (event.sensor.type) {
        Sensor.TYPE_MAGNETIC_FIELD -> {
            smoothMag[0] = smoothMag[0] + alpha * (event.values[0] - smoothMag[0])
            smoothMag[1] = smoothMag[1] + alpha * (event.values[1] - smoothMag[1])
            smoothMag[2] = smoothMag[2] + alpha * (event.values[2] - smoothMag[2])
        }
        Sensor.TYPE_ACCELEROMETER -> {
            smoothAcc[0] = smoothAcc[0] + alpha * (event.values[0] - smoothAcc[0])
            smoothAcc[1] = smoothAcc[1] + alpha * (event.values[1] - smoothAcc[1])
            smoothAcc[2] = smoothAcc[2] + alpha * (event.values[2] - smoothAcc[2])
        }
    }


    val mag = sqrt(smoothMag[0]*smoothMag[0] + smoothMag[1]*smoothMag[1] + smoothMag[2]*smoothMag[2])


    val R = FloatArray(9)
    val I = FloatArray(9)
    val success = SensorManager.getRotationMatrix(R, I, smoothAcc, smoothMag)
    var heading = 0f
    if (success) {
        val out = FloatArray(3)
        SensorManager.getOrientation(R, out)
        heading = Math.toDegrees(out[0].toDouble()).toFloat()
        if (heading < 0) heading += 360f
    }


    listener?.onMagneticUpdated(smoothMag[0], smoothMag[1], smoothMag[2], mag, heading)


    if (logging) {
        try {
            val ts = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(Date())
            writer?.append("$ts,${smoothMag[0]},${smoothMag[1]},${smoothMag[2]},$mag,$heading\n")
        } catch (_: Exception) {}
    }
}


override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}