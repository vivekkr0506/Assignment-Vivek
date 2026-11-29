package com.officeworks.core.constants

object ApiRoutes {
    const val PRODUCTS = "api/products"
    const val FEATURED_PRODUCTS = "$PRODUCTS/featured"
    const val PRODUCT_SEARCH = "$PRODUCTS/search"
    const val PRODUCT_DETAILS = "$PRODUCTS/{id}"
    const val PRODUCT_IMAGE = "$PRODUCTS/{id}/image"
    const val CATEGORY_PRODUCTS = "api/categories/{category}/products"
    const val ENQUIRIES = "api/enquiries"
}
