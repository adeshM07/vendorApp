package com.l2b.vendor.core.ui.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BTheme

enum class L2BConfirmationStyle {
    Primary,
    Destructive,
}

@Composable
fun L2BConfirmationDialog(
    title: String,
    message: String,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    cancelLabel: String = "Cancel",
    style: L2BConfirmationStyle = L2BConfirmationStyle.Primary,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = modifier,
        title = {
            Text(
                text = title,
                style = L2BTheme.typography.title,
                color = MaterialTheme.colorScheme.onBackground,
            )
        },
        text = {
            Text(
                text = message,
                style = L2BTheme.typography.subTitle,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(
                    text = confirmLabel,
                    style = L2BTheme.typography.title,
                    color = when (style) {
                        L2BConfirmationStyle.Primary -> MaterialTheme.colorScheme.primary
                        L2BConfirmationStyle.Destructive -> L2BColors.Danger1
                    },
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = cancelLabel,
                    style = L2BTheme.typography.title,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        },
    )
}
