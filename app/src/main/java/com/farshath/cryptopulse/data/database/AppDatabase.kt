package com.farshath.cryptopulse.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.farshath.cryptopulse.data.dao.CoinDao
import com.farshath.cryptopulse.data.entity.FavoriteCoinEntity

@Database(entities = [FavoriteCoinEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun coinDao(): CoinDao
}
