package com.officeworks.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.data.model.Product
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
fun ThanksScreen(product: Product?, onDone: () -> Unit) {
    val productTitle = product?.title ?: stringResource(R.string.thanks_fallback_product)
    Column(
        Modifier
            .fillMaxSize()
            .padding(28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            Modifier
                .size(76.dp)
                .clip(CircleShape)
                .background(CatalogueColors.successBackground),
            contentAlignment = Alignment.Center
        ) {
            Text(
                stringResource(R.string.common_success_checkmark),
                style = CatalogueTextStyles.thanksIcon
            )
        }
        Text(
            stringResource(R.string.thanks_title),
            style = CatalogueTextStyles.thanksTitle,
            modifier = Modifier.padding(top = 20.dp)
        )
        Text(
            stringResource(R.string.thanks_confirmation, productTitle),
            style = CatalogueTextStyles.thanksMessage,
            modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
        )
        Button(
            onClick = onDone,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = CatalogueColors.brandGreen)
        ) { Text(stringResource(R.string.thanks_done), style = CatalogueTextStyles.buttonLabel) }
    }
}
