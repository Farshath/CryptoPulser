package com.farshath.cryptopulse.data.repository

import com.farshath.cryptopulse.data.api.NewsApi
import com.farshath.cryptopulse.domain.model.News
import com.farshath.cryptopulse.domain.repository.NewsRepository
import com.farshath.cryptopulse.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val api: NewsApi
) : NewsRepository {

    override fun getNews(): Flow<Resource<List<News>>> = flow {
        emit(Resource.Loading())
        try {
            // Using a placeholder/empty string for API key, user should provide their own
            val response = api.getNews(apiKey = "") 
            val news = response.results.map { dto ->
                News(
                    title = dto.title,
                    url = dto.url,
                    publishedAt = dto.publishedAt,
                    source = dto.source.title
                )
            }
            emit(Resource.Success(news))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Failed to fetch news"))
        }
    }
}
