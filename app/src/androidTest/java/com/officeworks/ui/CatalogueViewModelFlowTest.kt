package com.officeworks.ui

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.officeworks.data.model.CategoryProducts
import com.officeworks.data.model.EnquiryRequest
import com.officeworks.data.model.EnquiryResponse
import com.officeworks.data.model.Product
import com.officeworks.data.model.ProductRating
import com.officeworks.data.repository.CatalogueRepository
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicReference
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CatalogueViewModelFlowTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val lamp = product(id = 1, title = "Table lamp", category = "home")
    private val vase = product(id = 2, title = "Stoneware vase", category = "decor")

    @Test
    fun homeLoadAndCategoryOpenPopulateCatalogueState() {
        val repository = FakeCatalogueRepository(listOf(lamp, vase), listOf(lamp))
        val viewModel = CatalogueViewModel(repository)

        composeRule.runOnIdle { viewModel.loadHome() }
        composeRule.waitUntil(timeoutMillis = TIMEOUT_MS) {
            !viewModel.loading && viewModel.products == listOf(lamp, vase)
        }

        composeRule.runOnIdle {
            assertEquals(listOf("decor", "home"), viewModel.categories)
            assertEquals(listOf(lamp), viewModel.featured)
            viewModel.openCategory("home")
        }
        composeRule.waitUntil(timeoutMillis = TIMEOUT_MS) {
            !viewModel.loading && viewModel.category != null
        }

        composeRule.runOnIdle {
            assertEquals("home", viewModel.selectedCategory)
            assertEquals(listOf(lamp), viewModel.category?.featured)
        }
    }

    @Test
    fun searchRejectsShortQueriesAndStoresNormalizedRecentQuery() {
        val repository = FakeCatalogueRepository(listOf(lamp, vase), listOf(lamp))
        val viewModel = CatalogueViewModel(repository)

        composeRule.runOnIdle { viewModel.search("a") }
        composeRule.runOnIdle {
            assertTrue(repository.searchQueries.isEmpty())
            viewModel.search("  lamp  ")
        }
        composeRule.waitUntil(timeoutMillis = TIMEOUT_MS) {
            !viewModel.loading && viewModel.searchResults != null
        }

        composeRule.runOnIdle {
            assertEquals(listOf("lamp"), repository.searchQueries)
            assertEquals(listOf("lamp"), viewModel.recentSearches)
            assertEquals(listOf(lamp), viewModel.searchResults)
        }
    }

    @Test
    fun enquirySubmitsSelectedProductAndReportsCompletion() {
        val repository = FakeCatalogueRepository(listOf(lamp), listOf(lamp))
        val viewModel = CatalogueViewModel(repository)

        composeRule.runOnIdle { viewModel.loadHome() }
        composeRule.waitUntil(timeoutMillis = TIMEOUT_MS) {
            !viewModel.loading && viewModel.products.isNotEmpty()
        }
        composeRule.runOnIdle { viewModel.openProduct(lamp) }
        composeRule.waitUntil(timeoutMillis = TIMEOUT_MS) {
            !viewModel.loading && repository.productCalls > 0
        }
        composeRule.runOnIdle {
            viewModel.submit(
                name = "Ava Customer",
                email = "ava@example.com",
                phone = "12345",
                message = "Please share availability"
            )
        }
        composeRule.waitUntil(timeoutMillis = TIMEOUT_MS) {
            !viewModel.sending && viewModel.submissionComplete
        }

        composeRule.runOnIdle {
            assertEquals(
                EnquiryRequest(
                    productId = lamp.id,
                    name = "Ava Customer",
                    email = "ava@example.com",
                    phone = "12345",
                    message = "Please share availability"
                ),
                repository.submittedEnquiry.get()
            )
            viewModel.consumeSubmissionComplete()
            assertFalse(viewModel.submissionComplete)
        }
    }

    @Test
    fun enquiryFailureLeavesSubmissionIncompleteAndShowsError() {
        val repository = FakeCatalogueRepository(listOf(lamp), listOf(lamp)).apply {
            submitFailure = IllegalStateException("Service unavailable")
        }
        val viewModel = CatalogueViewModel(repository)

        composeRule.runOnIdle { viewModel.openProduct(lamp) }
        composeRule.waitUntil(timeoutMillis = TIMEOUT_MS) {
            !viewModel.loading && repository.productCalls > 0
        }
        composeRule.runOnIdle {
            viewModel.submit("Ava Customer", "ava@example.com", "", "")
        }
        composeRule.waitUntil(timeoutMillis = TIMEOUT_MS) {
            !viewModel.sending && viewModel.error != null
        }

        composeRule.runOnIdle {
            assertEquals("Service unavailable", viewModel.error)
            assertFalse(viewModel.submissionComplete)
            assertNull(repository.submittedEnquiry.get())
        }
    }

    private fun product(id: Int, title: String, category: String) = Product(
        id = id,
        title = title,
        price = 18.0,
        description = "Description for $title",
        category = category,
        image = "",
        rating = ProductRating(rate = 4.5, count = 18)
    )

    private class FakeCatalogueRepository(
        private val catalogue: List<Product>,
        private val featuredProducts: List<Product>
    ) : CatalogueRepository {
        val searchQueries = CopyOnWriteArrayList<String>()
        val submittedEnquiry = AtomicReference<EnquiryRequest?>()
        var productCalls = 0
            private set
        var submitFailure: Exception? = null

        override suspend fun products() = catalogue
        override suspend fun featured() = featuredProducts
        override suspend fun category(name: String) = CategoryProducts(
            featured = catalogue.filter { it.category == name },
            products = catalogue.filter { it.category == name }
        )

        override suspend fun search(query: String): List<Product> {
            searchQueries += query
            return catalogue.filter { it.title.contains(query, ignoreCase = true) }
        }

        override suspend fun product(id: Int): Product {
            productCalls += 1
            return catalogue.first { it.id == id }
        }

        override suspend fun submitEnquiry(enquiry: EnquiryRequest): EnquiryResponse {
            submitFailure?.let { throw it }
            submittedEnquiry.set(enquiry)
            return EnquiryResponse(status = "ok", message = "Submitted")
        }
    }

    private companion object {
        const val TIMEOUT_MS = 5_000L
    }
}
