package com.toast.storefront.di

import com.google.inject.AbstractModule
import com.google.inject.Provides
import com.google.inject.Singleton
import com.toast.storefront.db.dao.CartDao
import com.toast.storefront.db.dao.MenuItemDao
import com.toast.storefront.db.dao.OrderDao
import com.toast.storefront.service.CartService
import com.toast.storefront.service.MenuService
import com.toast.storefront.service.OrderService
import org.jdbi.v3.core.Jdbi

class StorefrontModule(private val jdbi: Jdbi) : AbstractModule() {

    @Provides @Singleton
    fun menuItemDao(): MenuItemDao = jdbi.onDemand(MenuItemDao::class.java)

    @Provides @Singleton
    fun cartDao(): CartDao = jdbi.onDemand(CartDao::class.java)

    @Provides @Singleton
    fun orderDao(): OrderDao = jdbi.onDemand(OrderDao::class.java)

    @Provides @Singleton
    fun menuService(dao: MenuItemDao) = MenuService(dao)

    @Provides @Singleton
    fun cartService(cartDao: CartDao, menuItemDao: MenuItemDao) = CartService(cartDao, menuItemDao)

    @Provides @Singleton
    fun orderService(orderDao: OrderDao, cartDao: CartDao) = OrderService(orderDao, cartDao)
}
