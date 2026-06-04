package com.toast.storefront.db.entity

data class CartRow(
    val id: String,
    val guestId: String
)

data class CartItemRow(
    val id: String,
    val cartId: String,
    val menuItemId: String,
    val menuItemName: String,
    val quantity: Int,
    val priceCents: Long
)
