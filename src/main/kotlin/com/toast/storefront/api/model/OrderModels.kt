package com.toast.storefront.api.model

import java.time.Instant

data class OrderResponse(
    val orderId: String,
    val guestId: String,
    val status: String,
    val items: List<OrderItemResponse>,
    val totalCents: Long,
    val createdAt: Instant
)

data class OrderItemResponse(
    val menuItemId: String,
    val name: String,
    val quantity: Int,
    val priceCents: Long,
    val subtotalCents: Long
)

data class PlaceOrderRequest(
    val cartId: String,
    val guestId: String
)
