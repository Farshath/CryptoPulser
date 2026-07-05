package com.farshath.cryptopulse.data.repository

import com.farshath.cryptopulse.data.api.CoinGeckoApi
import com.farshath.cryptopulse.data.dao.CoinDao
import com.farshath.cryptopulse.data.entity.FavoriteCoinEntity
import com.farshath.cryptopulse.domain.model.Coin
import com.farshath.cryptopulse.domain.model.CoinDetail
import com.farshath.cryptopulse.domain.repository.CoinRepository
import com.farshath.cryptopulse.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val api: CoinGeckoApi,
    private val coinDao: CoinDao
) : CoinRepository {

    override fun getCoins(currency: String, page: Int): Flow<Resource<List<Coin>>> = flow {
        emit(Resource.Loading())
        try {
            val coinDtos = api.getCoins(currency = currency, page = page)
            val coins = coinDtos.map { dto ->
                Coin(
                    id = dto.id,
                    symbol = dto.symbol,
                    name = dto.name,
                    image = dto.image,
                    currentPrice = dto.currentPrice,
                    marketCap = dto.marketCap,
                    marketCapRank = dto.marketCapRank,
                    totalVolume = dto.totalVolume,
                    priceChangePercentage24h = dto.priceChangePercentage24h
                )
            }
            emit(Resource.Success(coins))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "An unexpected error occurred"))
        }
    }

    override fun getCoinDetail(id: String): Flow<Resource<CoinDetail>> = flow {
        emit(Resource.Loading())
        try {
            val dto = api.getCoinDetail(id)
            val detail = CoinDetail(
                id = dto.id,
                symbol = dto.symbol,
                name = dto.name,
                description = dto.description.en,
                image = dto.image.large,
                currentPrice = dto.marketData.currentPrice["usd"] ?: 0.0,
                priceChangePercentage24h = dto.marketData.priceChangePercentage24h,
                marketCap = dto.marketData.marketCap["usd"] ?: 0.0,
                totalVolume = dto.marketData.totalVolume["usd"] ?: 0.0,
                circulatingSupply = dto.marketData.circulatingSupply,
                homepage = dto.links.homepage.firstOrNull { it.isNotBlank() } ?: "",
                github = dto.links.reposUrl.github.firstOrNull { it.isNotBlank() } ?: "",
                blockchainExplorer = dto.links.blockchainSite.firstOrNull { it.isNotBlank() } ?: ""
            )
            emit(Resource.Success(detail))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Failed to fetch coin details"))
        }
    }

    override fun getChartData(id: String, currency: String, days: String): Flow<Resource<List<Pair<Long, Double>>>> = flow {
        emit(Resource.Loading())
        try {
            val chartDto = api.getMarketChart(id, currency, days)
            val points = chartDto.prices.map {
                it[0].toLong() to it[1]
            }
            emit(Resource.Success(points))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Failed to fetch chart data"))
        }
    }

    override fun getFavorites(): Flow<List<Coin>> {
        return coinDao.getAllFavorites().map { entities ->
            entities.map { entity ->
                Coin(
                    id = entity.id,
                    symbol = entity.symbol,
                    name = entity.name,
                    image = entity.image,
                    currentPrice = entity.currentPrice,
                    marketCap = 0, // Not stored in favorite entity for simplicity
                    marketCapRank = 0,
                    totalVolume = 0,
                    priceChangePercentage24h = entity.priceChangePercentage24h
                )
            }
        }
    }

    override suspend fun toggleFavorite(coin: Coin) {
        val entity = FavoriteCoinEntity(
            id = coin.id,
            symbol = coin.symbol,
            name = coin.name,
            image = coin.image,
            currentPrice = coin.currentPrice,
            priceChangePercentage24h = coin.priceChangePercentage24h
        )
        if (coinDao.isFavorite(coin.id)) {
            coinDao.deleteFavorite(entity)
        } else {
            coinDao.insertFavorite(entity)
        }
    }

    override suspend fun isFavorite(id: String): Boolean {
        return coinDao.isFavorite(id)
    }
}
