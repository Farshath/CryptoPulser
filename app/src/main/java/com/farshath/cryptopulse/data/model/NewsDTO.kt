package com.farshath.cryptopulse.data.model

import com.google.gson.annotations.SerializedName

data class NewsResponse(
    val results: List<NewsDTO>
)

data class NewsDTO(
    val title: String,
    val url: String,
    @SerializedName("published_at") val publishedAt: String,
    val source: NewsSourceDTO
)

data class NewsSourceDTO(
    val title: String,
    val domain: String
)
