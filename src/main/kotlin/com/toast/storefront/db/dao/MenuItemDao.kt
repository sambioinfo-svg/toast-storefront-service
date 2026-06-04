package com.toast.storefront.db.dao

import com.toast.storefront.db.entity.MenuItemRow
import org.jdbi.v3.sqlobject.customizer.Bind
import org.jdbi.v3.sqlobject.customizer.BindBean
import org.jdbi.v3.sqlobject.kotlin.RegisterKotlinMapper
import org.jdbi.v3.sqlobject.statement.SqlQuery
import org.jdbi.v3.sqlobject.statement.SqlUpdate

@RegisterKotlinMapper(MenuItemRow::class)
interface MenuItemDao {

    @SqlQuery("SELECT * FROM menu_items WHERE id = :id")
    fun findById(@Bind("id") id: String): MenuItemRow?

    @SqlQuery("SELECT * FROM menu_items WHERE available = true ORDER BY category, name")
    fun findAllAvailable(): List<MenuItemRow>

    @SqlQuery("SELECT * FROM menu_items WHERE category = :category AND available = true ORDER BY name")
    fun findByCategory(@Bind("category") category: String): List<MenuItemRow>

    @SqlUpdate("""
        INSERT INTO menu_items (id, name, description, price_cents, category, available)
        VALUES (:id, :name, :description, :priceCents, :category, :available)
    """)
    fun insert(@BindBean item: MenuItemRow)

    @SqlUpdate("UPDATE menu_items SET available = :available WHERE id = :id")
    fun updateAvailability(@Bind("id") id: String, @Bind("available") available: Boolean)
}
