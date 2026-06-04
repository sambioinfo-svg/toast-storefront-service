package com.toast.storefront.mapper

import com.toast.storefront.api.model.MenuItemResponse
import com.toast.storefront.core.entity.MenuItem
import com.toast.storefront.db.entity.MenuItemRow

object MenuMapper {

    fun toDomain(row: MenuItemRow) = MenuItem(
        id = row.id,
        name = row.name,
        description = row.description,
        priceCents = row.priceCents,
        category = row.category,
        available = row.available
    )

    fun toRow(domain: MenuItem) = MenuItemRow(
        id = domain.id,
        name = domain.name,
        description = domain.description,
        priceCents = domain.priceCents,
        category = domain.category,
        available = domain.available
    )

    fun toResponse(domain: MenuItem) = MenuItemResponse(
        id = domain.id,
        name = domain.name,
        description = domain.description,
        priceCents = domain.priceCents,
        category = domain.category,
        available = domain.available
    )
}
