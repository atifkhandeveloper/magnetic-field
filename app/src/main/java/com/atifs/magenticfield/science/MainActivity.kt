package com.atifs.magenticfield.science

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.content.Intent
import android.media.Image
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.atifs.magenticfield.science.databinding.ActivityMainBinding
import kotlin.math.roundToInt


class MainActivity : AppCompatActivity(), SensorHelper.Listener {


    private lateinit var binding: ActivityMainBinding
    private lateinit var sensorHelper: SensorHelper


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


//        setSupportActionBar(binding.toolbar)


        sensorHelper = SensorHelper(this)
        sensorHelper.listener = this


        binding.btnExport.setOnClickListener {
            sensorHelper.startLogging()
        }

        binding.btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }



        binding.tvValues.text = """X: 0.0 µT   Y: 0.0 µT   Z: 0.0 µTMagnitude: 0.0 µTHeading: 0°
""".trimIndent()
    }


    override fun onResume() {
        super.onResume()
        sensorHelper.start()
    }


    override fun onPause() {
        super.onPause()
        sensorHelper.stop()
    }


    override fun onMagneticUpdated(x: Float, y: Float, z: Float, magnitude: Float, heading: Float) {
        runOnUiThread {
            binding.tvValues.text = String.format(
                "X: %.1f µT   Y: %.1f µT   Z: %.1f µT\n" +
                        "Magnitude: %.1f µT\n" +
                        "Heading: %.0f°",
                x, y, z, magnitude, heading
            )
            binding.graphView.addValues(x, y, z)
            binding.tvStatus.text = "Heading: ${'$'}{heading.roundToInt()}°"
        }
    }


    override fun onStatus(msg: String) {
        runOnUiThread { binding.tvStatus.text = msg }
    }
}