package com.l2b.vendor.core.ui.components.button

import androidx.compose.foundation.layout.height
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme

/**
 * Universal Help affordance for top bars and detail screens.
 * Outlined chip — Neutral1, SemiBold — per design system.
 */
@Composable
fun L2BHelpButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    compact: Boolean = false,
) {
    val buttonHeight = if (compact) {
        L2BDimens.buttonHeightSmall
    } else {
        L2BDimens.buttonHeight
    }

    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.height(buttonHeight).then(modifier),
        shape = L2BShapes.button,
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = L2BColors.Neutral1,
        ),
        border = ButtonDefaults.outlinedButtonBorder(enabled = enabled),
    ) {
        Text(
            text = "Help",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
        )
    }
}
