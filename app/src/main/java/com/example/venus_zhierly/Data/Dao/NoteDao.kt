package com.example.venus_zhierly.Data.Dao

import androidx.room.Dao
import androidx.room.Delete // BARU
import androidx.room.Insert
import androidx.room.Query
import com.example.venus_zhierly.Data.Entity.NoteEntity

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes")
    suspend fun getAll(): List<NoteEntity>

    @Insert
    suspend fun insert(note: NoteEntity)

    // BARU
    @Delete
    suspend fun delete(note: NoteEntity)
}