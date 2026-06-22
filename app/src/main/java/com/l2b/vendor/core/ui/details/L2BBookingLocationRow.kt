package com.l2b.vendor.core.ui.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

/** "Booking for" location block with map pin and address. */
@Composable
fun L2BBookingLocationRow(
    address: String,
    modifier: Modifier = Modifier,
    title: String = "Booking for",
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(
            imageVector = Icons.Outlined.LocationOn,
            contentDescription = null,
            tint = L2BColors.Neutral3,
            modifier = Modifier
                .size(L2BDimens.iconSizeSmall)
                .padding(top = 2.dp),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingSm),
        ) {
            Text(
                text = title,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral1,
            )
            Text(
                text = address,
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 2.dp),
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
