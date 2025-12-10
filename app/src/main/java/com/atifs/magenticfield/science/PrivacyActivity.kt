package com.atifs.magenticfield.science

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.atifs.magenticfield.science.databinding.ActivityPrivacyBinding

class PrivacyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPrivacyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPrivacyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Example full privacy text
        binding.tvPrivacy.text = """
    Privacy Policy for Magnet Field Visualizer App

    Effective Date: December 10, 2025

    1. Introduction
    Welcome to the Magnet Field Visualizer App ("App"). Your privacy is extremely important to us. This Privacy Policy explains what data we collect, how it is used, and your rights regarding your personal information. By using this App, you agree to the practices described in this policy.

    2. Data Collection
    The App uses your device’s built-in sensors, including the magnetometer and accelerometer, to measure magnetic fields. 
    • Sensor Data: The App collects real-time magnetic field data (X, Y, Z axes, magnitude, and heading) for display and analysis purposes.  
    • Exported Data: If you choose to export data as CSV files, the exported data will be stored locally on your device.  

    3. Data Usage
    • Local Use Only: All sensor readings are processed locally on your device.  
    • Visualization: Data is used to update live graphs, calculate magnitude, and provide heading information.  
    • No External Transmission: The App does not transmit, sell, or share your sensor data with third parties.  

    4. Cookies and Tracking
    The App does not use cookies, trackers, or third-party analytics.  

    5. Permissions
    The App may request permission to access device storage only if you want to export your sensor data. No other permissions are required.  

    6. Third-Party Services
    This App does not integrate with third-party services that collect personal data.  

    7. Data Security
    We take reasonable measures to protect your sensor data on your device. However, please note that no data transmission over the internet is required or performed.  

    8. Children’s Privacy
    The App is not intended for children under 13. No personal data of children is knowingly collected.  

    9. Changes to this Privacy Policy
    We may update this Privacy Policy from time to time. Any updates will be posted within the App. Your continued use of the App constitutes acceptance of the updated terms.  

    10. Contact Us
    If you have any questions about this Privacy Policy, please contact us

    By clicking "Agree", you acknowledge that you have read and understood this Privacy Policy and consent to the use of your device's sensor data solely for display and analysis purposes within this App.
""".trimIndent()


        binding.btnAgree.setOnClickListener {
            getSharedPreferences("prefs", MODE_PRIVATE)
                .edit()
                .putBoolean("privacy_agreed", true)
                .apply()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
