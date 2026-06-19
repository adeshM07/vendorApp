package com.l2b.vendor.core.designsystem.icons

import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.size
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens

/**
 * M3 outlined info icon — KPI hints, tooltips, and contextual help affordances.
 */
@Composable
fun L2BInfoIcon(
    modifier: Modifier = Modifier,
    tint: Color = L2BColors.Neutral4,
    contentDescription: String? = null,
) {
    Icon(
        imageVector = L2BIcons.Info,
        contentDescription = contentDescription,
        tint = tint,
        modifier = modifier.size(L2BDimens.infoIconSize),
    )
}
