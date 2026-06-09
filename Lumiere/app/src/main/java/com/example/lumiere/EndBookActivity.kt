package com.example.lumiere

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.lumiere.databinding.ActivityEndBookBinding

class EndBookActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEndBookBinding

    // Guarda qual emoji foi selecionado (só visual por enquanto)
    private var selectedEmoji: ImageView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Tela cheia imersiva (igual às outras telas do leitor)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.isAppearanceLightStatusBars = false

        binding = ActivityEndBookBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupAnimations()
        setupEmojiSelection()
        setupBackButton()
    }

    // ─── Animações de entrada ────────────────────────────────────────────────

    private fun setupAnimations() {
        val fadeSlideUp = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)

        // Lumi aparece primeiro
        binding.imgLumi.alpha = 0f
        binding.lumiGlow.alpha = 0f
        binding.imgLumi.animate().alpha(1f).setDuration(600).setStartDelay(100).start()
        binding.lumiGlow.animate().alpha(1f).setDuration(800).setStartDelay(0).start()

        // Card sobe com delay
        binding.cardCompleted.translationY = 40f
        binding.cardCompleted.alpha = 0f
        binding.cardCompleted.animate()
            .translationY(0f).alpha(1f)
            .setDuration(500).setStartDelay(300).start()

        // Pergunta e emojis aparecem depois
        binding.tvReactionQuestion.alpha = 0f
        binding.layoutReactions.alpha = 0f
        binding.tvReactionQuestion.animate().alpha(1f).setDuration(400).setStartDelay(600).start()
        binding.layoutReactions.animate().alpha(1f).setDuration(400).setStartDelay(750).start()

        // Botão por último
        binding.btnBackToWorld.alpha = 0f
        binding.btnBackToWorld.animate().alpha(1f).setDuration(400).setStartDelay(900).start()
    }

    // ─── Seleção de emoji (só visual) ───────────────────────────────────────

    private fun setupEmojiSelection() {
        val emojis = listOf(
            binding.emojiHappy,
            binding.emojiThinking,
            binding.emojiLove,
            binding.emojiSurprised,
            binding.emojiLaugh
        )

        emojis.forEach { emoji ->
            emoji.setOnClickListener {
                selectEmoji(it as ImageView, emojis)
            }
        }
    }

    private fun selectEmoji(tapped: ImageView, all: List<ImageView>) {
        // Deseleciona o anterior
        selectedEmoji?.apply {
            animate().scaleX(1f).scaleY(1f).setDuration(150).start()
            isSelected = false
        }

        // Seleciona o novo
        tapped.animate().scaleX(1.25f).scaleY(1.25f).setDuration(150).start()
        tapped.isSelected = true
        selectedEmoji = tapped

        // Opacidade: selecionado cheio, outros reduzidos
        all.forEach { emoji ->
            val alpha = if (emoji == tapped) 1f else 0.45f
            emoji.animate().alpha(alpha).setDuration(150).start()
        }
    }

    // ─── Botão voltar ao Home ────────────────────────────────────────────────

    private fun setupBackButton() {
        binding.btnBackToWorld.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java).apply {
                // Limpa a back stack para não voltar ao livro
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }
    }
}