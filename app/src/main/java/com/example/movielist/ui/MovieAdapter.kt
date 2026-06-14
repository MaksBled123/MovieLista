package com.example.movielist.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movielist.data.MovieEntity
import com.example.movielist.databinding.ItemMovieBinding

// Adapter dla glownej listy zapisanych filmow
class MovieAdapter(
    private val onItemClick: (MovieEntity) -> Unit,
    private val onItemLongClick: (MovieEntity) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    private var movies = listOf<MovieEntity>()

    fun setMovies(newMovies: List<MovieEntity>) {
        movies = newMovies
        notifyDataSetChanged()
    }

    inner class MovieViewHolder(private val binding: ItemMovieBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: MovieEntity) {
            binding.tvTitle.text = movie.title
            binding.tvYear.text = movie.year
            binding.tvRating.text = "* ${movie.rating}"

            // Glide laduje obrazek z URL i obsluguje cache
            Glide.with(binding.root)
                .load(movie.poster)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivPoster)

            binding.root.setOnClickListener { onItemClick(movie) }
            binding.root.setOnLongClickListener {
                onItemLongClick(movie)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        MovieViewHolder(ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) =
        holder.bind(movies[position])

    override fun getItemCount() = movies.size
}
