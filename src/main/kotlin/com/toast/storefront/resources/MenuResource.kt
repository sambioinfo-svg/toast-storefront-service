package com.toast.storefront.resources

import com.google.inject.Inject
import com.toast.storefront.api.model.CreateMenuItemRequest
import com.toast.storefront.api.model.MenuItemResponse
import com.toast.storefront.mapper.MenuMapper
import com.toast.storefront.service.MenuService
import javax.validation.Valid
import javax.ws.rs.*
import javax.ws.rs.core.MediaType
import javax.ws.rs.core.Response

@Path("/v1/menu")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
class MenuResource @Inject constructor(private val menuService: MenuService) {

    @GET
    fun getMenu(@QueryParam("category") category: String?): List<MenuItemResponse> {
        val items = if (category != null) menuService.getByCategory(category)
                    else menuService.getAllAvailable()
        return items.map { MenuMapper.toResponse(it) }
    }

    @GET
    @Path("/{id}")
    fun getItem(@PathParam("id") id: String): MenuItemResponse =
        MenuMapper.toResponse(menuService.getItem(id))

    @POST
    fun createItem(@Valid request: CreateMenuItemRequest): Response {
        val item = menuService.createItem(request)
        return Response.status(Response.Status.CREATED)
            .entity(MenuMapper.toResponse(item))
            .build()
    }

    @PATCH
    @Path("/{id}/availability")
    fun updateAvailability(
        @PathParam("id") id: String,
        @QueryParam("available") available: Boolean
    ): Response {
        menuService.setAvailability(id, available)
        return Response.noContent().build()
    }
}
