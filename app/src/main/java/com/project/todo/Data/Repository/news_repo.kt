package com.project.todo.Data.Repository

import com.project.todo.Data.Entity.news.worldnews
import com.project.todo.Data.api.RetrofitInstance

class NewsRepository {

    suspend fun getIndianNews(
        category: String? = null
    ): worldnews {
        return RetrofitInstance.worldNewsApi
            .getIndianNews(category = category)
    }
}
