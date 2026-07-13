package com.l2b.vendor.feature.rental.presentation.screen.starttask

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBarBackButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout
import com.l2b.vendor.feature.rental.data.mock.StartTaskGpsMockData
import kotlinx.coroutines.delay

private enum class TaskLocationVerificationState {
    Verifying,
    Verified,
    OutsideGeofence,
}

@Composable
fun OperatorTaskGpsLocationScreen(
    screenTitle: String,
    bookingId: String,
    onBackClick: () -> Unit,
    onContinueClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var verificationState by remember {
        mutableStateOf(TaskLocationVerificationState.Verifying)
    }
    var verificationAttempt by remember { mutableIntStateOf(0) }

    LaunchedEffect(bookingId, verificationAttempt) {
        verificationState = TaskLocationVerificationState.Verifying
        delay(StartTaskGpsMockData.VERIFICATION_DELAY_MS)
        verificationState = if (StartTaskGpsMockData.isOperatorWithinGeofence(bookingId)) {
            TaskLocationVerificationState.Verified
        } else {
            TaskLocationVerificationState.OutsideGeofence
        }
    }

    val statusText = when (verificationState) {
        TaskLocationVerificationState.Verifying -> "Verifying Location..."
        TaskLocationVerificationState.Verified -> "Location verified"
        TaskLocationVerificationState.OutsideGeofence ->
            "You are outside the work site. Move closer to continue."
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .navigationBarsPadding(),
    ) {
        TaskGpsTopBar(
            title = screenTitle,
            onBackClick = onBackClick,
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
            Image(
                painter = painterResource(R.drawable.ic_booking_map_preview),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )

            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = null,
                tint = L2BColors.Success1,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(bottom = 48.dp)
                    .size(40.dp),
            )

            Surface(
                onClick = { verificationAttempt++ },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(
                        start = L2BDimens.spacingMd,
                        end = L2BDimens.spacingMd,
                        bottom = 148.dp,
                    ),
                shape = RoundedCornerShape(50),
                color = L2BColors.White,
                border = BorderStroke(1.dp, L2BColors.Success1),
                shadowElevation = 2.dp,
            ) {
                Row(
                    modifier = Modifier.padding(
                        horizontal = L2BDimens.spacingMd,
                        vertical = L2BDimens.spacingSm,
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Default.MyLocation,
                        contentDescription = null,
                        tint = L2BColors.Success1,
                        modifier = Modifier.size(L2BDimens.iconSizeSmall),
                    )
                    Text(
                        text = "Use your current location",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral1,
                        modifier = Modifier.padding(start = L2BDimens.spacingXs),
                    )
                }
            }

            TaskGpsBottomSheet(
                statusText = statusText,
                continueEnabled = verificationState == TaskLocationVerificationState.Verified,
                onContinueClick = { onContinueClick(bookingId) },
                modifier = Modifier.align(Alignment.BottomCenter),
            )
        }
    }
}

@Composable
fun OperatorStartTaskGpsLocationScreen(
    bookingId: String,
    onBackClick: () -> Unit,
    onContinueClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OperatorTaskGpsLocationScreen(
        screenTitle = "Start Task GPS Location",
        bookingId = bookingId,
        onBackClick = onBackClick,
        onContinueClick = onContinueClick,
        modifier = modifier,
    )
}

@Composable
fun OperatorEndTaskGpsLocationScreen(
    bookingId: String,
    onBackClick: () -> Unit,
    onContinueClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OperatorTaskGpsLocationScreen(
        screenTitle = "End Task GPS Location",
        bookingId = bookingId,
        onBackClick = onBackClick,
        onContinueClick = onContinueClick,
        modifier = modifier,
    )
}

@Composable
private fun TaskGpsTopBar(
    title: String,
    onBackClick: () -> Unit,
) {
    L2BTopBarLayout(containerColor = L2BColors.White) {
        L2BTopBarBackButton(onClick = onBackClick)
        Text(
            text = title,
            style = L2BTheme.typography.title.copy(fontSize = 20.sp),
            color = L2BColors.Neutral1,
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.topBarBackTitleGap),
        )
    }
}

@Composable
private fun TaskGpsBottomSheet(
    statusText: String,
    continueEnabled: Boolean,
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(
            topStart = L2BDimens.spacingMd,
            topEnd = L2BDimens.spacingMd,
        ),
        color = L2BColors.White,
        shadowElevation = 8.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = L2BDimens.spacingMd,
                    end = L2BDimens.spacingMd,
                    top = L2BDimens.spacingMd,
                    bottom = L2BDimens.spacingLg,
                ),
        ) {
            Text(
                text = statusText,
                style = L2BTheme.typography.body,
                color = L2BColors.Neutral2,
            )
            L2BPrimaryButton(
                text = "Continue",
                onClick = onContinueClick,
                enabled = continueEnabled,
                modifier = Modifier.padding(top = L2BDimens.spacingMd),
            )
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun OperatorEndTaskGpsLocationScreenPreview() {
    AppTheme {
        OperatorEndTaskGpsLocationScreen(
            bookingId = "act-1",
            onBackClick = {},
            onContinueClick = {},
        )
    }
}
