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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.components.DetailTopBar
import com.officeworks.ui.components.ErrorPanel
import com.officeworks.ui.components.LoadingPanel
import com.officeworks.ui.components.RemoteProductImage
import com.officeworks.ui.components.toCategoryTitle
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
fun ProductDetailScreen(
    state: CatalogueViewModel,
    onBack: () -> Unit,
    onEnquire: () -> Unit,
    onRetry: () -> Unit
) {
    val product = state.selected
    val isLoading = state.loading
    val error = state.error

    Column(Modifier.fillMaxSize()) {
        DetailTopBar(stringResource(R.string.product_detail_title), onBack)
        if (isLoading && product == null) LoadingPanel(Modifier.weight(1f))
        else if (error != null && product == null) ErrorPanel(
            error.ifBlank { stringResource(R.string.error_generic) },
            onRetry,
            Modifier.padding(20.dp)
        )
        else if (product != null) {
            Column(
                Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 22.dp)
            ) {
                RemoteProductImage(
                    product.id,
                    Modifier
                        .fillMaxWidth()
                        .height(270.dp)
                        .clip(RoundedCornerShape(22.dp))
                )
                androidx.compose.foundation.layout.Spacer(Modifier.height(20.dp))
                Text(
                    product.category.toCategoryTitle().uppercase(),
                    style = CatalogueTextStyles.detailCategory
                )
                Text(
                    product.title,
                    style = CatalogueTextStyles.detailTitle,
                    modifier = Modifier.padding(top = 6.dp)
                )
                Text(
                    stringResource(R.string.product_price, product.price),
                    style = CatalogueTextStyles.detailPrice,
                    modifier = Modifier.padding(top = 10.dp)
                )
                Text(
                    stringResource(
                        R.string.product_reviews,
                        product.ratingScore,
                        product.ratingCount
                    ), style = CatalogueTextStyles.detailRating, modifier = Modifier.padding(top = 6.dp)
                )
                HorizontalDivider(
                    Modifier.padding(vertical = 18.dp),
                    color = CatalogueColors.divider
                )
                Text(
                    stringResource(R.string.product_detail_about),
                    style = CatalogueTextStyles.detailSection
                )
                Text(
                    product.description,
                    style = CatalogueTextStyles.detailDescription,
                    modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
                )
            }
            Button(
                onClick = onEnquire,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CatalogueColors.brandGreen)
            ) {
                Text(
                    stringResource(R.string.product_detail_enquire),
                    style = CatalogueTextStyles.buttonLabel
                )
            }
        }
    }
}
