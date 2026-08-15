package com.eps.escalade.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {

    // Ordre d'ajout (id croissant = ordre chronologique), pas alphabétique :
    // le professeur retrouve les élèves dans l'ordre où il les a saisis.
    @Query("SELECT * FROM students ORDER BY id ASC")
    fun observeAll(): Flow<List<StudentEntity>>

    @Query("SELECT * FROM students WHERE className = :className ORDER BY id ASC")
    fun observeByClass(className: String): Flow<List<StudentEntity>>

    @Insert
    suspend fun insert(student: StudentEntity): Long

    @Update
    suspend fun update(student: StudentEntity)

    @Query("DELETE FROM students WHERE id = :studentId")
    suspend fun delete(studentId: Long)
}
