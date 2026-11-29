package com.officeworks.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.data.model.Product
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.components.ErrorPanel
import com.officeworks.ui.components.LoadingPanel
import com.officeworks.ui.components.ProductRow
import com.officeworks.ui.components.SectionTitle
import com.officeworks.ui.components.toCategoryTitle
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
fun HomeScreen(
    state: CatalogueViewModel,
    onRetry: () -> Unit,
    onOpenCategory: (String) -> Unit,
    onBrowseProducts: () -> Unit,
    onOpenProduct: (Product) -> Unit
) {
    val categories = state.categories
    val featured = state.featured
    val error = state.error
    val isLoading = state.loading

    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item(key = "hero") {
            Column(
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(CatalogueColors.paleGreen)
                    .padding(22.dp)
            ) {
                Text(
                    stringResource(R.string.home_hero_kicker),
                    style = CatalogueTextStyles.heroKicker
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    stringResource(R.string.home_hero_title),
                    style = CatalogueTextStyles.heroTitle
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    stringResource(R.string.home_hero_description),
                    style = CatalogueTextStyles.heroDescription
                )
            }
        }
        item(key = "category-title") {
            SectionTitle(
                stringResource(R.string.home_categories_title),
                stringResource(R.string.home_categories_subtitle)
            )
        }
        item(key = "category-chips") {
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { name ->
                    OutlinedButton(
                        onClick = { onOpenCategory(name) },
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(name.toCategoryTitle(), style = CatalogueTextStyles.categoryChip, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
        }
        item(key = "featured-title") {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = androidx.compose.ui.Alignment.Top
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        stringResource(R.string.home_top_rated_title),
                        style = CatalogueTextStyles.sectionTitle
                    )
                    Text(
                        stringResource(R.string.home_top_rated_subtitle),
                        style = CatalogueTextStyles.sectionSubtitle,
                        modifier = Modifier.padding(top = 3.dp)
                    )
                }
                Row(
                    modifier = Modifier
                        .padding(start = 8.dp, top = 1.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(CatalogueColors.paleGreen)
                        .clickable(onClick = onBrowseProducts)
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {
                    Text(
                        stringResource(R.string.home_all_products),
                        style = CatalogueTextStyles.allProductsAction
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = CatalogueColors.forest,
                        modifier = Modifier
                            .padding(start = 4.dp)
                            .size(14.dp)
                    )
                }
            }
        }
        if (error != null && featured.isEmpty()) item(key = "load-error") {
            ErrorPanel(error.ifBlank { stringResource(R.string.error_generic) }, onRetry)
        }
        if (isLoading && featured.isEmpty()) item(key = "loading") { LoadingPanel() }
        items(
            featured,
            key = { "home-product-${it.id}" }) { product ->
            ProductRow(product) {
                onOpenProduct(
                    product
                )
            }
        }
    }
}
