package com.project.todo.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.project.todo.Data.Entity.bookmarknews.BookmarkedNews
import com.project.todo.R
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

class bookmarkAdapter(
    private val onItemClick: (BookmarkedNews) -> Unit,
    private val onDeleteClick: (BookmarkedNews) -> Unit
) : ListAdapter<BookmarkedNews, bookmarkAdapter.BookmarkViewHolder>(DiffCallback) {

    inner class BookmarkViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val title: TextView = itemView.findViewById(R.id.tvTitle)
        val category: TextView = itemView.findViewById(R.id.tvCategory)
        val date: TextView = itemView.findViewById(R.id.tvDate)
        val time: TextView = itemView.findViewById(R.id.tvTime)
        val image: ImageView = itemView.findViewById(R.id.ivNewsImage)
        val delete: ImageView = itemView.findViewById(R.id.ivBookmark)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int)
            : BookmarkViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.news_card, parent, false)

        return BookmarkViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookmarkViewHolder, position: Int) {
        val item = getItem(position)

        holder.title.text = item.title
        holder.category.text = item.category ?: "News"

        val publishDate = item.publishedDate

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }

        if (!publishDate.isNullOrEmpty()) {
            when {
                publishDate.contains(" ") -> {
                    val parts = publishDate.split(" ")
                    holder.date.text = parts.getOrNull(0) ?: "--"
                    holder.time.text = parts.getOrNull(1)?.take(5) ?: "--"
                }
                publishDate.contains("T") -> {
                    val parts = publishDate.split("T")
                    holder.date.text = parts.getOrNull(0) ?: "--"
                    holder.time.text = parts.getOrNull(1)?.take(5) ?: "--"
                }
                else -> {
                    holder.date.text = publishDate
                    holder.time.text = "--"
                }
            }
        } else {
            holder.date.text = "--"
            holder.time.text = "--"
        }

        if (!item.image.isNullOrEmpty()) {
            Glide.with(holder.itemView.context)
                .load(item.image)
                .placeholder(R.drawable.placeholder)
                .error(R.drawable.placeholder)
                .into(holder.image)
        } else {
            holder.image.setImageResource(R.drawable.placeholder)
        }

        holder.delete.setImageResource(R.drawable.dustbin)

        holder.delete.setOnClickListener {
            onDeleteClick(item)
        }
    }

    companion object {
        private val DiffCallback =
            object : DiffUtil.ItemCallback<BookmarkedNews>() {

                override fun areItemsTheSame(
                    oldItem: BookmarkedNews,
                    newItem: BookmarkedNews
                ): Boolean =
                    oldItem.url == newItem.url

                override fun areContentsTheSame(
                    oldItem: BookmarkedNews,
                    newItem: BookmarkedNews
                ): Boolean =
                    oldItem == newItem
            }
    }
}
