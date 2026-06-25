package com.javier.findfilms.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.javier.findfilms.data.FilmsService
import com.javier.findfilms.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: FilmAdapter
    private var searchJob: Job? = null
    private val API_KEY = "8e074318"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        setupSearchListeners()

        // Búsqueda inicial
        searchMovies("Shrek")
    }

    private fun setupRecyclerView() {
        adapter = FilmAdapter { position ->
            val film = adapter.getFilmAt(position)
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra(DetailActivity.EXTRA_FILM_ID, film.id)
            startActivity(intent)
        }

        binding.recyclerViewFilms.apply {
            adapter = this@MainActivity.adapter
            layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        }
    }

    private fun setupSearchListeners() {
        // Búsqueda con debounce (espera a que el usuario deje de escribir)
        binding.searchText.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                binding.btnClear.visibility = if (s.isNullOrEmpty()) View.GONE else View.VISIBLE
                searchDebounce(s.toString())
            }
            override fun afterTextChanged(s: android.text.Editable?) {}
        })

        // Botón de limpiar
        binding.btnClear.setOnClickListener {
            binding.searchText.text.clear()
        }
    }

    private fun searchDebounce(query: String) {
        searchJob?.cancel()
        searchJob = CoroutineScope(Dispatchers.Main).launch {
            delay(500) // Espera 500ms después de la última tecla
            if (query.length >= 2) {
                searchMovies(query)
            } else if (query.isEmpty()) {
                // Limpiar resultados si el query está vacío
                withContext(Dispatchers.Main) {
                    adapter.submitList(emptyList())  // ✅ CAMBIADO
                    showEmptyState(false)
                }
            }
        }
    }

    private fun searchMovies(query: String) {
        // Mostrar loading
        binding.progressBar.visibility = View.VISIBLE
        binding.emptyStateTextView.visibility = View.GONE

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = FilmsService.getInstance().searchFilms(query, API_KEY)
                val films = response.films ?: emptyList()

                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    adapter.submitList(films)  // ✅ CAMBIADO
                    showEmptyState(films.isEmpty())
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(
                        this@MainActivity,
                        "Error: ${e.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                    showEmptyState(true)
                }
            }
        }
    }

    private fun showEmptyState(show: Boolean) {
        binding.emptyStateTextView.visibility = if (show) View.VISIBLE else View.GONE
        binding.emptyStateTextView.text = if (binding.searchText.text.isNullOrEmpty()) {
            "🔍 Search for your favorite movies"
        } else {
            "🎬 No movies found\nTry a different search"
        }
    }
}