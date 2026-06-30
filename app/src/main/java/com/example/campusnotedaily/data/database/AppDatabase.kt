package com.example.campusnotedaily.data.database

// import androidx.room.Database
// import androidx.room.RoomDatabase
import com.example.campusnotedaily.data.dao.NoteDao
import com.example.campusnotedaily.data.dao.QuoteCacheDao
import com.example.campusnotedaily.data.entity.NoteEntity
import com.example.campusnotedaily.data.entity.QuoteCacheEntity

// @Database(entities = [NoteEntity::class, QuoteCacheEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase /* : RoomDatabase */ {
    abstract fun noteDao(): NoteDao
    abstract fun quoteCacheDao(): QuoteCacheDao

    companion object {
        @Volatile
        var INSTANCE: AppDatabase? = null
    }
}