package com.toast.storefront.db.entity

import java.time.Instant

data class OrderRow(
    val id: String,
    val guestId: String,
    val status: String,
    val createdAt: Instant
)

data class OrderItemRow(
    val id: String,
    val orderId: String,
    val menuItemId: String,
    val menuItemName: String,
    val quantity: Int,
    val priceCents: Long
)
