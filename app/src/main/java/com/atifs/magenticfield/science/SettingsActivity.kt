package com.atifs.magenticfield.science

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.atifs.magenticfield.science.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Toolbar title

        // Sampling rate saved preference
        val pref = getSharedPreferences("prefs", MODE_PRIVATE)
        val rate = pref.getString("sampling_rate", "Normal")
        when (rate) {
            "Normal" -> binding.rgSamplingRate.check(R.id.rbNormal)
            "Fast" -> binding.rgSamplingRate.check(R.id.rbFast)
        }

        binding.rgSamplingRate.setOnCheckedChangeListener { _: RadioGroup, checkedId: Int ->
            val value = when (checkedId) {
                R.id.rbNormal -> "Normal"
                R.id.rbFast -> "Fast"
                else -> "Normal"
            }
            pref.edit().putString("sampling_rate", value).apply()
        }

        // Rate Us
        binding.tvRateUs.setOnClickListener {
            val appPackageName = packageName
            try {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$appPackageName")))
            } catch (e: Exception) {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName")))
            }
        }

        // Share App
        binding.tvShareApp.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            val text = "Check out this app: https://play.google.com/store/apps/details?id=$packageName"
            shareIntent.putExtra(Intent.EXTRA_TEXT, text)
            startActivity(Intent.createChooser(shareIntent, "Share App"))
        }

        // How to Use
        binding.tvHowToUse.setOnClickListener {
            val intent = Intent(this, OnboardingActivity::class.java)
            startActivity(intent)
        }

        // Privacy Policy
        binding.tvPrivacyPolicy.setOnClickListener {
            val intent = Intent(this, PrivacyActivity::class.java)
            startActivity(intent)
        }
    }
}
