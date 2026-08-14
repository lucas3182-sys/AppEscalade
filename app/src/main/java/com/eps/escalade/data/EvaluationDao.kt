package com.eps.escalade.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface EvaluationDao {

    @Query("SELECT * FROM evaluations")
    fun observeAll(): Flow<List<EvaluationEntity>>

    @Query("DELETE FROM evaluations WHERE studentId = :studentId")
    suspend fun deleteForStudent(studentId: Long)

    // Écrase la valeur existante pour ce (studentId, skillId) : pas d'historique.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(evaluation: EvaluationEntity)
}
