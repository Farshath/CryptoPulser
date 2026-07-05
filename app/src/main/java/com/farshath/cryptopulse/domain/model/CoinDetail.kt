package com.farshath.cryptopulse.domain.model

data class CoinDetail(
    val id: String,
    val symbol: String,
    val name: String,
    val description: String,
    val image: String,
    val currentPrice: Double,
    val priceChangePercentage24h: Double,
    val marketCap: Double,
    val totalVolume: Double,
    val circulatingSupply: Double,
    val homepage: String,
    val github: String,
    val blockchainExplorer: String
)
