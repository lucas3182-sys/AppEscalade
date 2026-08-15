package com.eps.escalade.data

import androidx.compose.ui.graphics.Color

/**
 * Les 4 niveaux d'évaluation. BLANC est la valeur par défaut (non évalué).
 */
enum class EvalColor(val label: String, val background: Color, val ring: Color) {
    // Blanc pur + bordure noire marquée : le fond de l'appli étant lui-même
    // clair, un blanc cassé avec bordure discrète s'y fondait et devenait
    // invisible. Contraste fort ici pour que "non évalué" reste repérable.
    BLANC("Non évalué", Color(0xFFFFFFFF), Color(0xFF000000)),
    ROUGE("Non acquis", Color(0xFFD64545), Color(0xFFA93333)),
    JAUNE("En cours d'acquisition", Color(0xFFE8B23D), Color(0xFFBD8B22)),
    VERT("Acquis", Color(0xFF4C9A5B), Color(0xFF357542));

    companion object {
        val ORDER = entries.toList()
        fun fromNameOrDefault(name: String?): EvalColor =
            entries.firstOrNull { it.name == name } ?: BLANC
    }
}
