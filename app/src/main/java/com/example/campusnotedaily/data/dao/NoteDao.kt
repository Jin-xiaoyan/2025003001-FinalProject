package com.example.campusnotedaily.data.dao

// import androidx.room.Dao
// import androidx.room.Delete
// import androidx.room.Insert
// import androidx.room.Query
// import androidx.room.Update
import com.example.campusnotedaily.data.entity.NoteEntity
import kotlinx.coroutines.flow.Flow

// @Dao
interface NoteDao {
    // @Query("SELECT * FROM notes ORDER BY update_time DESC")
    fun getAllNotes(): Flow<List<NoteEntity>>

    // @Query("SELECT * FROM notes WHERE title LIKE '%' || :keyword || '%' OR content LIKE '%' || :keyword || '%'")
    fun searchNotes(keyword: String): Flow<List<NoteEntity>>

    // @Insert
    suspend fun insert(note: NoteEntity)

    // @Update
    suspend fun update(note: NoteEntity)

    // @Delete
    suspend fun delete(note: NoteEntity)

    // @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getNoteById(id: Int): NoteEntity?
}