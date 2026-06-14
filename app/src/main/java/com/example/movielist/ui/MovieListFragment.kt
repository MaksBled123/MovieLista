package com.example.movielist.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.movielist.R
import com.example.movielist.databinding.FragmentMovieListBinding
import com.google.android.material.snackbar.Snackbar

class MovieListFragment : Fragment() {

    private lateinit var binding: FragmentMovieListBinding
    private val viewModel: MovieViewModel by activityViewModels()

    private val adapter = MovieAdapter(
        onItemClick = { movie ->
            val action = MovieListFragmentDirections.actionListToDetail(movie.imdbId)
            findNavController().navigate(action)
        },
        onItemLongClick = { movie ->
            DeleteDialogFragment(
                movieTitle = movie.title,
                onConfirm = {
                    viewModel.deleteMovie(movie)
                    Snackbar.make(requireView(), "Usunieto: ${movie.title}", Snackbar.LENGTH_SHORT).show()
                }
            ).show(parentFragmentManager, "DeleteDialog")
        }
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentMovieListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvMovies.adapter = adapter

        // Obserwuj zmiany w bazie - lista odswieza sie automatycznie
        viewModel.savedMovies.observe(viewLifecycleOwner) { movies ->
            adapter.setMovies(movies)
            binding.tvEmpty.visibility = if (movies.isEmpty()) View.VISIBLE else View.GONE
        }

        // FAB -> ekran wyszukiwania
        binding.fabAdd.setOnClickListener {
            findNavController().navigate(R.id.action_list_to_add)
        }
    }
}
