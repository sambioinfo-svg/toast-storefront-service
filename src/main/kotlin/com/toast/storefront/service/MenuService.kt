package com.toast.storefront.service

import com.google.inject.Inject
import com.toast.storefront.api.model.CreateMenuItemRequest
import com.toast.storefront.core.entity.MenuItem
import com.toast.storefront.db.dao.MenuItemDao
import com.toast.storefront.db.entity.MenuItemRow
import com.toast.storefront.mapper.MenuMapper
import java.util.UUID
import javax.ws.rs.NotFoundException

class MenuService @Inject constructor(private val menuItemDao: MenuItemDao) {

    fun getItem(id: String): MenuItem =
        menuItemDao.findById(id)?.let { MenuMapper.toDomain(it) }
            ?: throw NotFoundException("Menu item $id not found")

    fun getAllAvailable(): List<MenuItem> =
        menuItemDao.findAllAvailable().map { MenuMapper.toDomain(it) }

    fun getByCategory(category: String): List<MenuItem> =
        menuItemDao.findByCategory(category).map { MenuMapper.toDomain(it) }

    fun createItem(request: CreateMenuItemRequest): MenuItem {
        val item = MenuItem(
            id = UUID.randomUUID().toString(),
            name = request.name,
            description = request.description,
            priceCents = request.priceCents,
            category = request.category,
            available = true
        )
        menuItemDao.insert(MenuMapper.toRow(item))
        return item
    }

    fun setAvailability(id: String, available: Boolean) {
        menuItemDao.findById(id) ?: throw NotFoundException("Menu item $id not found")
        menuItemDao.updateAvailability(id, available)
    }
}
