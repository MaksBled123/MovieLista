package com.example.movielist.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movielist.databinding.ItemSearchResultBinding
import com.example.movielist.network.SearchResult

// Adapter dla listy wynikow wyszukiwania
class SearchAdapter(
    private val onItemClick: (SearchResult) -> Unit
) : RecyclerView.Adapter<SearchAdapter.SearchViewHolder>() {

    private var results = listOf<SearchResult>()

    fun setResults(newResults: List<SearchResult>) {
        results = newResults
        notifyDataSetChanged()
    }

    inner class SearchViewHolder(private val binding: ItemSearchResultBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(result: SearchResult) {
            binding.tvTitle.text = result.title
            binding.tvYear.text = result.year

            Glide.with(binding.root)
                .load(result.poster)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivPoster)

            binding.root.setOnClickListener { onItemClick(result) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        SearchViewHolder(ItemSearchResultBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: SearchViewHolder, position: Int) =
        holder.bind(results[position])

    override fun getItemCount() = results.size
}
