package com.officeworks.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
fun SectionTitle(title: String, subtitle: String) {
    Column {
        Text(
            title,
            style = CatalogueTextStyles.sectionTitle
        )
        Text(
            subtitle,
            style = CatalogueTextStyles.sectionSubtitle,
            modifier = Modifier.padding(top = 3.dp)
        )
    }
}

@Composable
fun DetailTopBar(title: String, onBack: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextButton(onClick = onBack) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(R.string.common_go_back),
                tint = CatalogueColors.forest
            )
        }
        Text(
            title,
            style = CatalogueTextStyles.detailTopBar
        )
    }
}

@Composable
fun LoadingPanel(modifier: Modifier = Modifier) {
    Box(modifier
        .fillMaxWidth()
        .padding(28.dp), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = CatalogueColors.forest)
    }
}

@Composable
fun ErrorPanel(message: String, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(message, style = CatalogueTextStyles.errorMessage)
        TextButton(onClick = onRetry) { Text(stringResource(R.string.common_try_again), style = CatalogueTextStyles.textAction) }
    }
}
