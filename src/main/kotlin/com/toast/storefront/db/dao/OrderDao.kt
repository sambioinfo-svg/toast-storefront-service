package com.toast.storefront.db.dao

import com.toast.storefront.db.entity.OrderItemRow
import com.toast.storefront.db.entity.OrderRow
import org.jdbi.v3.sqlobject.customizer.Bind
import org.jdbi.v3.sqlobject.customizer.BindBean
import org.jdbi.v3.sqlobject.kotlin.RegisterKotlinMapper
import org.jdbi.v3.sqlobject.statement.SqlQuery
import org.jdbi.v3.sqlobject.statement.SqlUpdate

@RegisterKotlinMapper(OrderRow::class)
@RegisterKotlinMapper(OrderItemRow::class)
interface OrderDao {

    @SqlQuery("SELECT * FROM orders WHERE id = :id")
    fun findById(@Bind("id") id: String): OrderRow?

    @SqlQuery("SELECT * FROM orders WHERE guest_id = :guestId ORDER BY created_at DESC")
    fun findByGuestId(@Bind("guestId") guestId: String): List<OrderRow>

    @SqlUpdate("""
        INSERT INTO orders (id, guest_id, status, created_at)
        VALUES (:id, :guestId, :status, :createdAt)
    """)
    fun insert(@BindBean order: OrderRow)

    @SqlUpdate("UPDATE orders SET status = :status WHERE id = :id")
    fun updateStatus(@Bind("id") id: String, @Bind("status") status: String)

    @SqlQuery("SELECT * FROM order_items WHERE order_id = :orderId")
    fun findItemsByOrderId(@Bind("orderId") orderId: String): List<OrderItemRow>

    @SqlUpdate("""
        INSERT INTO order_items (id, order_id, menu_item_id, menu_item_name, quantity, price_cents)
        VALUES (:id, :orderId, :menuItemId, :menuItemName, :quantity, :priceCents)
    """)
    fun insertItem(@BindBean item: OrderItemRow)
}
