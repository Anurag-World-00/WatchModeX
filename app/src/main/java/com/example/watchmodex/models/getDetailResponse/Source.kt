package com.example.watchmodex.models.getDetailResponse

data class Source(
    val android_url: String,
    val episodes: Int,
    val format: String,
    val ios_url: String,
    val name: String,
    val price: Any,
    val region: String,
    val seasons: Int,
    val source_id: Int,
    val type: String,
    val web_url: String
)