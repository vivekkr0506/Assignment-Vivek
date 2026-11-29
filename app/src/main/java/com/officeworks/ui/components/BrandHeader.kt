package com.officeworks.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
fun BrandHeader() {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(CatalogueColors.brandGreen),
            contentAlignment = Alignment.Center
        ) {
            Text(
                stringResource(R.string.brand_monogram),
                style = CatalogueTextStyles.brandMonogram
            )
        }
        Spacer(Modifier.width(10.dp))
        Column {
            Text(
                stringResource(R.string.brand_name),
                style = CatalogueTextStyles.brandName
            )
            Text(
                stringResource(R.string.brand_tagline),
                style = CatalogueTextStyles.brandTagline
            )
        }
    }
}
