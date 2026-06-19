package com.l2b.vendor.core.designsystem.components.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.l2b.vendor.core.designsystem.components.button.L2BIconButton
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes

@Composable
fun L2BVerticalActionRail(
    actions: List<Pair<ImageVector, () -> Unit>>,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = L2BShapes.chip,
        shadowElevation = L2BDimens.spacingXs,
    ) {
        Column(
            modifier = Modifier.padding(L2BDimens.spacingXs),
            verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingXs),
        ) {
            actions.forEach { (icon, onClick) ->
                L2BIconButton(icon = icon, onClick = onClick)
            }
        }
    }
}
