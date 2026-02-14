package com.project.todo.ui.fragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.project.todo.R
import com.project.todo.databinding.FragmentNewsBinding
import com.project.todo.ui.activity.NewsDetailActivity
import com.project.todo.ui.adapter.NewsAdapter
import com.project.todo.ui.viewmodel.NewsViewModel

class NewsFragment : Fragment(R.layout.fragment_news) {

    private var _binding: FragmentNewsBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: NewsViewModel
    private lateinit var newsAdapter: NewsAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentNewsBinding.bind(view)

        // ViewModel
        viewModel = ViewModelProvider(this)[NewsViewModel::class.java]


        viewModel.quotaExceeded.observe(viewLifecycleOwner) { exceeded ->
            if (exceeded) {
                binding.rvNews.visibility = View.GONE
                binding.quotaLayout.root.visibility = View.VISIBLE
            } else {
                binding.rvNews.visibility = View.VISIBLE
                binding.quotaLayout.root.visibility = View.GONE
            }
        }

        viewModel.quotaExceeded.observe(viewLifecycleOwner) { exceeded ->
            binding.categoryDropdown.isEnabled = !exceeded
        }

        // RecyclerView
        newsAdapter = NewsAdapter(
            onItemClick = { news ->
                val intent =
                    Intent(requireContext(), NewsDetailActivity::class.java)
                intent.putExtra("news", news)
                startActivity(intent)            },

            onBookmarkClick = { news ->
                viewModel.toggleBookmark(news)
            }
        )

        binding.rvNews.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = newsAdapter
            setHasFixedSize(true)
        }

        // Category Dropdown
        val categories = listOf(
            "All",
            "politics",
            "business",
            "sports",
            "technology",
            "health"
        )

        val dropdownAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            categories
        )

        binding.categoryDropdown.setAdapter(dropdownAdapter)
        binding.categoryDropdown.setText("All", false)

        binding.categoryDropdown.setOnItemClickListener { _, _, position, _ ->
            val selected =
                if (categories[position] == "All") null
                else categories[position]

            viewModel.fetchNewsByCategory(selected)
        }

        // Observe News
        viewModel.news.observe(viewLifecycleOwner) {
            newsAdapter.submitList(it)
        }

        // 🔥 Observe bookmarked URLs (IMPORTANT)
        viewModel.bookmarkedUrls.observe(viewLifecycleOwner) {
            newsAdapter.updateBookmarks(it)


        }

        // Initial load
        viewModel.fetchNewsByCategory(null)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

