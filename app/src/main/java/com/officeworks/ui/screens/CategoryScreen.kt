package com.officeworks.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.components.DetailTopBar
import com.officeworks.ui.components.ErrorPanel
import com.officeworks.ui.components.LoadingPanel
import com.officeworks.ui.components.ProductRow
import com.officeworks.ui.components.SectionTitle
import com.officeworks.data.model.CategoryProducts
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

    Column(Modifier.fillMaxSize()) {
        DetailTopBar(state.selectedCategory.toCategoryTitle(), onBack)
        when {
            isLoading -> LoadingPanel(Modifier.weight(1f))
            error != null -> ErrorPanel(
                error.ifBlank { stringResource(R.string.error_generic) },
                onRetry,
                Modifier.padding(20.dp)
            )

            category != null -> CategoryProductContent(category, onOpenProduct)
        }
    }
}

@Composable
internal fun CategoryProductContent(category: CategoryProducts, onOpenProduct: (Int) -> Unit) {
    val additionalProducts = remember(category) {
        val featuredIds = category.featured.mapTo(mutableSetOf()) { it.id }
        category.products.filterNot { it.id in featuredIds }
    }
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(10.dp)
    ) {
        item(key = "featured-title") {
            SectionTitle(
                stringResource(R.string.category_featured_title),
                stringResource(R.string.category_featured_subtitle)
            )
        }
        items(category.featured, key = { "f-${it.id}" }) { product ->
            ProductRow(product) { onOpenProduct(product.id) }
        }
        if (additionalProducts.isNotEmpty()) {
            item(key = "more-title") {
                SectionTitle(
                    stringResource(R.string.category_more_title),
                    stringResource(R.string.category_more_subtitle)
                )
            }
            items(additionalProducts, key = { "p-${it.id}" }) { product ->
                ProductRow(product) { onOpenProduct(product.id) }
            }
        }
    }
}
