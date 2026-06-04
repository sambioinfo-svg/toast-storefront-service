package com.toast.storefront.resources

import com.google.inject.Inject
import com.toast.storefront.api.model.AddCartItemRequest
import com.toast.storefront.api.model.CartResponse
import com.toast.storefront.mapper.CartMapper
import com.toast.storefront.service.CartService
import javax.validation.Valid
import javax.ws.rs.*
import javax.ws.rs.core.MediaType
import javax.ws.rs.core.Response

@Path("/v1/carts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
class CartResource @Inject constructor(private val cartService: CartService) {

    @GET
    @Path("/guest/{guestId}")
    fun getOrCreateCart(@PathParam("guestId") guestId: String): CartResponse =
        CartMapper.toResponse(cartService.getOrCreateCart(guestId))

    @GET
    @Path("/{cartId}")
    fun getCart(@PathParam("cartId") cartId: String): CartResponse =
        CartMapper.toResponse(cartService.getCart(cartId))

    @POST
    @Path("/{cartId}/items")
    fun addItem(
        @PathParam("cartId") cartId: String,
        @Valid request: AddCartItemRequest
    ): CartResponse =
        CartMapper.toResponse(cartService.addItem(cartId, request))

    @DELETE
    @Path("/{cartId}/items/{menuItemId}")
    fun removeItem(
        @PathParam("cartId") cartId: String,
        @PathParam("menuItemId") menuItemId: String
    ): CartResponse =
        CartMapper.toResponse(cartService.removeItem(cartId, menuItemId))

    @DELETE
    @Path("/{cartId}/items")
    fun clearCart(@PathParam("cartId") cartId: String): Response {
        cartService.clearCart(cartId)
        return Response.noContent().build()
    }
}
