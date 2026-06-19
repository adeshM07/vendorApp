package com.l2b.vendor.core.designsystem.components.control

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes

/**
 * Checkbox — 24×24 dp, 4 dp corner radius, 1 dp Success 2 border when unchecked.
 */
@Composable
fun L2BCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val shape = L2BShapes.checkbox
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .size(L2BDimens.checkboxSize)
            .semantics { role = Role.Checkbox }
            .clip(shape)
            .then(
                if (checked) {
                    Modifier.background(
                        color = if (enabled) {
                            L2BColors.Success1
                        } else {
                            L2BColors.Success1.copy(alpha = 0.38f)
                        },
                    )
                } else {
                    Modifier
                        .border(
                            width = 1.dp,
                            color = if (enabled) {
                                L2BColors.Success2
                            } else {
                                L2BColors.Success2.copy(alpha = 0.38f)
                            },
                            shape = shape,
                        )
                        .background(L2BColors.White)
                },
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                role = Role.Checkbox,
                onClick = { onCheckedChange(!checked) },
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (checked) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = L2BColors.White,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}
