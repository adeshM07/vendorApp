package com.l2b.vendor.core.designsystem.components.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.l2b.vendor.core.designsystem.theme.L2BDimens

data class L2BBottomNavEntry(
    val label: String,
    val icon: ImageVector,
)

@Composable
fun L2BBottomNavBar(
    items: List<L2BBottomNavEntry>,
    selectedIndex: Int,
    onItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = L2BDimens.spacingSm,
    ) {
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(L2BDimens.bottomNavHeight),
        ) {
            items.forEachIndexed { index, entry ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(L2BDimens.bottomNavHeight)
                        .clickable { onItemClick(index) },
                    contentAlignment = Alignment.Center,
                ) {
                    L2BBottomNavItem(
                        label = entry.label,
                        icon = entry.icon,
                        selected = index == selectedIndex,
                    )
                }
            }
        }
    }
}
