package com.example.watchmodex.models

data class Title(
    val id: Int,
    val imdb_id: String,
    val title: String,
    val tmdb_id: Int,
    val tmdb_type: String,
    var type: String,
    val year: Int
)