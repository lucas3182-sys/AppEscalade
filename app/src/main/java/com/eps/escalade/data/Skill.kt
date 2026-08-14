package com.eps.escalade.data

/**
 * Les 5 compétences évaluées lors d'une validation sécuritaire.
 * L'id est stocké en base ; le label est affiché à l'écran.
 */
enum class Skill(val id: String, val label: String, val shortLabel: String) {
    NOEUDS("noeuds", "Nœuds", "Nœuds"),
    INSTALLATION("installation", "Installation du système", "Installation"),
    CINQ_TEMPS("cinqtemps", "Assurage en 5 temps", "5 temps"),
    CONTRE_ASSURAGE("contreassurage", "Contre-assurage", "Contre-ass."),
    DESCENTE("descente", "Descendre et faire descendre", "Descente");

    companion object {
        val ALL = entries.toList()
        fun fromId(id: String): Skill = entries.first { it.id == id }
    }
}
