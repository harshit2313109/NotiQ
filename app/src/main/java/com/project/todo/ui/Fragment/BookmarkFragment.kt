package com.project.todo.ui.fragment

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.project.todo.Data.Entity.news.New
import com.project.todo.R
import com.project.todo.databinding.FragmentBookmarkBinding
import com.project.todo.ui.activity.NewsDetailActivity
import com.project.todo.ui.adapter.bookmarkAdapter
import com.project.todo.ui.viewmodel.BookmarkViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class BookmarkFragment : Fragment(R.layout.fragment_bookmark) {

    private var _binding: FragmentBookmarkBinding? = null
    private val binding get() = _binding!!

    private val viewModel: BookmarkViewModel by viewModels()
    private lateinit var adapter: bookmarkAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentBookmarkBinding.bind(view)

        binding.tvSelectedDate.setOnClickListener {
            viewModel.resetToToday()
        }

        adapter = bookmarkAdapter(
            onItemClick = { news ->

                val intent =
                    Intent(requireContext(), NewsDetailActivity::class.java)

                intent.putExtra(
                    "news",
                    New(
                        authors = emptyList(),
                        category = news.category ?: "News",
                        id = 0,
                        image = news.image ?: "",
                        language = "en",
                        publish_date = news.publishedDate,
                        sentiment = 0.0,
                        source_country = "IN",
                        summary = news.summary ?: "", // ✅ NOW AVAILABLE
                        text = news.text ?: "",       // ✅ NOW AVAILABLE
                        title = news.title,
                        url = news.url,
                        video = ""
                    )
                )
                startActivity(intent)
            },
            onDeleteClick = { news ->
                viewModel.removeBookmark(news.url)
            }
        )

        binding.rvBookmarks.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@BookmarkFragment.adapter
        }

        // 🔹 Observe filtered bookmarks (changes with date)
        viewModel.bookmarks.observe(viewLifecycleOwner) {
            adapter.submitList(it)
            binding.tvEmpty.visibility =
                if (it.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.btnPrevDate.setOnClickListener {
            viewModel.moveToPreviousDay()
        }

        binding.btnNextDate.setOnClickListener {
            viewModel.moveToNextDay()
        }



        viewModel.selectedDate.observe(viewLifecycleOwner) { date ->
            binding.tvSelectedDate.text =
                date.format(
                    DateTimeFormatter.ofPattern("EEE, dd MMM yyyy")
                )
        }

        binding.ivCalendar.setOnClickListener {

            val currentDate =
                viewModel.selectedDate.value ?: LocalDate.now()

            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    viewModel.setDate(
                        LocalDate.of(year, month + 1, day)
                    )
                },
                currentDate.year,
                currentDate.monthValue - 1,
                currentDate.dayOfMonth
            ).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

