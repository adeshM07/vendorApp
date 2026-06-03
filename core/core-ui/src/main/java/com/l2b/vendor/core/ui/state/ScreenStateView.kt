package com.l2b.vendor.core.ui.state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

enum class ScreenState {
    Content,
    Loading,
    Empty,
    Error,
}

@Composable
fun ScreenStateView(
    state: ScreenState,
    modifier: Modifier = Modifier,
    emptyMessage: String = "Nothing here yet",
    errorMessage: String = "Something went wrong",
    onRetry: (() -> Unit)? = null,
    content: @Composable () -> Unit = {},
) {
    when (state) {
        ScreenState.Content -> Box(modifier = modifier) { content() }
        ScreenState.Loading -> Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        }
        ScreenState.Empty -> Column(
            modifier = modifier
                .fillMaxSize()
                .padding(L2BDimens.screenPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = emptyMessage,
                style = L2BTheme.typography.title,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        ScreenState.Error -> Column(
            modifier = modifier
                .fillMaxSize()
                .padding(L2BDimens.screenPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = errorMessage,
                style = L2BTheme.typography.title,
                color = MaterialTheme.colorScheme.onBackground,
            )
            if (onRetry != null) {
                L2BPrimaryButton(
                    text = "Try again",
                    onClick = onRetry,
                    modifier = Modifier.padding(top = L2BDimens.spacingLg),
                    fillWidth = false,
                )
            }
        }
    }
}
