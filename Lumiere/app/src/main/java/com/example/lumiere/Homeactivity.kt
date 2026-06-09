package com.example.lumiere

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.lumiere.databinding.ActivityHomeBinding

// ─────────────────────────────────────────────
//  HomeActivity.kt  ← versão atualizada
//  Agora ao tocar num livro abre BookDetailActivity
//  Colocar em: java/com/example/lumiere/
// ─────────────────────────────────────────────

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    // ── Lista de livros com todos os dados ──────
    private val books = listOf(
        BookItem(
            coverRes = R.drawable.asset_cover_1,
            title    = "A volta de Mary Poppins",
            author   = "Por P.L Travers • Ilustrações de Mary Shepard",
            synopsis = "A Volta de Mary Poppins é um livro infantil escrito por P. L. Travers que conta a história do retorno da misteriosa babá Mary Poppins à casa da família Banks. Com sua presença mágica e seu jeito único, ela leva as crianças a viverem novas aventuras cheias de fantasia e descobertas. Ao longo da história, encontros surpreendentes e acontecimentos extraordinários transformam momentos comuns em experiências inesquecíveis. Juntos, eles aprendem importantes lições sobre imaginação, respeito e crescimento. A obra é um clássico da literatura infantil e continua encantando leitores de todas as idades.",
            duration = "20 min",
            genre    = "Fantasia",
            age      = "6+ anos",
            rating   = "4.9"
        ),
        BookItem(
            coverRes = R.drawable.asset_cover_2,
            title    = "O Mágico de OZ",
            author   = "Por L. Frank Baum • Ilustrações de João Silva",
            synopsis = "O Mágico de Oz é um livro infantil  que conta a história de Dorothy, uma garota levada por um ciclone para a fantástica Terra de Oz. Para voltar para casa, ela embarca em uma jornada até a Cidade das Esmeraldas em busca do poderoso Mágico de Oz. No caminho, faz amizade com o Espantalho, o Homem de Lata e o Leão Covarde. Juntos, eles enfrentam desafios e descobrem que coragem, inteligência e bondade já existiam dentro deles. A obra é um clássico da literatura infantil e continua encantando leitores de todas as idades.",
            duration = "15 min",
            genre    = "Fantasia",
            age      = "8+ anos",
            rating   = "4.7"
        ),
        BookItem(
            coverRes = R.drawable.asset_cover_3,
            title    = "Peter Pan",
            author   = "Por J.M. Barrie • Ilustrações de Ana Costa",
            synopsis = "Peter Pan é um livro infantil escrito por J. M. Barrie que conta a história de um menino que se recusa a crescer e vive na mágica Terra do Nunca. Certo dia, Peter Pan leva Wendy Darling e seus irmãos para conhecer esse lugar repleto de aventuras. Lá, eles encontram fadas, sereias, os Meninos Perdidos e enfrentam o temido Capitão Gancho. Juntos, vivem grandes desafios enquanto aprendem sobre amizade, coragem e imaginação. A obra é um clássico da literatura infantil e continua encantando leitores de todas as idades.",
            duration = "18 min",
            genre    = "Aventura",
            age      = "7+ anos",
            rating   = "4.8"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBooks()
        setupAuthors()
        setupBottomNav()
    }

    // ── Carrossel de livros ──────────────────
    private fun setupBooks() {
        binding.rvBooks.adapter = BookAdapter(books) { book ->
            // Ao tocar num livro, abre a tela de detalhes passando os dados
            val intent = Intent(this, BookDetailActivity::class.java).apply {
                putExtra("BOOK_TITLE",    book.title)
                putExtra("BOOK_AUTHOR",   book.author)
                putExtra("BOOK_SYNOPSIS", book.synopsis)
                putExtra("BOOK_DURATION", book.duration)
                putExtra("BOOK_GENRE",    book.genre)
                putExtra("BOOK_AGE",      book.age)
                putExtra("BOOK_COVER",    book.coverRes)
            }
            startActivity(intent)
        }
    }

    // ── Carrossel de autores ─────────────────
    private fun setupAuthors() {
        val authors = listOf(
            AuthorItem(R.drawable.ic_gato,     "Clara\nCoruja"),
            AuthorItem(R.drawable.ic_elefante, "Rafa\nRaposa"),
            AuthorItem(R.drawable.ic_gato,     "Beto\nUrso"),
            AuthorItem(R.drawable.ic_elefante, "Cacá\nCapivara")
        )
        binding.rvAuthors.adapter = AuthorAdapter(authors)
    }

    // ── Bottom navigation ────────────────────
    private fun setupBottomNav() {
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home    -> true
                R.id.nav_explore -> true
                R.id.nav_shelf   -> true
                R.id.nav_profile -> true
                else             -> false
            }
        }
    }

    // ════════════════════════════════════════
    //  Data classes
    // ════════════════════════════════════════

    data class BookItem(
        val coverRes: Int,
        val title:    String,
        val author:   String,
        val synopsis: String,
        val duration: String,
        val genre:    String,
        val age:      String,
        val rating:   String
    )

    data class AuthorItem(
        val photoRes: Int,
        val name:     String
    )

    // ════════════════════════════════════════
    //  Adapter de Livros — agora com onClick
    // ════════════════════════════════════════

    inner class BookAdapter(
        private val items:   List<BookItem>,
        private val onClick: (BookItem) -> Unit
    ) : RecyclerView.Adapter<BookAdapter.BookVH>() {

        inner class BookVH(parent: ViewGroup) : RecyclerView.ViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_book, parent, false)
        ) {
            val cover:  ImageView = itemView.findViewById(R.id.iv_book_cover)
            val title:  TextView  = itemView.findViewById(R.id.tv_book_title)
            val author: TextView  = itemView.findViewById(R.id.tv_book_author)
            val rating: TextView  = itemView.findViewById(R.id.tv_book_rating)  // ← seu nome
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = BookVH(parent)

        override fun onBindViewHolder(holder: BookVH, position: Int) {
            val item = items[position]
            holder.cover.setImageResource(item.coverRes)
            holder.title.text  = item.title
            holder.author.text = item.author
            holder.rating.text = item.rating

            // Ao tocar no card, chama o onClick passando o livro
            holder.itemView.setOnClickListener { onClick(item) }
        }

        override fun getItemCount() = items.size
    }

    // ════════════════════════════════════════
    //  Adapter de Autores
    // ════════════════════════════════════════

    inner class AuthorAdapter(private val items: List<AuthorItem>) :
        RecyclerView.Adapter<AuthorAdapter.AuthorVH>() {

        inner class AuthorVH(parent: ViewGroup) : RecyclerView.ViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_author, parent, false)
        ) {
            val photo: ImageView = itemView.findViewById(R.id.iv_author_photo)
            val name:  TextView  = itemView.findViewById(R.id.tv_author_name)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = AuthorVH(parent)

        override fun onBindViewHolder(holder: AuthorVH, position: Int) {
            val item = items[position]
            holder.photo.setImageResource(item.photoRes)
            holder.name.text = item.name
        }

        override fun getItemCount() = items.size
    }
}