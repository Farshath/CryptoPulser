package com.farshath.cryptopulse.data.model

import com.google.gson.annotations.SerializedName

data class CoinDetailDTO(
    val id: String,
    val symbol: String,
    val name: String,
    val description: Description,
    val links: Links,
    val image: Image,
    @SerializedName("market_data") val marketData: MarketData
)

data class Description(
    val en: String
)

data class Links(
    val homepage: List<String>,
    @SerializedName("blockchain_site") val blockchainSite: List<String>,
    @SerializedName("repos_url") val reposUrl: ReposUrl
)

data class ReposUrl(
    val github: List<String>
)

data class Image(
    val large: String
)

data class MarketData(
    @SerializedName("current_price") val currentPrice: Map<String, Double>,
    @SerializedName("price_change_percentage_24h") val priceChangePercentage24h: Double,
    @SerializedName("market_cap") val marketCap: Map<String, Double>,
    @SerializedName("total_volume") val totalVolume: Map<String, Double>,
    @SerializedName("circulating_supply") val circulatingSupply: Double
)
