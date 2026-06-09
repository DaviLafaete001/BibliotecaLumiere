package com.example.lumiere

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.DecelerateInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.example.lumiere.databinding.ActivityWelcomeBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupEntranceAnimation()
        setupClickListeners()
    }

    private fun setupEntranceAnimation() {
        binding.tvWelcomeTitle.alpha = 0f
        binding.tvWelcomeSubtitle.alpha = 0f
        binding.lumiContainer.alpha = 0f
        binding.lumiContainer.translationY = 30f
        binding.btnEnterWorld.alpha = 0f
        binding.btnEnterWorld.translationY = 20f

        binding.tvWelcomeTitle.animate()
            .alpha(1f).setDuration(600).setStartDelay(100)
            .setInterpolator(DecelerateInterpolator()).start()

        binding.tvWelcomeSubtitle.animate()
            .alpha(1f).setDuration(500).setStartDelay(250)
            .setInterpolator(DecelerateInterpolator()).start()

        binding.lumiContainer.animate()
            .alpha(1f).translationY(0f).setDuration(700).setStartDelay(350)
            .setInterpolator(DecelerateInterpolator())
            .withEndAction { startLumiFloatAnimation() }
            .start()

        binding.btnEnterWorld.animate()
            .alpha(1f).translationY(0f).setDuration(500).setStartDelay(500)
            .setInterpolator(DecelerateInterpolator()).start()
    }

    private fun startLumiFloatAnimation() {
        ObjectAnimator.ofFloat(binding.lumiContainer, View.TRANSLATION_Y, 0f, -12f).apply {
            duration = 1800
            interpolator = DecelerateInterpolator()
            repeatCount = ObjectAnimator.INFINITE
            repeatMode = ObjectAnimator.REVERSE
        }.start()
    }

    private fun setupClickListeners() {
        binding.btnEnterWorld.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }
}