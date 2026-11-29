package com.officeworks.ui.screens

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.officeworks.R
import com.officeworks.data.model.CategoryProducts
import com.officeworks.data.model.Product
import com.officeworks.data.model.ProductRating
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CategoryProductContentTest {
    @get:Rule
    val composeRule = createComposeRule()

    private val moreSectionTitle: String
        get() = InstrumentationRegistry.getInstrumentation()
            .targetContext
            .getString(R.string.category_more_title)

    @Test
    fun hidesMoreSectionWhenThereAreNoAdditionalProducts() {
        val featuredProduct = product(id = 1, title = "Featured item")
        val category = CategoryProducts(
            featured = listOf(featuredProduct),
            products = listOf(featuredProduct)
        )

        composeRule.setContent {
            MaterialTheme {
                CategoryProductContent(category = category, onOpenProduct = {})
            }
        }

        composeRule.onNodeWithText(moreSectionTitle).assertDoesNotExist()
    }

    @Test
    fun showsMoreSectionWhenAdditionalProductsExist() {
        val featuredProduct = product(id = 1, title = "Featured item")
        val additionalProduct = product(id = 2, title = "Additional item")
        val category = CategoryProducts(
            featured = listOf(featuredProduct),
            products = listOf(featuredProduct, additionalProduct)
        )

        composeRule.setContent {
            MaterialTheme {
                CategoryProductContent(category = category, onOpenProduct = {})
            }
        }

        composeRule.onNodeWithText(moreSectionTitle).assertExists()
    }

    private fun product(id: Int, title: String) = Product(
        id = id,
        title = title,
        price = 10.0,
        description = "Product description",
        category = "home",
        image = "",
        rating = ProductRating(rate = 4.5, count = 12)
    )
}
