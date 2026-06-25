package com.l2b.vendor.core.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.l2b.vendor.app.R

val ExoFontFamily = FontFamily(
    Font(R.font.exo_regular, FontWeight.Normal),
    Font(R.font.exo_regular, FontWeight.Medium),
    Font(R.font.exo_bold, FontWeight.SemiBold),
    Font(R.font.exo_bold, FontWeight.Bold),
)

private fun exoStyle(
    sizeSp: Int,
    weight: FontWeight,
    lineHeightPercent: Float = 1.2f,
): TextStyle {
    val fontSize = sizeSp.sp
    return TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = weight,
        fontSize = fontSize,
        lineHeight = (sizeSp * lineHeightPercent).sp,
        letterSpacing = 0.sp,
    )
}

@Immutable
data class L2BExtendedTypography(
    val pageTitle: TextStyle,
    val title: TextStyle,
    val subTitle: TextStyle,
    val heading: TextStyle,
    val subHeading: TextStyle,
    val body1: TextStyle,
    val body: TextStyle,
    val switcher: TextStyle,
    val headingTab: TextStyle,
    val subHeadingTab: TextStyle,
)

val L2BExtendedTypographyDefault = L2BExtendedTypography(
    pageTitle = exoStyle(sizeSp = 24, weight = FontWeight.Bold),
    title = exoStyle(sizeSp = 16, weight = FontWeight.Bold),
    subTitle = exoStyle(sizeSp = 12, weight = FontWeight.Normal),
    heading = exoStyle(sizeSp = 16, weight = FontWeight.Medium, lineHeightPercent = 1f),
    subHeading = exoStyle(sizeSp = 10, weight = FontWeight.Normal),
    body1 = exoStyle(sizeSp = 8, weight = FontWeight.Normal),
    body = exoStyle(sizeSp = 8, weight = FontWeight.Normal),
    switcher = exoStyle(sizeSp = 12, weight = FontWeight.Bold),
    headingTab = exoStyle(sizeSp = 10, weight = FontWeight.Bold),
    subHeadingTab = exoStyle(sizeSp = 6, weight = FontWeight.Normal),
)

val LocalL2BExtendedTypography = staticCompositionLocalOf { L2BExtendedTypographyDefault }

fun l2bMaterialTypography(extended: L2BExtendedTypography = L2BExtendedTypographyDefault): Typography =
    Typography(
        headlineMedium = extended.pageTitle,
        titleMedium = extended.title,
        titleSmall = extended.subTitle,
        bodyMedium = extended.heading,
        bodySmall = extended.subHeading,
        labelMedium = extended.headingTab,
        labelSmall = extended.subHeadingTab,
    )