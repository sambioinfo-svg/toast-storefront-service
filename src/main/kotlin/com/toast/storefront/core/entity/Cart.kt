package com.toast.storefront.core.entity

data class Cart(
    val id: String,
    val guestId: String,
    val items: List<CartItem>
) {
    val totalCents: Long get() = items.sumOf { it.subtotalCents }
}

data class CartItem(
    val menuItemId: String,
    val name: String,
    val quantity: Int,
    val priceCents: Long
) {
    val subtotalCents: Long get() = priceCents * quantity
}
