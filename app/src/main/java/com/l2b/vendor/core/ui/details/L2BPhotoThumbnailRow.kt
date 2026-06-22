package com.l2b.vendor.core.ui.details

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

/** Horizontal photo thumbnails with a leading section label (Site Photos, etc.). */
@Composable
fun L2BPhotoThumbnailRow(
    label: String,
    @DrawableRes photoResIds: List<Int>,
    modifier: Modifier = Modifier,
    thumbnailSize: Dp = L2BDimens.detailPhotoThumbnailSize,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
    ) {
        Text(
            text = label,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm)) {
            photoResIds.forEach { resId ->
                Image(
                    painter = painterResource(resId),
                    contentDescription = null,
                    modifier = Modifier
                        .size(thumbnailSize)
                        .clip(RoundedCornerShape(L2BDimens.spacingSm)),
                    contentScale = ContentScale.Crop,
                )
            }
        }
    }
}
