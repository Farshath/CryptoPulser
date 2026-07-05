package com.farshath.cryptopulse.data.model

import com.google.gson.annotations.SerializedName

data class CoinDTO(
    val id: String,
    val symbol: String,
    val name: String,
    val image: String,
    @SerializedName("current_price") val currentPrice: Double,
    @SerializedName("market_cap") val marketCap: Long,
    @SerializedName("market_cap_rank") val marketCapRank: Int,
    @SerializedName("total_volume") val totalVolume: Long,
    @SerializedName("price_change_percentage_24h") val priceChangePercentage24h: Double
)
