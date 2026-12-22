package com.gmailorg.hub

internal object ShoppingListShareFormatter {
    fun format(items: List<ShoppingItem>): String? {
        val pending = items.filterNot { it.done }
        if (pending.isEmpty()) return null
        return pending.joinToString(separator = "\n", prefix = "Boodschappenlijst:\n") { "• ${it.text}" }
    }
}
