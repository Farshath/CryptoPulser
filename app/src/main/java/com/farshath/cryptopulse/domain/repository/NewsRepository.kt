package com.farshath.cryptopulse.domain.repository

import com.farshath.cryptopulse.domain.model.News
import com.farshath.cryptopulse.utils.Resource
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getNews(): Flow<Resource<List<News>>>
}
