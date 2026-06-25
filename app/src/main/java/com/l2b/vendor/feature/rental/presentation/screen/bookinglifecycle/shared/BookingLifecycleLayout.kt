package com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.feature.rental.presentation.state.UpcomingBookingLifecycleTab

internal val bookingCardSizeAnimation = tween<IntSize>(
    durationMillis = 300,
    easing = FastOutSlowInEasing,
)

internal val bookingCardFadeAnimation = tween<Float>(
    durationMillis = 300,
    easing = FastOutSlowInEasing,
)

internal val bookingLifecycleTabs = listOf(
    UpcomingBookingLifecycleTab.Completed,
    UpcomingBookingLifecycleTab.Active,
    UpcomingBookingLifecycleTab.Upcoming,
)

internal object BookingLifecycleLayout {
    val machineThumbSize = 56.dp
    val mapHeight = 140.dp
    val routeDotSize = 10.dp
    val cardPadding = 12.dp
    val completedRowPaddingVertical = 16.dp
    val productCardTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
}
