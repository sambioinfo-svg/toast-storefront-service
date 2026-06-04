package com.toast.storefront.service

import com.google.inject.Inject
import com.toast.storefront.core.entity.Order
import com.toast.storefront.core.entity.OrderStatus
import com.toast.storefront.db.dao.CartDao
import com.toast.storefront.db.dao.OrderDao
import com.toast.storefront.db.entity.OrderItemRow
import com.toast.storefront.db.entity.OrderRow
import com.toast.storefront.mapper.OrderMapper
import java.time.Instant
import java.util.UUID
import javax.ws.rs.BadRequestException
import javax.ws.rs.NotFoundException

class OrderService @Inject constructor(
    private val orderDao: OrderDao,
    private val cartDao: CartDao
) {

    fun placeOrder(cartId: String, guestId: String): Order {
        val cart = cartDao.findById(cartId) ?: throw NotFoundException("Cart $cartId not found")
        if (cart.guestId != guestId) throw BadRequestException("Cart does not belong to guest")

        val cartItems = cartDao.findItemsByCartId(cartId)
        if (cartItems.isEmpty()) throw BadRequestException("Cannot place order with empty cart")

        val orderId = UUID.randomUUID().toString()
        val orderRow = OrderRow(
            id = orderId,
            guestId = guestId,
            status = OrderStatus.PENDING.name,
            createdAt = Instant.now()
        )
        orderDao.insert(orderRow)

        cartItems.forEach { item ->
            orderDao.insertItem(OrderItemRow(
                id = UUID.randomUUID().toString(),
                orderId = orderId,
                menuItemId = item.menuItemId,
                menuItemName = item.menuItemName,
                quantity = item.quantity,
                priceCents = item.priceCents
            ))
        }

        cartDao.deleteAllItems(cartId)

        return getOrder(orderId)
    }

    fun getOrder(orderId: String): Order {
        val row = orderDao.findById(orderId) ?: throw NotFoundException("Order $orderId not found")
        val items = orderDao.findItemsByOrderId(orderId)
        return OrderMapper.toDomain(row, items)
    }

    fun getOrdersForGuest(guestId: String): List<Order> =
        orderDao.findByGuestId(guestId).map { row ->
            val items = orderDao.findItemsByOrderId(row.id)
            OrderMapper.toDomain(row, items)
        }

    fun updateStatus(orderId: String, status: OrderStatus): Order {
        orderDao.findById(orderId) ?: throw NotFoundException("Order $orderId not found")
        orderDao.updateStatus(orderId, status.name)
        return getOrder(orderId)
    }
}
