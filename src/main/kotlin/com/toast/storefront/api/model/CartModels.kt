package com.toast.storefront.api.model

data class CartResponse(
    val cartId: String,
    val guestId: String,
    val items: List<CartItemResponse>,
    val totalCents: Long
)

data class CartItemResponse(
    val menuItemId: String,
    val name: String,
    val quantity: Int,
    val priceCents: Long,
    val subtotalCents: Long
)

data class AddCartItemRequest(
    val menuItemId: String,
    val quantity: Int
)

data class UpdateCartItemRequest(
    val quantity: Int
)
