package com.example.campusnotedaily.data.entity

// import androidx.room.ColumnInfo
// import androidx.room.Entity
// import androidx.room.PrimaryKey

// @Entity(tableName = "notes")
data class NoteEntity(
    // @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val id: Int = 0,
    val title: String,
    val content: String,
    // @ColumnInfo(name = "create_time")
    val createTime: Long = System.currentTimeMillis(),
    // @ColumnInfo(name = "update_time")
    val updateTime: Long = System.currentTimeMillis()
)