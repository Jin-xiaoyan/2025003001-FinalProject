package com.example.campusnotedaily.data.dao

// import androidx.room.Dao
// import androidx.room.Insert
// import androidx.room.Query
// import androidx.room.Update
import com.example.campusnotedaily.data.entity.QuoteCacheEntity

// @Dao
interface QuoteCacheDao {
    // @Query("SELECT * FROM quote_cache WHERE id = 0")
    suspend fun getQuote(): QuoteCacheEntity?

    // @Insert
    suspend fun insertQuote(quote: QuoteCacheEntity)

    // @Update
    suspend fun updateQuote(quote: QuoteCacheEntity)
}