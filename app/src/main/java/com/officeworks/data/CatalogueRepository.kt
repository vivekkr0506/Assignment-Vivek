package com.officeworks.data

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query
import javax.inject.Inject

interface CatalogueApi {
    @GET("api/products")
    suspend fun products(): List<Product>

    @GET("api/products/featured")
    suspend fun featured(): List<Product>

    @GET("api/categories/{category}/products")
    suspend fun category(@Path("category") name: String): CategoryProducts

    @GET("api/products/search")
    suspend fun search(@Query("q") query: String): List<Product>

    @GET("api/products/{id}")
    suspend fun product(@Path("id") id: Int): Product

    @POST("api/enquiries")
    suspend fun submitEnquiry(@Body enquiry: EnquiryRequest): EnquiryResponse
}

interface CatalogueRepository {
    suspend fun products(): List<Product>
    suspend fun featured(): List<Product>
    suspend fun category(name: String): CategoryProducts
    suspend fun search(query: String): List<Product>
    suspend fun product(id: Int): Product
    suspend fun submitEnquiry(enquiry: EnquiryRequest): EnquiryResponse
}

class CatalogueRepositoryImpl @Inject constructor(private val api: CatalogueApi) : CatalogueRepository {
    override suspend fun products() = api.products()
    override suspend fun featured() = api.featured()
    override suspend fun category(name: String) = api.category(name)
    override suspend fun search(query: String) = api.search(query)
    override suspend fun product(id: Int) = api.product(id)
    override suspend fun submitEnquiry(enquiry: EnquiryRequest) = api.submitEnquiry(enquiry)
}
