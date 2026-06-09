package com.example.lumiere

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.lumiere.databinding.ActivityReaderBinding

class ReaderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReaderBinding
    private var endBookLaunched = false  // ← evita abrir EndBook duas vezes

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReaderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bookTitle = intent.getStringExtra("BOOK_TITLE") ?: ""
        val pages = getBookPages(bookTitle)

        if (pages.isEmpty()) {
            Toast.makeText(this, "Modo leitura em breve! 📚", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        setupReader(pages)
        setupBackButton()
    }

    private fun setupReader(pages: List<BookPage>) {
        binding.viewpagerReader.adapter = ReaderAdapter(pages)

        binding.viewpagerReader.registerOnPageChangeCallback(object :
            ViewPager2.OnPageChangeCallback() {

            override fun onPageSelected(position: Int) {
                val total   = pages.size
                // Garante que o indicador trave no total real de páginas e não mostre ex: "4 / 3"
                val current = if (position < total) position + 1 else total

                binding.tvPageCount.text = "$current / $total"
                val progress = (current.toFloat() / total.toFloat() * 100).toInt()
                binding.progressReading.progress = progress
            }

            // Detecta perfeitamente o arrasto além da última página de história
            override fun onPageScrolled(
                position: Int,
                positionOffset: Float,
                positionOffsetPixels: Int
            ) {
                if (position == pages.size - 1 && positionOffset > 0.3f && !endBookLaunched) {
                    endBookLaunched = true
                    launchEndBook()
                }
            }
        })
    }

    private fun launchEndBook() {
        val intent = Intent(this, EndBookActivity::class.java).apply {
            putExtra("BOOK_TITLE", intent.getStringExtra("BOOK_TITLE"))
        }
        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        finish()
    }

    private fun setupBackButton() {
        binding.btnBack.setOnClickListener { finish() }
    }

    private fun getBookPages(bookTitle: String): List<BookPage> {
        return when {
            bookTitle.contains("Mágico", ignoreCase = true) ||
                    bookTitle.contains("Wizard", ignoreCase = true) -> listOf(

                BookPage(
                    imageRes = R.drawable.asset_book_ilustration_3,
                    title    = "Um Leão Covarde",
                    text     = "Entre as árvores da floresta ecoou um rugido forte, mas Dorothy logo percebeu que ele escondia um coração inseguro. O grande leão abaixou a cabeça e confessou que tinha medo de quase tudo.\n\nCom um sorriso gentil, Dorothy disse que coragem não significa nunca sentir medo. Animado pelas palavras da garota, o Leão Covarde juntou-se ao grupo, dando os primeiros passos de uma amizade que mudaria sua jornada."
                ),
                BookPage(
                    imageRes = R.drawable.asset_book_ilustration_1,
                    title    = "Pela estrada de tijolos Amarelos",
                    text     = "Pela brilhante Estrada de Tijolos Amarelos, Dorothy seguia em direção à Cidade das Esmeraldas ao lado de seus novos amigos. O Espantalho sonhava em ter mais inteligência, o Homem de Lata desejava um coração e o Leão Covarde buscava coragem.\n\nEnquanto caminhavam, compartilhavam histórias, enfrentavam pequenos desafios e ajudavam uns atuando juntos. A cada passo, a amizade entre eles ficava mais forte, e a esperança de encontrar o poderoso Mágico de Oz iluminava seus corações como uma estrela guiando o caminho."
                ),
                BookPage(
                    imageRes = R.drawable.asset_book_ilustration_2,
                    title    = "O segredo do Mágico",
                    text     = "Depois de muitas aventuras, Dorothy e seus amigos finalmente chegaram à Cidade das Esmeraldas e foram recebidos pelo grande Mágico de Oz. Cada um pediu aquilo que mais desejava: inteligência, coração, coragem e uma maneira de voltar para casa.\n\nMas, ao investigarem mais de perto, descobriram um segredo surpreendente: o poderoso Mágico de Oz era apenas um homem comum usando truques para parecer extraordinário. Apesar della decepção, os amigos perceberam que já possuíam o que procuravam."
                )
            )
            else -> emptyList()
        }
    }

    data class BookPage(
        val imageRes: Int,
        val title:    String,
        val text:     String
    )

    inner class ReaderAdapter(private val pages: List<BookPage>) :
        RecyclerView.Adapter<ReaderAdapter.PageVH>() {

        inner class PageVH(parent: ViewGroup) : RecyclerView.ViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_reader_page, parent, false)
        ) {
            val image: ImageView = itemView.findViewById(R.id.iv_page_image)
            val title: TextView  = itemView.findViewById(R.id.tv_page_title)
            val text:  TextView  = itemView.findViewById(R.id.tv_page_text)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = PageVH(parent)

        override fun onBindViewHolder(holder: PageVH, position: Int) {
            if (position < pages.size) {
                // Renderiza o conteúdo das páginas reais normalmente
                val page = pages[position]
                holder.image.setImageResource(page.imageRes)
                holder.title.text = page.title
                holder.text.text  = page.text
            } else {
                // Remove elementos visuais na página fantasma para dar o efeito de transição limpa
                holder.image.setImageDrawable(null)
                holder.title.text = ""
                holder.text.text  = ""
            }
        }

        // Retorna o tamanho real + 1 espaço fantasma para liberar o scroll lateral do ViewPager2
        override fun getItemCount() = pages.size + 1
    }
}