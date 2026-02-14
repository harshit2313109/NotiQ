package com.project.todo.Data.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()


    // ✅ World News API (THIS ONE YOU USE NOW)
    val worldNewsApi: WorldNewsApi by lazy {
        Retrofit.Builder()
            .baseUrl(ApiConstants.WORLD_NEWS_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create(WorldNewsApi::class.java)
    }
}
