package com.officeworks.ui.navigation

import android.net.Uri

object CatalogueDestinations {
    const val HOME = "home"
    const val CATEGORIES = "categories"
    const val SEARCH = "search"
    const val ALL_PRODUCTS = "products"
    const val CATEGORY = "category/{categoryName}"
    const val PRODUCT = "product/{productId}"
    const val ENQUIRY = "enquiry"
    const val THANKS = "thanks"

    fun category(name: String) = "category/${Uri.encode(name)}"
    fun product(id: Int) = "product/$id"
}
