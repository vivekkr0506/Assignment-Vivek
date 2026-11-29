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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.data.model.Product
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
fun ProductRow(product: Product, onClick: () -> Unit) {
    Card(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CatalogueColors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            RemoteProductImage(product.id, Modifier
                .size(94.dp)
                .clip(RoundedCornerShape(13.dp)))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    product.category.toCategoryTitle().uppercase(),
                    style = CatalogueTextStyles.productCategory
                )
                Text(
                    product.title,
                    style = CatalogueTextStyles.productTitle,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    stringResource(
                        R.string.product_reviews,
                        product.ratingScore,
                        product.ratingCount
                    ),
                    style = CatalogueTextStyles.productRating,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    stringResource(R.string.product_price, product.price),
                    style = CatalogueTextStyles.productPrice,
                    modifier = Modifier.padding(top = 5.dp)
                )
            }
        }
    }
}

fun String.toCategoryTitle() =
    replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
