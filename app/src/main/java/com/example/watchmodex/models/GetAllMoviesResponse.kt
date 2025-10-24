package com.example.watchmodex.models

data class GetAllMoviesResponse(
    val page: Int,
    val titles: List<Title>,
    val total_pages: Int,
    val total_results: Int
)