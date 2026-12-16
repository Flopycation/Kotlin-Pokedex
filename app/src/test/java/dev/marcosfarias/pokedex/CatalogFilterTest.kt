package dev.marcosfarias.pokedex

import dev.marcosfarias.pokedex.ui.pokedex.CatalogFilter
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogFilterTest {
    @Test
    fun searchMatchesNameAndDexNumber() {
        assertTrue(CatalogFilter.matches("#025", "Pikachu", "  PIKA ", 1))
        assertTrue(CatalogFilter.matches("#025", "Pikachu", "25", 1))
        assertTrue(CatalogFilter.matches("#025", "Pikachu", "#0025", 0))
        assertFalse(CatalogFilter.matches("#025", "Pikachu", "25", 2))
        assertFalse(CatalogFilter.matches("#025", "Pikachu", "Raichu", 0))
    }

    @Test
    fun generationBoundariesAndMissingIds() {
        assertTrue(CatalogFilter.matches("151", null, "", 1))
        assertFalse(CatalogFilter.matches("151", null, "", 2))
        assertTrue(CatalogFilter.matches("152", null, "", 2))
        assertTrue(CatalogFilter.matches("905", null, "", 8))
        assertFalse(CatalogFilter.matches("906", null, "", 8))
        assertTrue(CatalogFilter.matches("invalid", null, "", 0))
        assertFalse(CatalogFilter.matches("invalid", null, "", 1))
        assertFalse(CatalogFilter.matches("25", "Pikachu", "", -1))
        assertFalse(CatalogFilter.matches("25", "Pikachu", "", 9))
        assertTrue(CatalogFilter.matches("906", "Sprigatito", "", 0))
        assertFalse(CatalogFilter.matches("0", null, "0", 0))
    }
}
