package com.officeworks.data.repository

import com.officeworks.data.model.CategoryProducts
import com.officeworks.data.model.EnquiryRequest
import com.officeworks.data.model.EnquiryResponse
import com.officeworks.data.model.Product

interface CatalogueRepository {
    suspend fun products(): List<Product>
    suspend fun featured(): List<Product>
    suspend fun category(name: String): CategoryProducts
    suspend fun search(query: String): List<Product>
    suspend fun product(id: Int): Product
    suspend fun submitEnquiry(enquiry: EnquiryRequest): EnquiryResponse
}
