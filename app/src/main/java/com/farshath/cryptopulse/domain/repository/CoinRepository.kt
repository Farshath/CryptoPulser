package com.farshath.cryptopulse.domain.repository

import com.farshath.cryptopulse.domain.model.Coin
import com.farshath.cryptopulse.domain.model.CoinDetail
import com.farshath.cryptopulse.utils.Resource
import kotlinx.coroutines.flow.Flow

interface CoinRepository {
    fun getCoins(currency: String, page: Int): Flow<Resource<List<Coin>>>
    fun getCoinDetail(id: String): Flow<Resource<CoinDetail>>
    fun getChartData(id: String, currency: String, days: String): Flow<Resource<List<Pair<Long, Double>>>>
    
    fun getFavorites(): Flow<List<Coin>>
    suspend fun toggleFavorite(coin: Coin)
    suspend fun isFavorite(id: String): Boolean
}
