package com.javier.findfilms.activities

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.javier.findfilms.data.Film
import com.javier.findfilms.data.FilmsService
import com.javier.findfilms.data.Rating
import com.javier.findfilms.databinding.ActivityDetailBinding
import com.squareup.picasso.Picasso
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val API_KEY = "8e074318"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val id = intent.getStringExtra(EXTRA_FILM_ID)
        if (id != null) {
            fetchFilmDetails(id)
        } else {
            Toast.makeText(this, "Error loading film", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun fetchFilmDetails(id: String) {
        binding.progressBar.visibility = View.VISIBLE

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val film = FilmsService.getInstance().getFilmById(id, API_KEY)

                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    displayFilm(film)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(
                        this@DetailActivity,
                        "Error loading details: ${e.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                }
            }
        }
    }

    private fun displayFilm(film: Film) {
        with(binding) {
            // Información básica
            title.text = film.title
            year.text = film.year.ifEmpty { "N/A" }
            runtime.text = film.runtime.ifEmpty { "N/A" }
            rated.text = film.rated.ifEmpty { "N/A" }
            released.text = film.released.ifEmpty { "N/A" }

            // Género, país e idioma
            genre.text = film.genre.ifEmpty { "N/A" }
            country.text = film.country.ifEmpty { "N/A" }
            language.text = film.language.ifEmpty { "N/A" }

            // Director, guionista y actores
            director.text = film.director.ifEmpty { "N/A" }
            writer.text = film.writer.ifEmpty { "N/A" }
            actors.text = film.actors.ifEmpty { "N/A" }

            // Plot
            plot.text = film.plot.ifEmpty { "No plot available" }

            // Premios y taquilla
            awards.text = film.awards.ifEmpty { "N/A" }
            boxOffice.text = film.boxOffice.ifEmpty { "N/A" }

            // ⭐ Rating IMDb en el chip
            val ratingText = if (film.imdbRating != "N/A" && film.imdbRating.isNotEmpty()) {
                "⭐ ${film.imdbRating}"
            } else {
                "⭐ N/A"
            }
            ratingChip.text = ratingText

            // 📊 Ratings adicionales (Rotten Tomatoes, Metacritic)
            setupRatings(film.ratings)

            // Poster
            Picasso.get()
                .load(film.poster)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .into(poster)
        }
    }

    private fun setupRatings(ratings: List<Rating>?) {
        val container = binding.ratingsContainer
        container.removeAllViews()

        ratings?.take(3)?.forEach { rating ->
            val tv = TextView(this).apply {
                text = "${rating.source}: ${rating.value}"
                textSize = 14f
                setTextColor(resources.getColor(android.R.color.black, null))
                setPadding(8, 4, 8, 4)
                layoutParams = LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )
            }
            container.addView(tv)
        }

        // Si no hay ratings, mostrar mensaje
        if (ratings.isNullOrEmpty()) {
            val tv = TextView(this).apply {
                text = "No additional ratings"
                textSize = 14f
                setTextColor(resources.getColor(android.R.color.darker_gray, null))
                layoutParams = LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )
            }
            container.addView(tv)
        }
    }

    companion object {
        const val EXTRA_FILM_ID = "imdbID"
    }
}