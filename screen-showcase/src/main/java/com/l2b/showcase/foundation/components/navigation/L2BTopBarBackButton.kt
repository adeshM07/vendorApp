package com.l2b.showcase.foundation.components.navigation

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.l2b.showcase.foundation.components.button.L2BIconButton
import com.l2b.showcase.foundation.theme.L2BDimens

@Composable
fun L2BTopBarBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String = "Back",
) {
    L2BIconButton(
        icon = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
        onClick = onClick,
        contentDescription = contentDescription,
        modifier = modifier.size(L2BDimens.topBarBackIconSize),
    )
}
