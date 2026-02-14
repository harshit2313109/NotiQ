package com.project.todo.Data.Entity.news

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class New(
    val authors: List<String>?,
    val category: String?,          // ✅ nullable
    val id: Int,
    val image: String?,             // ✅ nullable
    val language: String?,
    val publish_date: String?,      // ✅ nullable
    val sentiment: Double?,
    val source_country: String?,
    val summary: String?,           // ✅ nullable (THIS FIXES CURRENT CRASH)
    val text: String?,              // ✅ nullable
    val title: String,
    val url: String,
    val video: String?
) : Parcelable




