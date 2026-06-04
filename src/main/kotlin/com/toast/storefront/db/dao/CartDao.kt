package com.toast.storefront.db.dao

import com.toast.storefront.db.entity.CartItemRow
import com.toast.storefront.db.entity.CartRow
import org.jdbi.v3.sqlobject.customizer.Bind
import org.jdbi.v3.sqlobject.customizer.BindBean
import org.jdbi.v3.sqlobject.kotlin.RegisterKotlinMapper
import org.jdbi.v3.sqlobject.statement.SqlQuery
import org.jdbi.v3.sqlobject.statement.SqlUpdate

@RegisterKotlinMapper(CartRow::class)
@RegisterKotlinMapper(CartItemRow::class)
interface CartDao {

    @SqlQuery("SELECT * FROM carts WHERE id = :id")
    fun findById(@Bind("id") id: String): CartRow?

    @SqlQuery("SELECT * FROM carts WHERE guest_id = :guestId")
    fun findByGuestId(@Bind("guestId") guestId: String): CartRow?

    @SqlUpdate("INSERT INTO carts (id, guest_id) VALUES (:id, :guestId)")
    fun insert(@BindBean cart: CartRow)

    @SqlUpdate("DELETE FROM carts WHERE id = :id")
    fun delete(@Bind("id") id: String)

    @SqlQuery("SELECT * FROM cart_items WHERE cart_id = :cartId")
    fun findItemsByCartId(@Bind("cartId") cartId: String): List<CartItemRow>

    @SqlUpdate("""
        INSERT INTO cart_items (id, cart_id, menu_item_id, menu_item_name, quantity, price_cents)
        VALUES (:id, :cartId, :menuItemId, :menuItemName, :quantity, :priceCents)
        ON CONFLICT (cart_id, menu_item_id) DO UPDATE SET quantity = EXCLUDED.quantity
    """)
    fun upsertItem(@BindBean item: CartItemRow)

    @SqlUpdate("DELETE FROM cart_items WHERE cart_id = :cartId AND menu_item_id = :menuItemId")
    fun deleteItem(@Bind("cartId") cartId: String, @Bind("menuItemId") menuItemId: String)

    @SqlUpdate("DELETE FROM cart_items WHERE cart_id = :cartId")
    fun deleteAllItems(@Bind("cartId") cartId: String)
}
