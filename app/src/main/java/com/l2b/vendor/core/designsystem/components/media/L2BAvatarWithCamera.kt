package com.l2b.vendor.core.designsystem.components.media

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.button.L2BIconButton
import com.l2b.vendor.core.designsystem.theme.L2BColors

@Composable
fun L2BAvatarWithCamera(
    onCameraClick: () -> Unit,
    modifier: Modifier = Modifier,
    avatar: @Composable () -> Unit = {},
) {
    Box(modifier = modifier.size(72.dp)) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .border(2.dp, L2BColors.Neutral5, CircleShape),
        ) {
            avatar()
        }
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 4.dp, y = 4.dp)
                .size(28.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center,
        ) {
            L2BIconButton(
                icon = Icons.Default.CameraAlt,
                onClick = onCameraClick,
                modifier = Modifier.size(28.dp),
                contentDescription = "Change photo",
            )
        }
    }
}
