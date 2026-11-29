package com.officeworks.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.officeworks.data.model.Product
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.components.ErrorPanel
import com.officeworks.ui.components.LoadingPanel
import com.officeworks.ui.components.ProductRow
import com.officeworks.ui.components.SectionTitle
import com.officeworks.ui.components.toCategoryTitle

@Composable
fun HomeScreen(
    state: CatalogueViewModel,
    onRetry: () -> Unit,
    onOpenCategory: (String) -> Unit,
    onOpenProduct: (Product) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(Color(0xFFE2E9E1)).padding(22.dp)) {
                Text("THE EVERYDAY EDIT", color = Color(0xFF537166), fontSize = 11.sp, letterSpacing = 1.8.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Text("Good things,\nwell chosen.", color = Color(0xFF183C35), fontSize = 32.sp, lineHeight = 36.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.height(8.dp))
                Text("Browse considered finds for home and life.", color = Color(0xFF53615B), fontSize = 14.sp)
            }
        }
        item { SectionTitle("Shop by category", "A place for everything") }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                state.categories.take(3).forEach { name ->
                    OutlinedButton(onClick = { onOpenCategory(name) }, shape = RoundedCornerShape(14.dp)) {
                        Text(name.toCategoryTitle(), maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
        }
        item { SectionTitle("Top rated", "Loved by our customers") }
        if (state.error != null && state.featured.isEmpty()) item { ErrorPanel(state.error!!, onRetry) }
        if (state.loading && state.featured.isEmpty()) item { LoadingPanel() }
        items(state.featured, key = { it.id }) { product -> ProductRow(product) { onOpenProduct(product) } }
    }
}
