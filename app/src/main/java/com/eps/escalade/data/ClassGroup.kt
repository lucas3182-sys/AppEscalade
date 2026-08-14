package com.eps.escalade.data

/**
 * Liste fixe des classes / groupes. "Autres élèves à l'AS" regroupe les élèves
 * hors classes habituelles (association sportive, etc).
 */
object ClassGroup {
    val ALL = listOf(
        "6A", "6B", "6C", "6D", "6E", "6F",
        "5A", "5B", "5C", "5D", "5E", "5F",
        "Autres élèves à l'AS"
    )

    fun displayName(className: String): String =
        if (className.startsWith("Autres")) "AS" else className
}
