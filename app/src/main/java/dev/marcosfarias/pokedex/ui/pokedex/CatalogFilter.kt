package dev.marcosfarias.pokedex.ui.pokedex

internal object CatalogFilter {
    private val generations = listOf(
        1..151, 152..251, 252..386, 387..493,
        494..649, 650..721, 722..809, 810..905
    )

    fun number(id: String): Int? = id.trim().removePrefix("#").trim().toIntOrNull()
        ?.takeIf { it > 0 }

    fun matches(id: String, name: String?, query: String, generation: Int): Boolean {
        val number = number(id)
        if (generation != 0 && (number == null || number !in (generations.getOrNull(generation - 1) ?: return false))) {
            return false
        }
        val text = query.trim()
        if (text.isEmpty()) return true
        val queryNumber = number(text)
        return if (queryNumber != null) {
            number == queryNumber
        } else {
            name?.contains(text, ignoreCase = true) == true
        }
    }
}
