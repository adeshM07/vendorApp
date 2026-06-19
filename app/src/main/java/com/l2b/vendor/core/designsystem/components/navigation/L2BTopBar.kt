package com.l2b.vendor.core.designsystem.components.navigation

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.components.button.L2BIconButton
import com.l2b.vendor.core.designsystem.components.button.L2BTextButton
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun L2BTopBar(
    title: String,
    modifier: Modifier = Modifier,
    onBackClick: (() -> Unit)? = null,
    onHelpClick: (() -> Unit)? = null,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(L2BDimens.topBarHeight)
                .padding(horizontal = L2BDimens.spacingSm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (onBackClick != null) {
                L2BIconButton(
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    onClick = onBackClick,
                    contentDescription = "Back",
                )
            }
            Text(
                text = title,
                style = L2BTheme.typography.title,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = if (onBackClick != null) L2BDimens.spacingXs else L2BDimens.spacingLg),
            )
            if (onHelpClick != null) {
                L2BTextButton(text = "Help", onClick = onHelpClick)
            }
        }
    }
}
