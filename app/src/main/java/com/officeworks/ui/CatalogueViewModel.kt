package com.officeworks.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.officeworks.data.CatalogueRepository
import com.officeworks.data.CategoryProducts
import com.officeworks.data.EnquiryRequest
import com.officeworks.data.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class CataloguePage { HOME, CATEGORIES, SEARCH, CATEGORY, DETAIL, ENQUIRY, THANKS }

@HiltViewModel
class CatalogueViewModel @Inject constructor(private val repository: CatalogueRepository) : ViewModel() {
    var page by mutableStateOf(CataloguePage.HOME)
        private set
    var products by mutableStateOf<List<Product>>(emptyList())
        private set
    var featured by mutableStateOf<List<Product>>(emptyList())
        private set
    var categories by mutableStateOf<List<String>>(emptyList())
        private set
    var category by mutableStateOf<CategoryProducts?>(null)
        private set
    var selectedCategory by mutableStateOf("")
        private set
    var selected by mutableStateOf<Product?>(null)
        private set
    var searchResults by mutableStateOf<List<Product>?>(null)
        private set
    var loading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set
    var sending by mutableStateOf(false)
        private set

    fun loadHome() = request {
        products = repository.products()
        featured = repository.featured()
        categories = products.map(Product::category).distinct().sorted()
    }

    fun openCategory(name: String) {
        selectedCategory = name
        category = null
        page = CataloguePage.CATEGORY
        request { category = repository.category(name) }
    }

    fun search(query: String) {
        searchResults = null
        request { searchResults = repository.search(query) }
    }

    fun openProduct(product: Product) {
        selected = product
        page = CataloguePage.DETAIL
        request { selected = repository.product(product.id) }
    }

    fun showPage(destination: CataloguePage) {
        page = destination
        error = null
    }

    fun submit(name: String, email: String, phone: String, message: String) {
        val item = selected ?: return
        sending = true
        error = null
        viewModelScope.launch {
            try {
                repository.submitEnquiry(EnquiryRequest(item.id, name, email, phone, message))
                page = CataloguePage.THANKS
            } catch (exception: Exception) {
                error = exception.message ?: "We couldn't send your enquiry. Please try again."
            } finally {
                sending = false
            }
        }
    }

    private fun request(action: suspend () -> Unit) {
        viewModelScope.launch {
            loading = true
            error = null
            try {
                action()
            } catch (exception: Exception) {
                error = exception.message ?: "Something went wrong. Please try again."
            } finally {
                loading = false
            }
        }
    }
}
