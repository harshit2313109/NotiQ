package com.project.todo.Data.Entity.news

data class worldnews(
    val available: Int,
    val news: List<New>,
    val number: Int,
    val offset: Int
)