package com.toast.storefront.mapper

import com.toast.storefront.api.model.OrderItemResponse
import com.toast.storefront.api.model.OrderResponse
import com.toast.storefront.core.entity.Order
import com.toast.storefront.core.entity.OrderItem
import com.toast.storefront.core.entity.OrderStatus
import com.toast.storefront.db.entity.OrderItemRow
import com.toast.storefront.db.entity.OrderRow

object OrderMapper {

    fun toDomain(row: OrderRow, itemRows: List<OrderItemRow>) = Order(
        id = row.id,
        guestId = row.guestId,
        status = OrderStatus.valueOf(row.status),
        items = itemRows.map { toDomainItem(it) },
        createdAt = row.createdAt
    )

    fun toDomainItem(row: OrderItemRow) = OrderItem(
        menuItemId = row.menuItemId,
        name = row.menuItemName,
        quantity = row.quantity,
        priceCents = row.priceCents
    )

    fun toResponse(domain: Order) = OrderResponse(
        orderId = domain.id,
        guestId = domain.guestId,
        status = domain.status.name,
        items = domain.items.map { toItemResponse(it) },
        totalCents = domain.totalCents,
        createdAt = domain.createdAt
    )

    fun toItemResponse(domain: OrderItem) = OrderItemResponse(
        menuItemId = domain.menuItemId,
        name = domain.name,
        quantity = domain.quantity,
        priceCents = domain.priceCents,
        subtotalCents = domain.subtotalCents
    )
}
