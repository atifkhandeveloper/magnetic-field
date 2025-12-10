package com.atifs.magenticfield.science

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.atifs.magenticfield.science.databinding.ActivityOnboardingBinding

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val items = listOf(
            OnboardPage("Measure Magnetic Field","Visualize X/Y/Z and heading",R.drawable.icon),
            OnboardPage("Live Graph & Export","See magnitude and export CSV",R.drawable.icon),
            OnboardPage("Dark Professional UI","Optimized for night use",R.drawable.icon)
        )

        binding.vpOnboard.adapter = OnboardAdapter(this, items)

        binding.btnSkip.setOnClickListener { finishOnboarding() }
        binding.btnNext.setOnClickListener {
            if (binding.vpOnboard.currentItem < items.size - 1) binding.vpOnboard.currentItem += 1
            else finishOnboarding()
        }
    }

    private fun finishOnboarding() {
        getSharedPreferences("prefs", MODE_PRIVATE).edit().putBoolean("onboard_seen", true).apply()
        startActivity(Intent(this, PrivacyActivity::class.java))
        finish()
    }
}

data class OnboardPage(val title: String, val desc: String, val iconRes: Int)

class OnboardAdapter(activity: AppCompatActivity, private val items: List<OnboardPage>) :
    FragmentStateAdapter(activity) {
    override fun getItemCount() = items.size
    override fun createFragment(position: Int) = OnboardFragment.newInstance(items[position])
}

class OnboardFragment : Fragment() {
    companion object {
        fun newInstance(page: OnboardPage): OnboardFragment {
            val f = OnboardFragment()
            val b = Bundle()
            b.putString("title", page.title)
            b.putString("desc", page.desc)
            b.putInt("icon", page.iconRes)
            f.arguments = b
            return f
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val v = inflater.inflate(R.layout.fragment_onboard_page, container, false)
        val iv = v.findViewById<ImageView>(R.id.ivIcon)
        val t = v.findViewById<TextView>(R.id.tvTitle)
        val d = v.findViewById<TextView>(R.id.tvDesc)
        iv.setImageResource(arguments?.getInt("icon") ?: R.drawable.ic_onboard_sensor)
        t.text = arguments?.getString("title")
        d.text = arguments?.getString("desc")
        return v
    }
}
