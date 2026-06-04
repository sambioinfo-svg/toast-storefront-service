package com.toast.storefront.resources

import com.google.inject.Inject
import com.toast.storefront.api.model.OrderResponse
import com.toast.storefront.api.model.PlaceOrderRequest
import com.toast.storefront.core.entity.OrderStatus
import com.toast.storefront.mapper.OrderMapper
import com.toast.storefront.service.OrderService
import javax.validation.Valid
import javax.ws.rs.*
import javax.ws.rs.core.MediaType
import javax.ws.rs.core.Response

@Path("/v1/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
class OrderResource @Inject constructor(private val orderService: OrderService) {

    @POST
    fun placeOrder(@Valid request: PlaceOrderRequest): Response {
        val order = orderService.placeOrder(request.cartId, request.guestId)
        return Response.status(Response.Status.CREATED)
            .entity(OrderMapper.toResponse(order))
            .build()
    }

    @GET
    @Path("/{orderId}")
    fun getOrder(@PathParam("orderId") orderId: String): OrderResponse =
        OrderMapper.toResponse(orderService.getOrder(orderId))

    @GET
    @Path("/guest/{guestId}")
    fun getOrdersForGuest(@PathParam("guestId") guestId: String): List<OrderResponse> =
        orderService.getOrdersForGuest(guestId).map { OrderMapper.toResponse(it) }

    @PATCH
    @Path("/{orderId}/status")
    fun updateStatus(
        @PathParam("orderId") orderId: String,
        @QueryParam("status") status: String
    ): OrderResponse {
        val orderStatus = try {
            OrderStatus.valueOf(status.uppercase())
        } catch (e: IllegalArgumentException) {
            throw BadRequestException("Invalid status: $status")
        }
        return OrderMapper.toResponse(orderService.updateStatus(orderId, orderStatus))
    }
}
