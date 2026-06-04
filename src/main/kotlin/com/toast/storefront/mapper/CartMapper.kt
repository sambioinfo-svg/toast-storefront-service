package com.toast.storefront.mapper

import com.toast.storefront.api.model.CartItemResponse
import com.toast.storefront.api.model.CartResponse
import com.toast.storefront.core.entity.Cart
import com.toast.storefront.core.entity.CartItem
import com.toast.storefront.db.entity.CartItemRow
import com.toast.storefront.db.entity.CartRow

object CartMapper {

    fun toDomain(row: CartRow, itemRows: List<CartItemRow>) = Cart(
        id = row.id,
        guestId = row.guestId,
        items = itemRows.map { toDomainItem(it) }
    )

    fun toDomainItem(row: CartItemRow) = CartItem(
        menuItemId = row.menuItemId,
        name = row.menuItemName,
        quantity = row.quantity,
        priceCents = row.priceCents
    )

    fun toResponse(domain: Cart) = CartResponse(
        cartId = domain.id,
        guestId = domain.guestId,
        items = domain.items.map { toItemResponse(it) },
        totalCents = domain.totalCents
    )

    fun toItemResponse(domain: CartItem) = CartItemResponse(
        menuItemId = domain.menuItemId,
        name = domain.name,
        quantity = domain.quantity,
        priceCents = domain.priceCents,
        subtotalCents = domain.subtotalCents
    )
}
