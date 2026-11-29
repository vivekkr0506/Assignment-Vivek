package com.officeworks.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.Icons
import com.officeworks.ui.components.ErrorPanel
import com.officeworks.ui.components.LoadingPanel
import com.officeworks.ui.components.SectionTitle
import com.officeworks.ui.components.toCategoryTitle

@Composable
fun CategoriesScreen(
    categories: List<String>,
    loading: Boolean,
    error: String?,
    onRetry: () -> Unit,
    onClick: (String) -> Unit
) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        SectionTitle("Explore categories", "Find your next favourite")
        Spacer(Modifier.size(18.dp))
        when {
            loading && categories.isEmpty() -> LoadingPanel()
            error != null && categories.isEmpty() -> ErrorPanel(error, onRetry)
            else -> categories.forEach { category ->
                Card(
                    Modifier.fillMaxWidth().padding(bottom = 12.dp).clickable { onClick(category) },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Row(Modifier.padding(horizontal = 18.dp, vertical = 18.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(44.dp).clip(RoundedCornerShape(14.dp)).background(Color(0xFFF0F2EC)), contentAlignment = Alignment.Center) {
                            Text(category.firstOrNull()?.uppercase() ?: "•", color = Color(0xFF315C4E), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        }
                        Spacer(Modifier.width(14.dp))
                        Text(category.toCategoryTitle(), Modifier.weight(1f), fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open category",
                            tint = Color(0xFF315C4E)
                        )
                    }
                }
            }
        }
    }
}
