package com.l2b.vendor.core.ui.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors

/** Read-only star rating (0–5). Full stars for whole rating; remainder outlined. */
@Composable
fun L2BStarRatingDisplay(
    rating: Float,
    modifier: Modifier = Modifier,
    maxStars: Int = 5,
) {
    val filledCount = rating.toInt().coerceIn(0, maxStars)

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        repeat(maxStars) { index ->
            val filled = index < filledCount
            Icon(
                imageVector = if (filled) Icons.Filled.Star else Icons.Outlined.StarOutline,
                contentDescription = null,
                tint = if (filled) L2BColors.Primary1 else L2BColors.Neutral4,
            )
        }
    }
}
