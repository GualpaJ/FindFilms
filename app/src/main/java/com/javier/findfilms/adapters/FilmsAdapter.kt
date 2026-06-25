package com.javier.findfilms.activities

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.javier.findfilms.data.Film
import com.javier.findfilms.databinding.ItemFilmBinding
import com.squareup.picasso.Picasso

class FilmAdapter(
    private val onClick: (position: Int) -> Unit
) : ListAdapter<Film, FilmAdapter.FilmViewHolder>(FilmDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmViewHolder {
        val binding = ItemFilmBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FilmViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FilmViewHolder, position: Int) {
        val film = getItem(position)
        holder.bind(film)
        holder.itemView.setOnClickListener {
            onClick(position)
        }
    }

    fun getFilmAt(position: Int): Film = getItem(position)

    class FilmViewHolder(
        private val binding: ItemFilmBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(film: Film) {
            binding.apply {
                title.text = film.title ?: "Unknown Title"
                year.text = film.year ?: "N/A"

                val ratingValue = film.imdbRating
                if (!ratingValue.isNullOrEmpty() && ratingValue != "N/A") {
                    rating.text = "⭐ $ratingValue"
                    rating.visibility = View.VISIBLE
                } else {
                    rating.visibility = View.GONE
                }

                type.text = film.type ?: "Movie"

                // Poster
                Picasso.get()
                    .load(film.poster)
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.ic_menu_report_image)
                    .into(poster)
            }
        }
    }

    class FilmDiffCallback : DiffUtil.ItemCallback<Film>() {
        override fun areItemsTheSame(oldItem: Film, newItem: Film): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Film, newItem: Film): Boolean =
            oldItem == newItem
    }
}