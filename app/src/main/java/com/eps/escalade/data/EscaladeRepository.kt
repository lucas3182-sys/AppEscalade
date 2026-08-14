package com.eps.escalade.data

import android.content.Context
import kotlinx.coroutines.flow.Flow

class EscaladeRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val studentDao = db.studentDao()
    private val evaluationDao = db.evaluationDao()

    fun observeStudents(): Flow<List<StudentEntity>> = studentDao.observeAll()
    fun observeEvaluations(): Flow<List<EvaluationEntity>> = evaluationDao.observeAll()

    suspend fun addStudent(className: String, name: String) {
        studentDao.insert(StudentEntity(className = className, name = name))
    }

    suspend fun renameStudent(student: StudentEntity, newName: String) {
        studentDao.update(student.copy(name = newName))
    }

    suspend fun deleteStudent(studentId: Long) {
        studentDao.delete(studentId)
        evaluationDao.deleteForStudent(studentId)
    }

    suspend fun setEvaluation(studentId: Long, skill: Skill, color: EvalColor) {
        evaluationDao.upsert(EvaluationEntity(studentId, skill.id, color.name))
    }
}
