package com.project.todo.ui.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.project.todo.Data.Entity.news.New
import com.project.todo.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


class NewsAdapter(
    private val onItemClick: (New) -> Unit,
    private val onBookmarkClick: (New) -> Unit
) : ListAdapter<New, NewsAdapter.NewsViewHolder>(DiffCallback) {

    private var bookmarkedUrls: Set<String> = emptySet()

    fun updateBookmarks(urls: Set<String>) {
        bookmarkedUrls = urls
        notifyDataSetChanged()
    }

    inner class NewsViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.ivNewsImage)
        val category: TextView = view.findViewById(R.id.tvCategory)
        val title: TextView = view.findViewById(R.id.tvTitle)
        val date: TextView = view.findViewById(R.id.tvDate)
        val time: TextView = view.findViewById(R.id.tvTime)
        val bookmark: ImageView = view.findViewById(R.id.ivBookmark)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.news_card, parent, false)
        return NewsViewHolder(view)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val news = getItem(position)

        Log.d("NEWS_DATE", "raw publish_date = ${news.publish_date}")

        holder.title.text = news.title ?: "No title"

        holder.category.text =
            news.category?.replaceFirstChar { it.uppercase() } ?: "News"

        val publishDate = news.publish_date

        if (!publishDate.isNullOrEmpty()) {

            when {
                // ISO format
                publishDate.contains("T") -> {
                    val parts = publishDate.split("T")
                    holder.date.text = parts.getOrNull(0) ?: "--"
                    holder.time.text = parts.getOrNull(1)?.take(5) ?: "--"
                }

                // WorldNews format
                publishDate.contains(" ") -> {
                    val parts = publishDate.split(" ")
                    holder.date.text = parts.getOrNull(0) ?: "--"
                    holder.time.text = parts.getOrNull(1)?.take(5) ?: "--"
                }

                // Date only
                else -> {
                    holder.date.text = publishDate
                    holder.time.text = "--"
                }
            }

        } else {
            holder.date.text = "--"
            holder.time.text = "--"
        }


        Glide.with(holder.itemView.context)
            .load(news.image)
            .placeholder(R.drawable.placeholder)
            .error(R.drawable.placeholder)
            .into(holder.image)

        // BOOKMARK STATE (INSTANT)
        val isSaved = bookmarkedUrls.contains(news.url)
        holder.bookmark.setImageResource(
            if (isSaved)
                R.drawable.agenda
            else
                R.drawable.bookmark1
        )

        // BOOKMARK CLICK
        holder.bookmark.setOnClickListener {
            onBookmarkClick(news)
        }

        holder.itemView.setOnClickListener {
            onItemClick(news)
        }
    }

    companion object {
        val DiffCallback = object : DiffUtil.ItemCallback<New>() {
            override fun areItemsTheSame(a: New, b: New) = a.url == b.url
            override fun areContentsTheSame(a: New, b: New) = a == b
        }
    }
}


//class NewsAdapter(
//    private val onItemClick: (New) -> Unit
//) : ListAdapter<New, NewsAdapter.NewsViewHolder>(DiffCallback) {
//
//    inner class NewsViewHolder(itemView: View) :
//        RecyclerView.ViewHolder(itemView) {
//
//        val image: ImageView = itemView.findViewById(R.id.ivNewsImage)
//        val category: TextView = itemView.findViewById(R.id.tvCategory)
//        val title: TextView = itemView.findViewById(R.id.tvTitle)
//        val date: TextView = itemView.findViewById(R.id.tvDate)
//        val time: TextView = itemView.findViewById(R.id.tvTime)
//    }
//
//    override fun onCreateViewHolder(
//        parent: ViewGroup,
//        viewType: Int
//    ): NewsViewHolder {
//
//        val view = LayoutInflater.from(parent.context)
//            .inflate(R.layout.news_card, parent, false)
//
//        return NewsViewHolder(view)
//    }
//
//    override fun onBindViewHolder(
//        holder: NewsViewHolder,
//        position: Int
//    ) {
//        val news = getItem(position)
//
//        // Title
//        holder.title.text = news.title
//
//        // Category
//        holder.category.text =
//            news.category.replaceFirstChar { it.uppercase() }
//
//        // Date & Time (from publish_date)
//        val parts = news.publish_date.split("T")
//        holder.date.text = parts[0] // YYYY-MM-DD
//        holder.time.text =
//            parts.getOrNull(1)?.take(5) ?: ""
//
//        // Image
//        Glide.with(holder.itemView.context)
//            .load(news.image)
//            .placeholder(R.drawable.placeholder)
//            .error(R.drawable.placeholder)
//            .into(holder.image)
//
//        holder.itemView.setOnClickListener {
//            onItemClick(news)
//        }
//    }
//
//    companion object {
//        private val DiffCallback =
//            object : DiffUtil.ItemCallback<New>() {
//
//                override fun areItemsTheSame(
//                    oldItem: New,
//                    newItem: New
//                ): Boolean {
//                    return oldItem.url == newItem.url
//                }
//
//                override fun areContentsTheSame(
//                    oldItem: New,
//                    newItem: New
//                ): Boolean {
//                    return oldItem == newItem
//                }
//            }
//    }
//}



