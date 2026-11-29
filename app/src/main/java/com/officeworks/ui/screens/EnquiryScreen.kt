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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.components.DetailTopBar
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
fun EnquiryScreen(
    state: CatalogueViewModel,
    onBack: () -> Unit,
    onSubmit: (String, String, String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var validation by remember { mutableStateOf<String?>(null) }
    val invalidNameMessage = stringResource(R.string.enquiry_invalid_name)
    val invalidEmailMessage = stringResource(R.string.enquiry_invalid_email)
    Column(Modifier.fillMaxSize()) {
        DetailTopBar(stringResource(R.string.enquiry_title), onBack)
        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Text(
                stringResource(R.string.enquiry_intro),
                style = CatalogueTextStyles.enquiryHeadline
            )
            Text(
                state.selected?.title.orEmpty(),
                style = CatalogueTextStyles.enquiryProduct,
                modifier = Modifier.padding(top = 5.dp, bottom = 18.dp)
            )
            EnquiryTextField(
                name,
                { name = it; validation = null },
                stringResource(R.string.enquiry_name_hint)
            )
            Spacer(Modifier.height(12.dp))
            EnquiryTextField(
                email,
                { email = it; validation = null },
                stringResource(R.string.enquiry_email_hint)
            )
            Spacer(Modifier.height(12.dp))
            EnquiryTextField(phone, { phone = it }, stringResource(R.string.enquiry_phone_hint))
            Spacer(Modifier.height(12.dp))
            EnquiryTextField(
                message,
                { message = it },
                stringResource(R.string.enquiry_message_hint),
                minLines = 4
            )
            validation?.let {
                Text(
                    it,
                    style = CatalogueTextStyles.errorMessage,
                    modifier = Modifier.padding(top = 10.dp)
                )
            }
            state.error?.let {
                Text(
                    it.ifBlank { stringResource(R.string.enquiry_send_failed) },
                    style = CatalogueTextStyles.errorMessage,
                    modifier = Modifier.padding(top = 10.dp)
                )
            }
            Text(
                stringResource(R.string.enquiry_privacy_note),
                style = CatalogueTextStyles.enquiryNote,
                modifier = Modifier.padding(top = 14.dp)
            )
        }
        Button(
            onClick = {
                validation = when {
                    name.trim().length < 2 -> invalidNameMessage
                    !email.trim()
                        .matches(Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) -> invalidEmailMessage

                    else -> null
                }
                if (validation == null) onSubmit(
                    name.trim(),
                    email.trim(),
                    phone.trim(),
                    message.trim()
                )
            },
            enabled = !state.sending,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = CatalogueColors.brandGreen)
        ) {
            Text(
                stringResource(if (state.sending) R.string.enquiry_sending else R.string.enquiry_send),
                style = CatalogueTextStyles.buttonLabel
            )
        }
    }
}

@Composable
private fun EnquiryTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    minLines: Int = 1
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        textStyle = CatalogueTextStyles.input,
        label = { Text(label, style = CatalogueTextStyles.fieldLabel) },
        singleLine = minLines == 1,
        minLines = minLines,
        shape = RoundedCornerShape(20.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = CatalogueColors.text,
            unfocusedTextColor = CatalogueColors.text,
            focusedContainerColor = CatalogueColors.surface,
            unfocusedContainerColor = CatalogueColors.surface,
            focusedBorderColor = CatalogueColors.forest,
            unfocusedBorderColor = CatalogueColors.border,
            focusedLabelColor = CatalogueColors.forest,
            unfocusedLabelColor = CatalogueColors.secondaryText
        )
    )
}
