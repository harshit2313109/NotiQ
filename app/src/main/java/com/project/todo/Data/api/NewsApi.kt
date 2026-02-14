package com.project.todo.Data.api

import com.project.todo.Data.Entity.news.worldnews
import retrofit2.http.GET
import retrofit2.http.Query

interface WorldNewsApi {

    @GET("search-news")
    suspend fun getIndianNews(
        @Query("country") country: String = "in",
        @Query("language") language: String = "en",
        @Query("categories") category: String? = null,
        @Query("api-key") apiKey: String =
            ApiConstants.WORLD_NEWS_API_KEY
    ): worldnews
}
