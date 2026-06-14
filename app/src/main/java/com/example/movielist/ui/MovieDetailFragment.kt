package com.example.movielist.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.example.movielist.databinding.FragmentMovieDetailBinding

class MovieDetailFragment : Fragment() {

    private lateinit var binding: FragmentMovieDetailBinding
    private val viewModel: MovieViewModel by activityViewModels()
    private val args: MovieDetailFragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentMovieDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Zaladuj dane filmu na podstawie przekazanego ID
        viewModel.loadMovieDetail(args.imdbId)

        // Obserwuj szczegoly - uzupelnij widoki gdy dane przyjda
        viewModel.selectedMovie.observe(viewLifecycleOwner) { movie ->
            movie ?: return@observe
            binding.tvTitle.text = movie.title
            binding.tvYear.text = movie.year
            binding.tvRating.text = "* ${movie.rating}"
            binding.tvPlot.text = movie.plot

            Glide.with(this).load(movie.poster)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivPoster)

            binding.btnToggleSave.setOnClickListener { viewModel.toggleSaved(movie) }
        }

        // Zmien tekst przycisku w zaleznosci od stanu
        viewModel.isMovieSaved.observe(viewLifecycleOwner) { saved ->
            binding.btnToggleSave.text = if (saved) "Usun z listy" else "Dodaj do listy"
        }
    }
}
