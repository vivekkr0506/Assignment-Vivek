package com.officeworks.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.officeworks.data.model.Product

@Composable
fun ThanksScreen(product: Product?, onDone: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(28.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(76.dp).clip(CircleShape).background(Color(0xFFDCEADF)), contentAlignment = Alignment.Center) {
            Text("✓", color = Color(0xFF183C35), fontSize = 36.sp)
        }
        Text("Thank you", fontSize = 30.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF183C35), modifier = Modifier.padding(top = 20.dp))
        Text("Your enquiry about ${product?.title ?: "this product"} has been sent. Our team will be in touch.", color = Color(0xFF66736D), lineHeight = 24.sp, modifier = Modifier.padding(top = 8.dp, bottom = 24.dp))
        Button(onClick = onDone, shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF183C35))) { Text("Back to discover") }
    }
}
