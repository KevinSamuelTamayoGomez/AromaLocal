package com.example.aromalocal

import java.util.Locale

data class CartItem(
    val imageRes: Int,
    val name: String,
    val unitPrice: Double,
    var quantity: Int
)

object CartManager {

    private const val SHIPPING_COST = 99.0

    private val _items = mutableListOf<CartItem>()
    val items: List<CartItem> get() = _items

    fun isEmpty(): Boolean = _items.isEmpty()

    fun addItem(imageRes: Int, name: String, priceString: String, quantity: Int) {
        val unitPrice = parsePrice(priceString)

        // Si ya existe el mismo producto, solo sumamos cantidad
        val existing = _items.find { it.imageRes == imageRes && it.name == name && it.unitPrice == unitPrice }
        if (existing != null) {
            existing.quantity += quantity
        } else {
            _items.add(CartItem(imageRes, name, unitPrice, quantity))
        }
    }

    fun removeItem(item: CartItem) {
        _items.remove(item)
    }

    fun clear() {
        _items.clear()
    }

    fun subtotal(): Double =
        _items.sumOf { it.unitPrice * it.quantity }

    fun total(): Double =
        subtotal() + SHIPPING_COST

    fun shippingCost(): Double = SHIPPING_COST

    fun formatPrice(value: Double): String =
        String.format(Locale.getDefault(), "$%.2f MXN", value)

    private fun parsePrice(price: String): Double {
        val cleaned = price
            .replace("$", "")
            .replace("MXN", "")
            .replace(",", "")
            .trim()
        return cleaned.toDoubleOrNull() ?: 0.0
    }
}
