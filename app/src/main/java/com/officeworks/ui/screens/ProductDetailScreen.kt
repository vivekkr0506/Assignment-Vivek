package com.officeworks.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.components.DetailTopBar
import com.officeworks.ui.components.ErrorPanel
import com.officeworks.ui.components.LoadingPanel
import com.officeworks.ui.components.RemoteProductImage
import com.officeworks.ui.components.toCategoryTitle

@Composable
fun ProductDetailScreen(state: CatalogueViewModel, onBack: () -> Unit, onEnquire: () -> Unit, onRetry: () -> Unit) {
    val product = state.selected
    val isLoading = state.loading
    val error = state.error

    Column(Modifier.fillMaxSize()) {
        DetailTopBar("Product details", onBack)
        if (isLoading && product == null) LoadingPanel(Modifier.weight(1f))
        else if (error != null && product == null) ErrorPanel(error, onRetry, Modifier.padding(20.dp))
        else if (product != null) {
            Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 22.dp)) {
                RemoteProductImage(product.id, Modifier.fillMaxWidth().height(270.dp).clip(RoundedCornerShape(22.dp)))
                androidx.compose.foundation.layout.Spacer(Modifier.height(20.dp))
                Text(product.category.toCategoryTitle().uppercase(), color = Color(0xFF648075), fontSize = 11.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
                Text(product.title, fontSize = 27.sp, lineHeight = 32.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF183C35), modifier = Modifier.padding(top = 6.dp))
                Text("$${"%.2f".format(product.price)}", fontSize = 22.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 10.dp))
                Text("★ ${"%.1f".format(product.ratingScore)}  ·  ${product.ratingCount} reviews", color = Color(0xFF7B6C3F), modifier = Modifier.padding(top = 6.dp))
                HorizontalDivider(Modifier.padding(vertical = 18.dp), color = Color(0xFFE5E4DE))
                Text("About this find", fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                Text(product.description, color = Color(0xFF5C6964), lineHeight = 23.sp, modifier = Modifier.padding(top = 8.dp, bottom = 24.dp))
            }
            Button(
                onClick = onEnquire,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp).height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF183C35))
            ) { Text("Enquire about this product", fontWeight = FontWeight.SemiBold) }
        }
    }
}
