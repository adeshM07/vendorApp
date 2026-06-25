package com.l2b.vendor.feature.rental.presentation.screen.starttask

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun StartTaskSuccessDialog(
    onOkClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false,
        ),
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(L2BColors.Black.copy(alpha = 0.45f)),
            contentAlignment = Alignment.Center,
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = L2BDimens.screenPadding),
                shape = RoundedCornerShape(L2BDimens.spacingMd),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = L2BDimens.spacingXl,
                            vertical = L2BDimens.spacingXl,
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .background(L2BColors.Success1, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = L2BColors.White,
                            modifier = Modifier.size(36.dp),
                        )
                    }
                    Text(
                        text = "Great Let's start the task",
                        style = L2BTheme.typography.title.copy(fontSize = 18.sp),
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = L2BDimens.spacingLg),
                    )
                    Text(
                        text = "As we starting this project, please ensure that before you take a break, log your progress and pause the task.",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral3,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = L2BDimens.spacingSm),
                    )
                    L2BPrimaryButton(
                        text = "Ok",
                        onClick = onOkClick,
                        containerColor = L2BColors.Primary2,
                        contentColor = L2BColors.Neutral2,
                        modifier = Modifier.padding(top = L2BDimens.spacingLg),
                    )
                }
            }
        }
    }
}
