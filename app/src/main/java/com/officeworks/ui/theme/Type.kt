package com.officeworks.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

/** Named app text styles. Screen composables select a style instead of defining typography inline. */
object CatalogueTextStyles {
    val body = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        color = CatalogueColors.text
    )
    val navIcon = TextStyle(fontSize = 22.sp, lineHeight = 26.sp)
    val navLabel = TextStyle(fontSize = 12.sp, lineHeight = 16.sp)
    val brandMonogram = TextStyle(
        fontSize = 20.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.Bold,
        color = CatalogueColors.surface
    )
    val brandName = TextStyle(
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = 2.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.brandGreen
    )
    val brandTagline = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.Bold,
        color = CatalogueColors.mutedGreen
    )
    val heroKicker = TextStyle(
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 1.8.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.brandGreenLight
    )
    val heroTitle = TextStyle(
        fontSize = 32.sp,
        lineHeight = 36.sp,
        fontWeight = FontWeight.Medium,
        color = CatalogueColors.brandGreen
    )
    val heroDescription =
        TextStyle(fontSize = 14.sp, lineHeight = 20.sp, color = CatalogueColors.secondaryText)
    val sectionTitle = TextStyle(
        fontSize = 21.sp,
        lineHeight = 28.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.brandGreen
    )
    val sectionSubtitle =
        TextStyle(fontSize = 12.sp, lineHeight = 16.sp, color = CatalogueColors.mutedText)
    val categoryChip = TextStyle(fontSize = 14.sp, lineHeight = 20.sp, color = CatalogueColors.text)
    val categoryInitial = TextStyle(
        fontSize = 18.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.Bold,
        color = CatalogueColors.forest
    )
    val categoryName = TextStyle(
        fontSize = 16.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.text
    )
    val allProducts = TextStyle(
        fontSize = 21.sp,
        lineHeight = 28.sp,
        fontWeight = FontWeight.Bold,
        color = CatalogueColors.text
    )
    val allProductsAction = TextStyle(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.forest
    )
    val detailTopBar = TextStyle(
        fontSize = 18.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.brandGreen
    )
    val productCategory = TextStyle(
        fontSize = 9.sp,
        lineHeight = 14.sp,
        letterSpacing = 1.2.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.categoryText
    )
    val productTitle = TextStyle(
        fontSize = 15.sp,
        lineHeight = 19.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.text
    )
    val productRating =
        TextStyle(fontSize = 11.sp, lineHeight = 16.sp, color = CatalogueColors.rating)
    val productPrice = TextStyle(
        fontSize = 15.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Bold,
        color = CatalogueColors.brandGreen
    )
    val detailCategory = TextStyle(
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 1.5.sp,
        fontWeight = FontWeight.Bold,
        color = CatalogueColors.categoryAccent
    )
    val detailTitle = TextStyle(
        fontSize = 27.sp,
        lineHeight = 32.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.brandGreen
    )
    val detailPrice = TextStyle(
        fontSize = 22.sp,
        lineHeight = 28.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.text
    )
    val detailRating =
        TextStyle(fontSize = 16.sp, lineHeight = 24.sp, color = CatalogueColors.detailRating)
    val detailSection = TextStyle(
        fontSize = 17.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.text
    )
    val detailDescription = TextStyle(
        fontSize = 16.sp,
        lineHeight = 23.sp,
        color = CatalogueColors.productSecondaryText
    )
    val enquiryHeadline = TextStyle(
        fontSize = 26.sp,
        lineHeight = 32.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.brandGreen
    )
    val enquiryProduct = TextStyle(
        fontSize = 16.sp,
        lineHeight = 24.sp,
        color = CatalogueColors.enquirySecondaryText
    )
    val enquiryNote =
        TextStyle(fontSize = 12.sp, lineHeight = 18.sp, color = CatalogueColors.enquiryNote)
    val errorMessage = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = CatalogueColors.errorText,
        textAlign = TextAlign.Center
    )
    val buttonLabel = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.surface
    )
    val textAction = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.Medium,
        color = CatalogueColors.forest
    )
    val searchHint =
        TextStyle(fontSize = 13.sp, lineHeight = 18.sp, color = CatalogueColors.secondaryText)
    val recentTitle = TextStyle(
        fontSize = 17.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.text
    )
    val recentItem = TextStyle(fontSize = 14.sp, lineHeight = 20.sp, color = CatalogueColors.text)
    val recentAction =
        TextStyle(fontSize = 12.sp, lineHeight = 16.sp, color = CatalogueColors.secondaryText)
    val noResultsIcon =
        TextStyle(fontSize = 36.sp, lineHeight = 40.sp, color = CatalogueColors.brandGreen)
    val noResultsTitle = TextStyle(
        fontSize = 20.sp,
        lineHeight = 28.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.text
    )
    val noResultsMessage = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = CatalogueColors.secondaryText,
        textAlign = TextAlign.Center
    )
    val thanksIcon =
        TextStyle(fontSize = 36.sp, lineHeight = 40.sp, color = CatalogueColors.brandGreen)
    val thanksTitle = TextStyle(
        fontSize = 30.sp,
        lineHeight = 36.sp,
        fontWeight = FontWeight.SemiBold,
        color = CatalogueColors.brandGreen
    )
    val thanksMessage = TextStyle(
        fontSize = 16.sp,
        lineHeight = 24.sp,
        color = CatalogueColors.enquirySecondaryText,
        textAlign = TextAlign.Center
    )
    val imagePlaceholder =
        TextStyle(fontSize = 26.sp, lineHeight = 32.sp, color = CatalogueColors.imagePlaceholder)
    val fieldLabel = TextStyle(fontSize = 14.sp, lineHeight = 20.sp)
    val input = TextStyle(fontSize = 15.sp, lineHeight = 22.sp, color = CatalogueColors.text)
    val inputHint = TextStyle(fontSize = 15.sp, lineHeight = 22.sp, color = CatalogueColors.secondaryText)
}

val Typography = Typography(
    bodyLarge = CatalogueTextStyles.body,
    bodyMedium = CatalogueTextStyles.body,
    bodySmall = CatalogueTextStyles.recentAction,
    titleLarge = CatalogueTextStyles.sectionTitle,
    titleMedium = CatalogueTextStyles.detailTopBar,
    titleSmall = CatalogueTextStyles.recentTitle,
    labelLarge = CatalogueTextStyles.textAction,
    labelMedium = CatalogueTextStyles.navLabel,
    labelSmall = CatalogueTextStyles.productCategory
)
