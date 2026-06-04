package com.toast.storefront.core.entity

import java.time.Instant

enum class OrderStatus { PENDING, CONFIRMED, PREPARING, READY, COMPLETED, CANCELLED }

data class Order(
    val id: String,
    val guestId: String,
    val status: OrderStatus,
    val items: List<OrderItem>,
    val createdAt: Instant
) {
    val totalCents: Long get() = items.sumOf { it.subtotalCents }
}

data class OrderItem(
    val menuItemId: String,
    val name: String,
    val quantity: Int,
    val priceCents: Long
) {
    val subtotalCents: Long get() = priceCents * quantity
}
