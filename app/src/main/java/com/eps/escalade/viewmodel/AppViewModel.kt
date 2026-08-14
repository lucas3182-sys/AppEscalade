package com.eps.escalade.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.eps.escalade.data.EscaladeRepository
import com.eps.escalade.data.EvalColor
import com.eps.escalade.data.EvaluationEntity
import com.eps.escalade.data.Skill
import com.eps.escalade.data.StudentEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

data class UiState(
    val students: List<StudentEntity> = emptyList(),
    val evaluations: List<EvaluationEntity> = emptyList(),
    val loading: Boolean = true
) {
    fun studentsFor(className: String) = students.filter { it.className == className }

    fun colorFor(studentId: Long, skill: Skill): EvalColor {
        val entry = evaluations.firstOrNull { it.studentId == studentId && it.skillId == skill.id }
        return EvalColor.fromNameOrDefault(entry?.color)
    }
}

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = EscaladeRepository(application)

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState

    init {
        viewModelScope.launch {
            combine(
                repository.observeStudents(),
                repository.observeEvaluations()
            ) { students, evaluations ->
                UiState(students = students, evaluations = evaluations, loading = false)
            }.collect { _uiState.value = it }
        }
    }

    fun addStudent(className: String, name: String) {
        if (name.isBlank()) return
        viewModelScope.launch { repository.addStudent(className, name.trim()) }
    }

    fun renameStudent(student: StudentEntity, newName: String) {
        if (newName.isBlank()) return
        viewModelScope.launch { repository.renameStudent(student, newName.trim()) }
    }

    fun deleteStudent(studentId: Long) {
        viewModelScope.launch { repository.deleteStudent(studentId) }
    }

    fun setEvaluation(studentId: Long, skill: Skill, color: EvalColor) {
        viewModelScope.launch { repository.setEvaluation(studentId, skill, color) }
    }
}
