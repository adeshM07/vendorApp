package com.l2b.vendor.core.designsystem.components.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.util.L2BClickSoundPlayer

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
    val context = LocalContext.current

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth()) {
                HorizontalDivider(
                    color = L2BColors.Primary3,
                    thickness = 0.25.dp,
                )
                Row(modifier = Modifier.fillMaxWidth()) {
                    items.forEachIndexed { index, _ ->
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.TopCenter,
                        ) {
                            if (index == selectedIndex) {
                                Box(
                                    modifier = Modifier
                                        .width(L2BDimens.bottomNavActiveIndicatorWidth)
                                        .height(L2BDimens.bottomNavActiveIndicatorHeight)
                                        .background(L2BColors.Primary1),
                                )
                            }
                        }
                    }
                }
            }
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
                            .clickable {
                                L2BClickSoundPlayer.playClick(context)
                                onItemClick(index)
                            },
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
}
