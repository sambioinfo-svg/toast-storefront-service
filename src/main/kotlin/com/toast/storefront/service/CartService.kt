package com.toast.storefront.service

import com.google.inject.Inject
import com.toast.storefront.api.model.AddCartItemRequest
import com.toast.storefront.core.entity.Cart
import com.toast.storefront.db.dao.CartDao
import com.toast.storefront.db.dao.MenuItemDao
import com.toast.storefront.db.entity.CartItemRow
import com.toast.storefront.db.entity.CartRow
import com.toast.storefront.mapper.CartMapper
import com.toast.storefront.mapper.MenuMapper
import java.util.UUID
import javax.ws.rs.BadRequestException
import javax.ws.rs.NotFoundException

class CartService @Inject constructor(
    private val cartDao: CartDao,
    private val menuItemDao: MenuItemDao
) {

    fun getOrCreateCart(guestId: String): Cart {
        val existing = cartDao.findByGuestId(guestId)
        return if (existing != null) {
            val items = cartDao.findItemsByCartId(existing.id)
            CartMapper.toDomain(existing, items)
        } else {
            val row = CartRow(id = UUID.randomUUID().toString(), guestId = guestId)
            cartDao.insert(row)
            Cart(id = row.id, guestId = guestId, items = emptyList())
        }
    }

    fun getCart(cartId: String): Cart {
        val row = cartDao.findById(cartId) ?: throw NotFoundException("Cart $cartId not found")
        val items = cartDao.findItemsByCartId(cartId)
        return CartMapper.toDomain(row, items)
    }

    fun addItem(cartId: String, request: AddCartItemRequest): Cart {
        cartDao.findById(cartId) ?: throw NotFoundException("Cart $cartId not found")
        if (request.quantity <= 0) throw BadRequestException("Quantity must be positive")

        val menuItem = menuItemDao.findById(request.menuItemId)?.let { MenuMapper.toDomain(it) }
            ?: throw NotFoundException("Menu item ${request.menuItemId} not found")

        if (!menuItem.available) throw BadRequestException("Menu item ${menuItem.name} is not available")

        val itemRow = CartItemRow(
            id = UUID.randomUUID().toString(),
            cartId = cartId,
            menuItemId = menuItem.id,
            menuItemName = menuItem.name,
            quantity = request.quantity,
            priceCents = menuItem.priceCents
        )
        cartDao.upsertItem(itemRow)
        return getCart(cartId)
    }

    fun removeItem(cartId: String, menuItemId: String): Cart {
        cartDao.findById(cartId) ?: throw NotFoundException("Cart $cartId not found")
        cartDao.deleteItem(cartId, menuItemId)
        return getCart(cartId)
    }

    fun clearCart(cartId: String) {
        cartDao.findById(cartId) ?: throw NotFoundException("Cart $cartId not found")
        cartDao.deleteAllItems(cartId)
    }
}
