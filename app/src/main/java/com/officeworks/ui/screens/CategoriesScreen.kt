package com.officeworks.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.ui.components.ErrorPanel
import com.officeworks.ui.components.LoadingPanel
import com.officeworks.ui.components.SectionTitle
import com.officeworks.ui.components.toCategoryTitle
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
fun CategoriesScreen(
    categories: List<String>,
    loading: Boolean,
    error: String?,
    onRetry: () -> Unit,
    onClick: (String) -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
    ) {
        SectionTitle(
            stringResource(R.string.categories_title),
            stringResource(R.string.categories_subtitle)
        )
        Spacer(Modifier.size(18.dp))
        when {
            loading && categories.isEmpty() -> LoadingPanel(Modifier.weight(1f))
            error != null && categories.isEmpty() -> ErrorPanel(
                error.ifBlank { stringResource(R.string.error_generic) },
                onRetry,
                Modifier.weight(1f)
            )

            else -> LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(categories, key = { "category-$it" }) { category ->
                    Card(
                        Modifier
                            .fillMaxWidth()
                            .clickable { onClick(category) },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = CatalogueColors.surface)
                    ) {
                        Row(
                            Modifier.padding(horizontal = 18.dp, vertical = 18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(CatalogueColors.categoryTile),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    category.firstOrNull()?.uppercase()
                                        ?: stringResource(R.string.categories_empty_marker),
                                    style = CatalogueTextStyles.categoryInitial
                                )
                            }
                            Spacer(Modifier.width(14.dp))
                            Text(
                                category.toCategoryTitle(),
                                Modifier.weight(1f),
                                style = CatalogueTextStyles.categoryName
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = stringResource(R.string.common_open_category),
                                tint = CatalogueColors.forest
                            )
                        }
                    }
                }
            }
        }
    }
}
