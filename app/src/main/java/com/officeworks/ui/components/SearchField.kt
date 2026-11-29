package com.officeworks.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.officeworks.R
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
@Suppress("LongParameterList")
fun SearchField(
    value: String,
    onValueChange: (String) -> Unit,
    onSearch: () -> Unit,
    onClear: () -> Unit,
    modifier: Modifier = Modifier,
    readOnly: Boolean = false,
    onClick: () -> Unit = {}
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(enabled = readOnly, onClick = onClick),
        shape = CircleShape,
        color = CatalogueColors.surface,
        border = BorderStroke(1.dp, CatalogueColors.border)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 17.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Filled.Search,
                contentDescription = stringResource(R.string.navigation_search),
                tint = CatalogueColors.forest,
                modifier = Modifier.size(22.dp)
            )
            Spacer(Modifier.width(12.dp))
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.weight(1f),
                readOnly = readOnly,
                singleLine = true,
                textStyle = CatalogueTextStyles.input,
                cursorBrush = SolidColor(CatalogueColors.forest),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Search
                ),
                keyboardActions = KeyboardActions(onSearch = { onSearch() }),
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text(
                            stringResource(R.string.search_field_hint),
                            style = CatalogueTextStyles.inputHint,
                            maxLines = 1
                        )
                    }
                    innerTextField()
                }
            )
            Spacer(Modifier.width(8.dp))
            if (value.isNotEmpty()) {
                Icon(
                    Icons.Filled.Close,
                    contentDescription = stringResource(R.string.search_clear_description),
                    tint = CatalogueColors.secondaryText,
                    modifier = Modifier
                        .size(22.dp)
                        .clickable(onClick = onClear)
                )
            } else {
                MicrophoneGlyph()
            }
        }
    }
}

@Composable
private fun MicrophoneGlyph() {
    Canvas(Modifier.size(22.dp)) {
        val color = CatalogueColors.secondaryText
        drawRoundRect(
            color = color,
            topLeft = Offset(size.width * 0.38f, size.height * 0.08f),
            size = androidx.compose.ui.geometry.Size(size.width * 0.24f, size.height * 0.55f),
            cornerRadius = CornerRadius(size.width * 0.12f)
        )
        drawArc(
            color = color,
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(size.width * 0.2f, size.height * 0.28f),
            size = androidx.compose.ui.geometry.Size(size.width * 0.6f, size.height * 0.54f),
            style = Stroke(width = 1.7.dp.toPx())
        )
        drawLine(
            color,
            Offset(size.width * 0.5f, size.height * 0.8f),
            Offset(size.width * 0.5f, size.height * 0.96f),
            strokeWidth = 1.7.dp.toPx()
        )
        drawLine(
            color,
            Offset(size.width * 0.34f, size.height * 0.96f),
            Offset(size.width * 0.66f, size.height * 0.96f),
            strokeWidth = 1.7.dp.toPx()
        )
    }
}
