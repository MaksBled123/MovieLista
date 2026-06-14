package com.example.movielist.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.movielist.databinding.FragmentAddMovieBinding

class AddMovieFragment : Fragment() {

    private lateinit var binding: FragmentAddMovieBinding
    private val viewModel: MovieViewModel by activityViewModels()

    private val adapter = SearchAdapter { result ->
        val action = AddMovieFragmentDirections.actionAddToDetail(result.imdbId)
        findNavController().navigate(action)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentAddMovieBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvSearchResults.adapter = adapter

        binding.btnSearch.setOnClickListener {
            val query = binding.etSearch.text.toString().trim()
            if (query.isNotEmpty()) viewModel.searchMovies(query)
        }

        // Obserwuj wyniki - aktualizuj liste gdy przyjda z API
        viewModel.searchResults.observe(viewLifecycleOwner) { results ->
            adapter.setResults(results)
            binding.tvNoResults.visibility = if (results.isEmpty()) View.VISIBLE else View.GONE
        }
    }
}
