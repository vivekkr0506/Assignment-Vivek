package com.officeworks.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.officeworks.data.model.CategoryProducts
import com.officeworks.data.model.EnquiryRequest
import com.officeworks.data.model.Product
import com.officeworks.data.repository.CatalogueRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CatalogueViewModel @Inject constructor(private val repository: CatalogueRepository) : ViewModel() {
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
    var submissionComplete by mutableStateOf(false)
        private set

    fun loadHome() = request {
        products = repository.products()
        featured = repository.featured()
        categories = products.map(Product::category).distinct().sorted()
    }

    fun openCategory(name: String) {
        selectedCategory = name
        category = null
        request { category = repository.category(name) }
    }

    fun search(query: String) {
        searchResults = null
        request { searchResults = repository.search(query) }
    }

    fun openProduct(product: Product) {
        selected = product
        loadProduct(product.id)
    }

    fun loadProduct(id: Int) {
        selected = products.firstOrNull { it.id == id } ?: selected
        request { selected = repository.product(id) }
    }

    fun consumeSubmissionComplete() {
        submissionComplete = false
    }

    @Suppress("TooGenericExceptionCaught")
    fun submit(name: String, email: String, phone: String, message: String) {
        val item = selected ?: return
        sending = true
        submissionComplete = false
        error = null
        viewModelScope.launch {
            try {
                repository.submitEnquiry(EnquiryRequest(item.id, name, email, phone, message))
                submissionComplete = true
            } catch (exception: Exception) {
                error = exception.message ?: "We couldn't send your enquiry. Please try again."
            } finally {
                sending = false
            }
        }
    }

    @Suppress("TooGenericExceptionCaught")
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
