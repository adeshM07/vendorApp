package com.l2b.vendor.core.ui.details

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BSemantic
import com.l2b.vendor.core.designsystem.theme.L2BTheme

/** Delivery proof thumbnail with optional full-screen view action on completed order detail. */
@Composable
fun L2BDeliveryProofImageSection(
    @DrawableRes imageRes: Int,
    onViewClick: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Delivery Proof Image",
    actionLabel: String = "View",
    previewHeight: Dp = 120.dp,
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
                color = L2BColors.Neutral1,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = actionLabel,
                style = L2BTheme.typography.subTitle,
                color = L2BSemantic.success,
                modifier = Modifier.clickable(onClick = onViewClick),
            )
        }
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingSm)
                .height(previewHeight)
                .clip(RoundedCornerShape(L2BDimens.spacingSm))
                .clickable(onClick = onViewClick),
            contentScale = ContentScale.Crop,
        )
    }
}
