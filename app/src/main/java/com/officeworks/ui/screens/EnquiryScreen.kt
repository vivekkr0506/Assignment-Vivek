package com.officeworks.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.components.DetailTopBar

@Composable
fun EnquiryScreen(state: CatalogueViewModel, onBack: () -> Unit, onSubmit: (String, String, String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var validation by remember { mutableStateOf<String?>(null) }
    Column(Modifier.fillMaxSize()) {
        DetailTopBar("Send an enquiry", onBack)
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
            Text("Let's talk about it", fontSize = 26.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF183C35))
            Text(state.selected?.title.orEmpty(), color = Color(0xFF66736D), modifier = Modifier.padding(top = 5.dp, bottom = 18.dp))
            OutlinedTextField(name, { name = it; validation = null }, Modifier.fillMaxWidth(), label = { Text("Your name") }, singleLine = true)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(email, { email = it; validation = null }, Modifier.fillMaxWidth(), label = { Text("Email address") }, singleLine = true)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(phone, { phone = it }, Modifier.fillMaxWidth(), label = { Text("Phone (optional)") }, singleLine = true)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(message, { message = it }, Modifier.fillMaxWidth(), label = { Text("Anything else? (optional)") }, minLines = 4)
            validation?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 10.dp)) }
            state.error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 10.dp)) }
            Text("Your details will be shared with our sales team to help with your enquiry.", color = Color(0xFF76817C), fontSize = 12.sp, modifier = Modifier.padding(top = 14.dp))
        }
        Button(
            onClick = {
                validation = when {
                    name.trim().length < 2 -> "Enter your name (at least 2 characters)."
                    !email.trim().matches(Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) -> "Enter a valid email address."
                    else -> null
                }
                if (validation == null) onSubmit(name.trim(), email.trim(), phone.trim(), message.trim())
            },
            enabled = !state.sending,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp).height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF183C35))
        ) { Text(if (state.sending) "Sending…" else "Send enquiry", fontWeight = FontWeight.SemiBold) }
    }
}
