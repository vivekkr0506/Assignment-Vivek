package com.officeworks.data.repository

import com.officeworks.data.model.CategoryProducts
import com.officeworks.data.model.EnquiryRequest
import com.officeworks.data.model.EnquiryResponse
import com.officeworks.data.model.Product
import com.officeworks.data.remote.CatalogueApi
import javax.inject.Inject

class CatalogueRepositoryImpl @Inject constructor(
    private val api: CatalogueApi
) : CatalogueRepository {
    override suspend fun products(): List<Product> = api.products()
    override suspend fun featured(): List<Product> = api.featured()
    override suspend fun category(name: String): CategoryProducts = api.category(name)
    override suspend fun search(query: String): List<Product> = api.search(query)
    override suspend fun product(id: Int): Product = api.product(id)
    override suspend fun submitEnquiry(enquiry: EnquiryRequest): EnquiryResponse =
        api.submitEnquiry(enquiry)
}
