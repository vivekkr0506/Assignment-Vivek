package com.officeworks.data.model

data class EnquiryRequest(
    val productId: Int,
    val name: String,
    val email: String,
    val phone: String,
    val message: String
)

data class EnquiryResponse(val status: String, val message: String)
