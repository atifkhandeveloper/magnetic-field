package com.atifs.magenticfield.science

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.ScaleAnimation
import androidx.appcompat.app.AppCompatActivity
import com.atifs.magenticfield.science.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val anim = ScaleAnimation(
            0.7f, 1f, 0.7f, 1f,
            ScaleAnimation.RELATIVE_TO_SELF, 0.5f,
            ScaleAnimation.RELATIVE_TO_SELF, 0.5f
        )
        anim.duration = 800
        anim.interpolator = AccelerateDecelerateInterpolator()
        binding.ivLogo.startAnimation(anim)

        Handler(Looper.getMainLooper()).postDelayed({
            val prefs = getSharedPreferences("prefs", MODE_PRIVATE)
            val onboardSeen = prefs.getBoolean("onboard_seen", false)
            val privacyAgreed = prefs.getBoolean("privacy_agreed", false)

            when {
                !onboardSeen -> startActivity(Intent(this, OnboardingActivity::class.java))
                !privacyAgreed -> startActivity(Intent(this, PrivacyActivity::class.java))
                else -> startActivity(Intent(this, MainActivity::class.java))
            }
            finish()
        }, 1200)
    }
}
