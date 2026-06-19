package com.l2b.vendor.core.designsystem.theme

import androidx.compose.ui.graphics.Color

/**
 * L2B Vendor design system colors — Customer Side (Colors.pdf).
 * Scale: *1* is strongest; higher numbers are lighter tints.
 */
object L2BColors {
    val Black = Color(0xFF252525)
    val White = Color(0xFFFFFEF9)

    val Neutral1 = Color(0xFF1F1F1F)
    val Neutral2 = Color(0xFF4B4B4B)
    val Neutral3 = Color(0xFF8E8E8E)
    val Neutral4 = Color(0xFFCACACA)
    val Neutral5 = Color(0xFFE1E1E1)
    val Neutral6 = Color(0xFFEEEEEE)
    val Neutral7 = Color(0xFFF5F5F5)
    val Neutral8 = Color(0xFFFEFEFE)

    val Primary1 = Color(0xFFFEA405)
    val Primary2 = Color(0xFFFEB637)
    val Primary3 = Color(0xFFFEC869)
    val Primary4 = Color(0xFFFFDB9B)
    val Primary5 = Color(0xFFFFEDCD)

    val Auxiliary1 = Color(0xFF38678C)
    val Auxiliary2 = Color(0xFF4889BC)
    val Auxiliary3 = Color(0xFF8DAFD1)
    val Auxiliary4 = Color(0xFFCBDEEC)
    val Auxiliary5 = Color(0xFFEBF1F8)

    val Danger1 = Color(0xFFF64C4C)
    val Danger2 = Color(0xFFEB6F70)
    val Danger3 = Color(0xFFFFCCD2)
    val Danger4 = Color(0xFFFEF2F2)

    val Success1 = Color(0xFF47B881)
    val Success2 = Color(0xFF6BC497)
    val Success3 = Color(0xFFC0E5D1)
    val Success4 = Color(0xFFF2FAF6)
}

object L2BSemantic {
    val success = L2BColors.Success1
    val onSuccess = L2BColors.White
    val successContainer = L2BColors.Success4
    val onSuccessContainer = L2BColors.Success1

    val danger = L2BColors.Danger1
    val onDanger = L2BColors.White
    val dangerContainer = L2BColors.Danger4
    val onDangerContainer = L2BColors.Danger1

    val warning = L2BColors.Primary2
    val info = L2BColors.Auxiliary2
}