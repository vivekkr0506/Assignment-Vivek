package com.officeworks.data

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: ProductRating
) {
    val ratingScore: Double get() = rating.rate
    val ratingCount: Int get() = rating.count
}

data class ProductRating(val rate: Double, val count: Int)
data class CategoryProducts(val featured: List<Product>, val products: List<Product>)
data class EnquiryRequest(val productId: Int, val name: String, val email: String, val phone: String, val message: String)
data class EnquiryResponse(val status: String, val message: String)
