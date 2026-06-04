package com.toast.storefront.db.entity

data class MenuItemRow(
    val id: String,
    val name: String,
    val description: String?,
    val priceCents: Long,
    val category: String,
    val available: Boolean
)
