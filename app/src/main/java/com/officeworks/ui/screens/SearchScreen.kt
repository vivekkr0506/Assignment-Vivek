package com.officeworks.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.data.model.Product
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.components.ErrorPanel
import com.officeworks.ui.components.LoadingPanel
import com.officeworks.ui.components.ProductRow
import com.officeworks.ui.components.SectionTitle
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles
import kotlinx.coroutines.delay

@Composable
fun SearchScreen(
    state: CatalogueViewModel,
    onSearch: (String) -> Unit,
    onOpenProduct: (Int) -> Unit
) {
    var query by rememberSaveable { mutableStateOf(state.searchQuery) }
    val normalizedQuery = query.trim()
    val isCurrentQuery = normalizedQuery.equals(state.searchQuery, ignoreCase = true)

    LaunchedEffect(normalizedQuery) {
        state.cancelSearch()
        if (normalizedQuery.length >= MIN_QUERY_LENGTH) {
            delay(SEARCH_DEBOUNCE_MS)
            onSearch(normalizedQuery)
        }
    }

    Column(Modifier
        .fillMaxSize()
        .padding(horizontal = 20.dp)) {
        SectionTitle(
            stringResource(R.string.search_title),
            stringResource(R.string.search_subtitle)
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            textStyle = CatalogueTextStyles.input,
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
            placeholder = { Text(stringResource(R.string.search_input_hint), style = CatalogueTextStyles.body) },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    TextButton(onClick = {
                        query = ""
                    }) { Text(stringResource(R.string.search_clear), style = CatalogueTextStyles.textAction) }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = CatalogueColors.text,
                unfocusedTextColor = CatalogueColors.text,
                focusedContainerColor = CatalogueColors.surface,
                unfocusedContainerColor = CatalogueColors.surface,
                focusedBorderColor = CatalogueColors.forest,
                unfocusedBorderColor = CatalogueColors.border,
                focusedLeadingIconColor = CatalogueColors.forest,
                unfocusedLeadingIconColor = CatalogueColors.secondaryText
            )
        )
        Spacer(Modifier.height(14.dp))

        when {
            normalizedQuery.length < MIN_QUERY_LENGTH -> RecentSearches(
                searches = state.recentSearches,
                onSelect = { query = it },
                onRemove = state::removeRecentSearch,
                onClear = state::clearRecentSearches,
                showHint = normalizedQuery.isNotEmpty(),
                modifier = Modifier.weight(1f)
            )

            isCurrentQuery && state.loading -> LoadingPanel(Modifier.weight(1f))
            isCurrentQuery && state.error != null -> ErrorPanel(
                message = state.error?.takeIf(String::isNotBlank)
                    ?: stringResource(R.string.error_generic),
                onRetry = { onSearch(normalizedQuery) },
                modifier = Modifier.weight(1f)
            )

            isCurrentQuery && state.searchResults != null && state.searchResults.orEmpty()
                .isEmpty() -> NoResultsContent(
                query = normalizedQuery,
                modifier = Modifier.weight(1f)
            )

            isCurrentQuery && state.searchResults != null -> SearchResults(
                products = state.searchResults.orEmpty(),
                onOpenProduct = onOpenProduct,
                modifier = Modifier.weight(1f)
            )

            else -> RecentSearches(
                searches = state.recentSearches,
                onSelect = { query = it },
                onRemove = state::removeRecentSearch,
                onClear = state::clearRecentSearches,
                showHint = false,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
@Suppress("LongParameterList")
private fun RecentSearches(
    searches: List<String>,
    onSelect: (String) -> Unit,
    onRemove: (String) -> Unit,
    onClear: () -> Unit,
    showHint: Boolean,
    modifier: Modifier = Modifier
) {
    Column(modifier.fillMaxWidth()) {
        if (showHint) {
            Text(
                stringResource(R.string.search_minimum_query),
                style = CatalogueTextStyles.searchHint
            )
            Spacer(Modifier.height(18.dp))
        }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
                stringResource(R.string.search_recent_title),
                modifier = Modifier.weight(1f),
                style = CatalogueTextStyles.recentTitle
            )
            if (searches.isNotEmpty()) {
                TextButton(onClick = onClear) {
                    Text(
                        stringResource(R.string.search_clear_all),
                        style = CatalogueTextStyles.textAction
                    )
                }
            }
        }
        if (searches.isEmpty()) {
            Text(
                stringResource(R.string.search_recent_empty),
                style = CatalogueTextStyles.heroDescription,
                modifier = Modifier.padding(top = 8.dp)
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(searches, key = { "recent-search-$it" }) { search ->
                    RecentSearchRow(search, onSelect, onRemove)
                }
            }
        }
    }
}

@Composable
private fun RecentSearchRow(
    search: String,
    onSelect: (String) -> Unit,
    onRemove: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(CatalogueColors.surface)
            .clickable { onSelect(search) }
            .padding(start = 14.dp, end = 8.dp, top = 12.dp, bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Filled.Search,
            contentDescription = null,
            tint = CatalogueColors.secondaryText,
            modifier = Modifier.size(18.dp)
        )
        Text(
            search,
            style = CatalogueTextStyles.recentItem,
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp)
        )
        TextButton(onClick = { onRemove(search) }) {
            Text(
                stringResource(R.string.search_remove),
                style = CatalogueTextStyles.recentAction
            )
        }
    }
}

@Composable
private fun SearchResults(
    products: List<Product>,
    onOpenProduct: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(products, key = { "search-product-${it.id}" }) { product ->
            ProductRow(product) { onOpenProduct(product.id) }
        }
    }
}

@Composable
private fun NoResultsContent(query: String, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier
                    .size(76.dp)
                    .clip(CircleShape)
                    .background(CatalogueColors.paleGreen),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Filled.Search,
                    contentDescription = stringResource(R.string.search_no_results_icon_description),
                    tint = CatalogueColors.forest,
                    modifier = Modifier.size(34.dp)
                )
            }
            Text(
                stringResource(R.string.search_no_results_title),
                style = CatalogueTextStyles.noResultsTitle,
                modifier = Modifier.padding(top = 18.dp)
            )
            Text(
                stringResource(R.string.search_no_results_message, query),
                style = CatalogueTextStyles.noResultsMessage,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

private const val MIN_QUERY_LENGTH = 2
private const val SEARCH_DEBOUNCE_MS = 500L
