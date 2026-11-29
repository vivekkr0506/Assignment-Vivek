package com.officeworks.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.officeworks.data.model.Product

@Composable
fun ProductRow(product: Product, onClick: () -> Unit) {
    Card(
        Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            RemoteProductImage(product.id, Modifier.size(94.dp).clip(RoundedCornerShape(13.dp)))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(product.category.toCategoryTitle().uppercase(), fontSize = 9.sp, letterSpacing = 1.2.sp, color = Color(0xFF74857D), fontWeight = FontWeight.SemiBold)
                Text(product.title, fontSize = 15.sp, lineHeight = 19.sp, maxLines = 2, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.SemiBold, color = Color(0xFF21352E), modifier = Modifier.padding(top = 4.dp))
                Text("★ ${"%.1f".format(product.ratingScore)}  ·  ${product.ratingCount} reviews", fontSize = 11.sp, color = Color(0xFF8A7946), modifier = Modifier.padding(top = 4.dp))
                Text("$${"%.2f".format(product.price)}", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFF183C35), modifier = Modifier.padding(top = 5.dp))
            }
        }
    }
}

fun String.toCategoryTitle() = replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
