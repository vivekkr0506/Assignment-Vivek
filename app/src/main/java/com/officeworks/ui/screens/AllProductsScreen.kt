package com.officeworks.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.data.model.Product
import com.officeworks.ui.components.ErrorPanel
import com.officeworks.ui.components.LoadingPanel
import com.officeworks.ui.components.ProductRow
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
@Suppress("LongParameterList")
fun AllProductsScreen(
    products: List<Product>,
    loading: Boolean,
    error: String?,
    onBack: () -> Unit,
    onSearch: () -> Unit,
    onRetry: () -> Unit,
    onOpenProduct: (Product) -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.common_go_back),
                    tint = CatalogueColors.forest
                )
            }
            Text(
                stringResource(R.string.all_products_title),
                style = CatalogueTextStyles.allProducts,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onSearch) {
                Icon(
                    Icons.Filled.Search,
                    contentDescription = stringResource(R.string.navigation_search),
                    tint = CatalogueColors.forest
                )
            }
        }
        when {
            loading && products.isEmpty() -> LoadingPanel(Modifier.weight(1f))
            error != null && products.isEmpty() -> ErrorPanel(
                error.ifBlank { stringResource(R.string.error_generic) },
                onRetry,
                Modifier.weight(1f)
            )

            else -> LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    products,
                    key = { "all-product-${it.id}" }) { product ->
                    ProductRow(product) {
                        onOpenProduct(
                            product
                        )
                    }
                }
            }
        }
    }
}
