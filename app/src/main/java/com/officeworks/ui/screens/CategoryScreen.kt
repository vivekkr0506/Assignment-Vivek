package com.officeworks.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.remember
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.components.DetailTopBar
import com.officeworks.ui.components.ErrorPanel
import com.officeworks.ui.components.LoadingPanel
import com.officeworks.ui.components.ProductRow
import com.officeworks.ui.components.SectionTitle
import com.officeworks.ui.components.toCategoryTitle

@Composable
fun CategoryScreen(
    state: CatalogueViewModel,
    onBack: () -> Unit,
    onOpenProduct: (Int) -> Unit,
    onRetry: () -> Unit
) {
    val isLoading = state.loading
    val error = state.error
    val category = state.category
    val additionalProducts = remember(category) {
        category?.let { currentCategory ->
            val featuredIds = currentCategory.featured.mapTo(mutableSetOf()) { it.id }
            currentCategory.products.filterNot { it.id in featuredIds }
        }.orEmpty()
    }

    Column(Modifier.fillMaxSize()) {
        DetailTopBar(state.selectedCategory.toCategoryTitle(), onBack)
        when {
            isLoading -> LoadingPanel(Modifier.weight(1f))
            error != null -> ErrorPanel(error, onRetry, Modifier.padding(20.dp))
            category != null -> LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(10.dp)
            ) {
                item(key = "featured-title") { SectionTitle("Top rated", "The standouts in this collection") }
                items(category.featured, key = { "f-${it.id}" }) { product -> ProductRow(product) { onOpenProduct(product.id) } }
                item(key = "more-title") { SectionTitle("More to explore", "Every find in this category") }
                items(additionalProducts, key = { "p-${it.id}" }) {
                    ProductRow(it) { onOpenProduct(it.id) }
                }
            }
        }
    }
}
