package com.l2b.vendor.core.designsystem.components.chip

import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.designsystem.theme.L2BSemantic

enum class L2BStatusChipStyle {
    Active,
    Pending,
    Upcoming,
    Danger,
    Neutral,
}

@Composable
fun L2BStatusChip(
    label: String,
    style: L2BStatusChipStyle,
    modifier: Modifier = Modifier,
) {
    val (container, content) = when (style) {
        L2BStatusChipStyle.Active -> L2BColors.Success3 to L2BSemantic.success
        L2BStatusChipStyle.Pending -> L2BColors.Primary5 to MaterialTheme.colorScheme.primary
        L2BStatusChipStyle.Upcoming -> L2BColors.Auxiliary5 to L2BColors.Auxiliary1
        L2BStatusChipStyle.Danger -> L2BColors.Danger4 to L2BSemantic.danger
        L2BStatusChipStyle.Neutral -> MaterialTheme.colorScheme.surfaceVariant to
            MaterialTheme.colorScheme.onSurfaceVariant
    }
    AssistChip(
        onClick = {},
        modifier = modifier,
        enabled = false,
        label = { Text(text = label, style = L2BTheme.typography.subHeading) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = container,
            labelColor = content,
            disabledContainerColor = container,
            disabledLabelColor = content,
        ),
    )
}
