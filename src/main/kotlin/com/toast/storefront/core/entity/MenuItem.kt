package com.toast.storefront.core.entity

data class MenuItem(
    val id: String,
    val name: String,
    val description: String?,
    val priceCents: Long,
    val category: String,
    val available: Boolean
)
