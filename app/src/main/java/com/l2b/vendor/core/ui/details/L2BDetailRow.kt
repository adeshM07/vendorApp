package com.l2b.vendor.core.ui.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

/** Label / value row used in booking and order detail cards. */
@Composable
fun L2BDetailRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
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
            modifier = Modifier.weight(1f),
        )
        Text(
            text = value,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(start = L2BDimens.spacingMd),
        )
    }
}
