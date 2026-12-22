package com.gmailorg.hub

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ShoppingListShareFormatterTest {
    @Test
    fun formatsPendingItemsInListOrder() {
        val items = listOf(
            ShoppingItem("1", "Brood"),
            ShoppingItem("2", "Melk", done = true),
            ShoppingItem("3", "2 appels")
        )
        assertEquals("Boodschappenlijst:\n• Brood\n• 2 appels", ShoppingListShareFormatter.format(items))
    }

    @Test
    fun returnsNullForEmptyOrCompletedList() {
        assertNull(ShoppingListShareFormatter.format(emptyList()))
        assertNull(ShoppingListShareFormatter.format(listOf(ShoppingItem("1", "Brood", done = true))))
    }
}
