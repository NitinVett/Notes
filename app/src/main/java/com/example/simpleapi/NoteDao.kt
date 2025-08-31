package com.example.simpleapi

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface NoteDao {
    @Query("SELECT title FROM note")
    fun getAll(): List<String>

    @Query("SELECT * FROM note WHERE title LIKE :noteId")
    fun findByID(noteId: Int): Note

    @Query("SELECT * FROM note WHERE title LIKE :noteTitle")
    fun findByName(noteTitle: String): Note

    @Upsert
    fun upsert(note: Note)

    @Delete
    fun delete(user: Note)
}