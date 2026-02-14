package com.project.todo.ui.activity

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.project.todo.Data.Entity.news.New
import com.project.todo.R
import com.project.todo.databinding.ActivityNewsDetailBinding
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class NewsDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNewsDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewsDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        @Suppress("DEPRECATION")
        val news = intent.getParcelableExtra<New>("news")

        binding.tvTitle.text = news?.title
        binding.tvCategory.text = news?.category ?: "News"

        val dateTime = news?.publish_date.orEmpty()
        if (dateTime.contains(" ")) {
            val parts = dateTime.split(" ")
            binding.tvDate.text = parts[0]
            binding.tvTime.text = parts.getOrNull(1).orEmpty()
        }

        binding.tvContent.text =
            when {
                !news?.text.isNullOrBlank() -> news.text
                !news?.summary.isNullOrBlank() -> news.summary
                else -> "No content available"
            }

        if (!news?.image.isNullOrBlank()) {
            binding.ivNewsImage.visibility = View.VISIBLE
            binding.tvNoImage.visibility = View.GONE

            Glide.with(this)
                .load(news!!.image)
                .placeholder(R.drawable.placeholder)
                .error(R.drawable.placeholder)
                .into(binding.ivNewsImage)
        } else {
            binding.ivNewsImage.visibility = View.GONE
            binding.tvNoImage.visibility = View.VISIBLE
        }

    }
}

