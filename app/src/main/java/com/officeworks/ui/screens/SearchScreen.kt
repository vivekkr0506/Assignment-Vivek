package com.officeworks.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.components.ErrorPanel
import com.officeworks.ui.components.LoadingPanel
import com.officeworks.ui.components.ProductRow
import com.officeworks.ui.components.SectionTitle

@Composable
fun SearchScreen(state: CatalogueViewModel, onSearch: (String) -> Unit, onOpenProduct: (Int) -> Unit) {
    var query by remember { mutableStateOf("") }
    val isLoading = state.loading
    val error = state.error
    val searchResults = state.searchResults

    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        SectionTitle("Search the catalogue", "Try a product, material or category")
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(query, { query = it }, Modifier.weight(1f), singleLine = true, label = { Text("What are you looking for?") })
            Spacer(Modifier.width(8.dp))
            Button(onClick = { if (query.isNotBlank()) onSearch(query.trim()) }, enabled = query.isNotBlank(), shape = RoundedCornerShape(14.dp)) { Text("Go") }
        }
        Spacer(Modifier.height(14.dp))
        when {
            isLoading -> LoadingPanel()
            error != null -> ErrorPanel(error, onRetry = { if (query.isNotBlank()) onSearch(query.trim()) })
            searchResults != null && searchResults.isEmpty() -> Text("No products matched “$query”. Try another search.", color = Color(0xFF62716B), modifier = Modifier.padding(top = 12.dp))
            searchResults != null -> LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(searchResults, key = { it.id }) { ProductRow(it) { onOpenProduct(it.id) } }
            }
            else -> Text("Search product names, descriptions and categories.", color = Color(0xFF62716B), modifier = Modifier.padding(top = 12.dp))
        }
    }
}
