package com.l2b.vendor.core.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

object L2BShapes {
    val button = RoundedCornerShape(8.dp)
    val inputField = RoundedCornerShape(8.dp)
    val card = RoundedCornerShape(16.dp)
    val chip = RoundedCornerShape(8.dp)
    val checkbox = RoundedCornerShape(4.dp)
    val otpDigit = RoundedCornerShape(8.dp)
    val sheetTop = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    val searchField = RoundedCornerShape(24.dp)
    val bottomNav = RoundedCornerShape(0.dp)
}

val L2BMaterialShapes = Shapes(
    extraSmall = L2BShapes.chip,
    small = L2BShapes.chip,
    medium = L2BShapes.button,
    large = L2BShapes.card,
    extraLarge = L2BShapes.sheetTop,
)
