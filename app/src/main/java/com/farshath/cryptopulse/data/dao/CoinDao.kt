package com.farshath.cryptopulse.data.dao

import androidx.room.*
import com.farshath.cryptopulse.data.entity.FavoriteCoinEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CoinDao {
    @Query("SELECT * FROM favorite_coins")
    fun getAllFavorites(): Flow<List<FavoriteCoinEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(coin: FavoriteCoinEntity)

    @Delete
    suspend fun deleteFavorite(coin: FavoriteCoinEntity)

    @Query("SELECT EXISTS(SELECT * FROM favorite_coins WHERE id = :id)")
    suspend fun isFavorite(id: String): Boolean
}
