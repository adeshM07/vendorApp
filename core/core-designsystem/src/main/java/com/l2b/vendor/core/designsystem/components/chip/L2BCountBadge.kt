package com.l2b.vendor.core.designsystem.components.chip

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun L2BCountBadge(
    count: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = count,
        style = L2BTheme.typography.subHeadingTab,
        color = MaterialTheme.colorScheme.onPrimary,
        modifier = modifier
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primary)
            .padding(horizontal = L2BDimens.spacingSm, vertical = L2BDimens.spacingXs),
    )
}
