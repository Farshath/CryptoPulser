package com.farshath.cryptopulse.data.api

import com.farshath.cryptopulse.data.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {
    @GET("posts/")
    suspend fun getNews(
        @Query("auth_token") apiKey: String,
        @Query("public") public: Boolean = true
    ): NewsResponse
}
