package com.l2b.vendor.core.ui.details

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import com.l2b.vendor.core.designsystem.theme.L2BSemantic
import com.l2b.vendor.core.designsystem.theme.L2BTheme

/** Odometer photo thumbnails with optional View Logs action. */
@Composable
fun L2BOdometerPhotosSection(
    @DrawableRes photoResIds: List<Int>,
    onViewLogsClick: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Machine odometer image",
    actionLabel: String = "View Logs",
    thumbnailSize: Dp = L2BDimens.detailPhotoThumbnailSize,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = title,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = actionLabel,
                style = L2BTheme.typography.subTitle,
                color = L2BSemantic.success,
                modifier = Modifier.clickable(onClick = onViewLogsClick),
            )
        }
        if (photoResIds.isNotEmpty()) {
            Row(
                modifier = Modifier.padding(top = L2BDimens.spacingSm),
                horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
            ) {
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
}
