package com.example.campusnotedaily.data.entity

// import androidx.room.Entity
// import androidx.room.PrimaryKey

// @Entity(tableName = "quote_cache")
data class QuoteCacheEntity(
    // @PrimaryKey val id: Int = 0,
    val id: Int = 0,
    val content: String,
    val author: String?,
    val updateTime: Long = System.currentTimeMillis()
)