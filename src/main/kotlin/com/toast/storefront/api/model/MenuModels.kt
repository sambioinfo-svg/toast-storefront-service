package com.toast.storefront.api.model

import java.math.BigDecimal

data class MenuItemResponse(
    val id: String,
    val name: String,
    val description: String?,
    val priceCents: Long,
    val category: String,
    val available: Boolean
)

data class MenuCategoryResponse(
    val name: String,
    val items: List<MenuItemResponse>
)

data class CreateMenuItemRequest(
    val name: String,
    val description: String?,
    val priceCents: Long,
    val category: String
)
