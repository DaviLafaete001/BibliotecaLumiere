package com.example.lumiere

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.lumiere.databinding.ActivityBookDetailBinding

// ─────────────────────────────────────────────
//  BookDetailActivity.kt
//  Colocar em: java/com/example/lumiere/
// ─────────────────────────────────────────────

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ── Recebe os dados do livro enviados pela HomeActivity ──
        val title    = intent.getStringExtra("BOOK_TITLE")    ?: "Título"
        val author   = intent.getStringExtra("BOOK_AUTHOR")   ?: "Autor"
        val synopsis = intent.getStringExtra("BOOK_SYNOPSIS") ?: ""
        val duration = intent.getStringExtra("BOOK_DURATION") ?: "—"
        val genre    = intent.getStringExtra("BOOK_GENRE")    ?: "—"
        val age      = intent.getStringExtra("BOOK_AGE")      ?: "—"
        val coverRes = intent.getIntExtra("BOOK_COVER", R.drawable.asset_cover_1)

        // ── Preenche a tela com os dados recebidos ──
        binding.ivBookCover.setImageResource(coverRes)
        binding.tvBookTitle.text  = title
        binding.tvBookAuthor.text = author
        binding.tvSynopsis.text   = synopsis
        binding.tvDuration.text   = duration
        binding.tvGenre.text      = genre
        binding.tvAge.text        = age

        // ── Botão voltar ──
        binding.btnBack.setOnClickListener {
            finish()
        }

        // ── Botão favoritar (alterna ícone) ──
        var isFavorited = false
        binding.btnFavorite.setOnClickListener {
            isFavorited = !isFavorited
            binding.btnFavorite.setImageResource(
                if (isFavorited) R.drawable.ic_favorite
                else             R.drawable.ic_bookmark_border
            )
        }

        // ── Botão "Começar a Leitura" → abre o ReaderActivity ──
        // ← CORREÇÃO: renomeado para readerIntent para não conflitar
        //   com o "intent" da Activity ao recuperar o título
        binding.btnStartReading.setOnClickListener {
            val readerIntent = Intent(this, ReaderActivity::class.java).apply {
                putExtra("BOOK_TITLE", title)
            }
            startActivity(readerIntent)
        }
    }
}