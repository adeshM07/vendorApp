package com.l2b.vendor.feature.materials.presentation.screen.home

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.navigation.L2BBottomNavEntry

object MaterialsHomeShellConfig {
    /** Figma 10px gap between profile toolbar, earning card, and KPI grid. */
    val dashboardSectionGap = 10.dp
    /** Gradient extends behind the top of the first KPI row by this amount. */
    val kpiHeaderOverlap = 24.dp

    /** Figma — Upcoming Orders horizontal card (FR-MAT-011). */
    val upcomingOrderCardWidth = 282.dp
    val upcomingOrderCardCorner = 12.dp
    val upcomingOrderCardPadding = 8.dp
    val upcomingOrderCardContentGap = 8.dp
    val upcomingOrderThumbnailSize = 56.dp
    /** Inset inside the 56dp circle — larger value = smaller product image. */
    val upcomingOrderThumbnailImagePadding = 8.dp
    /** Negative spacing so circular thumbnails overlap in the horizontal strip. */
    val upcomingOrderThumbnailOverlap = (-18).dp

    val bottomNavItems = listOf(
        L2BBottomNavEntry("Orders", Icons.Default.ListAlt),
        L2BBottomNavEntry("Home", Icons.Default.Home),
        L2BBottomNavEntry("Earning", Icons.Outlined.AccountBalanceWallet),
        L2BBottomNavEntry("Inventory", Icons.Outlined.Inventory2),
    )
}
