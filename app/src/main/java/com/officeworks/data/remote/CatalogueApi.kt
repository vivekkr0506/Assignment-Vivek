package com.officeworks.data.remote

import com.officeworks.core.constants.ApiRoutes
import com.officeworks.data.model.CategoryProducts
import com.officeworks.data.model.EnquiryRequest
import com.officeworks.data.model.EnquiryResponse
import com.officeworks.data.model.Product
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface CatalogueApi {
    @GET(ApiRoutes.PRODUCTS)
    suspend fun products(): List<Product>

    @GET(ApiRoutes.FEATURED_PRODUCTS)
    suspend fun featured(): List<Product>

    @GET(ApiRoutes.CATEGORY_PRODUCTS)
    suspend fun category(@Path("category") name: String): CategoryProducts

    @GET(ApiRoutes.PRODUCT_SEARCH)
    suspend fun search(@Query("q") query: String): List<Product>

    @GET(ApiRoutes.PRODUCT_DETAILS)
    suspend fun product(@Path("id") id: Int): Product

    @POST(ApiRoutes.ENQUIRIES)
    suspend fun submitEnquiry(@Body enquiry: EnquiryRequest): EnquiryResponse
}
