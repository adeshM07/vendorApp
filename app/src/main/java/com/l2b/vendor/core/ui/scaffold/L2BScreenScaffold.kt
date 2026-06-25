package com.l2b.vendor.core.ui.scaffold

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.L2BColors

/**
 * Standard screen shell for edge-to-edge apps.
 *
 * [MainActivity] enables edge-to-edge once; this scaffold pairs [Scaffold] with [L2BTopBar],
 * which consumes status-bar insets so headers are not drawn behind the system bar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun L2BScreenScaffold(
    title: String,
    onBackClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    containerColor: Color = L2BColors.White,
    titleStyle: TextStyle? = null,
    outlinedActionText: String? = null,
    onOutlinedActionClick: (() -> Unit)? = null,
    onHelpClick: (() -> Unit)? = null,
    reserveLeadingSpaceWhenNoBack: Boolean = false,
    applyNavigationBarsPadding: Boolean = true,
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .then(
                if (applyNavigationBarsPadding) {
                    Modifier.navigationBarsPadding()
                } else {
                    Modifier
                },
            ),
        containerColor = containerColor,
        topBar = {
            L2BTopBar(
                title = title,
                onBackClick = onBackClick,
                onHelpClick = onHelpClick,
                outlinedActionText = outlinedActionText,
                onOutlinedActionClick = onOutlinedActionClick,
                containerColor = containerColor,
                titleStyle = titleStyle,
                reserveLeadingSpaceWhenNoBack = reserveLeadingSpaceWhenNoBack,
            )
        },
        content = content,
    )
}
