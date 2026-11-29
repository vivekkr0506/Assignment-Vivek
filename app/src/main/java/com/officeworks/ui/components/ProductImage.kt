package com.officeworks.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.officeworks.BuildConfig
import com.officeworks.R
import com.officeworks.core.constants.ApiRoutes
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
@OptIn(ExperimentalGlideComposeApi::class)
fun RemoteProductImage(productId: Int, modifier: Modifier = Modifier) {
    val imageRoute = ApiRoutes.PRODUCT_IMAGE.replace("{id}", productId.toString())
    val url = "${BuildConfig.CATALOGUE_API_BASE_URL.trimEnd('/')}/$imageRoute"
    Box(
        modifier.background(CatalogueColors.productImageBackground),
        contentAlignment = Alignment.Center
    ) {
        Text(
            stringResource(R.string.common_image_placeholder),
            style = CatalogueTextStyles.imagePlaceholder
        )
        GlideImage(
            model = url,
            contentDescription = stringResource(R.string.common_product_image),
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            contentScale = ContentScale.Fit
        )
    }
}
