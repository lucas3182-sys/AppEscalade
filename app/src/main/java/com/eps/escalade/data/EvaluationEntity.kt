package com.eps.escalade.data

import androidx.room.Entity

/**
 * Une ligne par (élève, compétence). La couleur est écrasée à chaque nouvelle
 * évaluation : on ne conserve que l'état actuel, pas d'historique par date.
 */
@Entity(tableName = "evaluations", primaryKeys = ["studentId", "skillId"])
data class EvaluationEntity(
    val studentId: Long,
    val skillId: String,
    val color: String
)
