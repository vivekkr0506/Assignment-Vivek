package com.officeworks.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
    Column(Modifier.fillMaxSize()) {
        DetailTopBar(state.selectedCategory.toCategoryTitle(), onBack)
        when {
            state.loading -> LoadingPanel(Modifier.weight(1f))
            state.error != null -> ErrorPanel(state.error!!, onRetry, Modifier.padding(20.dp))
            state.category != null -> LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(10.dp)
            ) {
                item { SectionTitle("Top rated", "The standouts in this collection") }
                items(state.category!!.featured, key = { "f-${it.id}" }) { product -> ProductRow(product) { onOpenProduct(product.id) } }
                item { SectionTitle("More to explore", "Every find in this category") }
                items(state.category!!.products.filterNot { product -> state.category!!.featured.any { it.id == product.id } }, key = { "p-${it.id}" }) {
                    ProductRow(it) { onOpenProduct(it.id) }
                }
            }
        }
    }
}
