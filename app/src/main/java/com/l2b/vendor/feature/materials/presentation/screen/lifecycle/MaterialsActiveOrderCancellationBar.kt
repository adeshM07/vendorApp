package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import kotlinx.coroutines.delay

/** Vendor may cancel an active order only within this window after acceptance. */
// TODO(testing): restore to `5 * 60` before release.
const val MATERIALS_ACTIVE_ORDER_CANCELLATION_WINDOW_SECONDS = 5

@Composable
fun rememberMaterialsActiveOrderCancellationRemainingSeconds(
    orderId: String,
    windowStartedAtEpochMs: Long?,
    totalSeconds: Int = MATERIALS_ACTIVE_ORDER_CANCELLATION_WINDOW_SECONDS,
): Int {
    fun computeRemaining(nowEpochMs: Long = System.currentTimeMillis()): Int {
        return if (windowStartedAtEpochMs != null) {
            val elapsed = ((nowEpochMs - windowStartedAtEpochMs) / 1_000L).toInt()
            (totalSeconds - elapsed).coerceAtLeast(0)
        } else {
            totalSeconds
        }
    }

    var remainingSeconds by remember(orderId, windowStartedAtEpochMs, totalSeconds) {
        mutableIntStateOf(computeRemaining())
    }

    LaunchedEffect(orderId, windowStartedAtEpochMs, totalSeconds) {
        remainingSeconds = computeRemaining()
        while (remainingSeconds > 0) {
            delay(1_000L)
            remainingSeconds = computeRemaining()
        }
    }

    return remainingSeconds
}

/**
 * Cancellation footer shown while the vendor may still cancel the order.
 */
@Composable
fun MaterialsActiveOrderCancellationBar(
    remainingSeconds: Int,
    onCancelOrderClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (remainingSeconds <= 0) return

    val timerLabel = formatCancellationTimer(remainingSeconds)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(L2BColors.White)
            .navigationBarsPadding()
            .padding(
                horizontal = L2BDimens.screenPadding,
                vertical = L2BDimens.spacingMd,
            ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Cancellation Window",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral2,
            )
            Text(
                text = timerLabel,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
            )
        }

        Surface(
            onClick = onCancelOrderClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd)
                .height(L2BDimens.buttonHeight),
            shape = L2BShapes.button,
            color = L2BColors.White,
            border = BorderStroke(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Primary2,
            ),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "Cancel Order",
                    style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                )
            }
        }
    }
}

/**
 * Post-delivery-request footer — Dispatch Order action plus support notice.
 */
@Composable
fun MaterialsActiveOrderDispatchFooter(
    onDispatchOrderClick: () -> Unit,
    onContactSupportClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(L2BColors.White)
            .navigationBarsPadding()
            .padding(
                horizontal = L2BDimens.screenPadding,
                vertical = L2BDimens.spacingMd,
            ),
        verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
    ) {
        Surface(
            onClick = onDispatchOrderClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(L2BDimens.buttonHeight),
            shape = L2BShapes.button,
            color = L2BColors.White,
            border = BorderStroke(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Primary2,
            ),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "Dispatch Order",
                    style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                )
            }
        }

        MaterialsActiveOrderCancellationExpiredNotice(
            onContactSupportClick = onContactSupportClick,
        )
    }
}

/**
 * Post-cancellation-window footer — Ready for Pickup action plus support notice.
 */
@Composable
fun MaterialsActiveOrderReadyForPickupFooter(
    onReadyForPickupClick: () -> Unit,
    onContactSupportClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(L2BColors.White)
            .navigationBarsPadding()
            .padding(
                horizontal = L2BDimens.screenPadding,
                vertical = L2BDimens.spacingMd,
            ),
        verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
    ) {
        Surface(
            onClick = onReadyForPickupClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(L2BDimens.buttonHeight),
            shape = L2BShapes.button,
            color = L2BColors.White,
            border = BorderStroke(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Primary2,
            ),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "Ready for Pickup",
                    style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                )
            }
        }

        MaterialsActiveOrderCancellationExpiredNotice(
            onContactSupportClick = onContactSupportClick,
        )
    }
}

@Composable
private fun MaterialsActiveOrderCancellationExpiredNotice(
    onContactSupportClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val noticeShape = RoundedCornerShape(L2BDimens.spacingSm)

    Surface(
        onClick = onContactSupportClick,
        modifier = modifier.fillMaxWidth(),
        shape = noticeShape,
        color = L2BColors.Primary5,
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = L2BDimens.spacingMd,
                vertical = L2BDimens.spacingSm,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(L2BColors.Primary2),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "i",
                    style = L2BTheme.typography.subHeading.copy(fontWeight = FontWeight.Bold),
                    color = L2BColors.White,
                )
            }
            Text(
                text = "Cancellation is no longer available. Need help? Contact Support.",
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral2,
                modifier = Modifier.padding(start = L2BDimens.spacingSm),
            )
        }
    }
}

private fun formatCancellationTimer(remainingSeconds: Int): String {
    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    return "%02d:%02d Remaining".format(minutes, seconds)
}

@Preview(showBackground = true, widthDp = 411)
@Composable
private fun MaterialsActiveOrderCancellationBarPreview() {
    AppTheme {
        MaterialsActiveOrderCancellationBar(
            remainingSeconds = 299,
            onCancelOrderClick = {},
        )
    }
}

@Preview(showBackground = true, widthDp = 411)
@Composable
private fun MaterialsActiveOrderReadyForPickupFooterPreview() {
    AppTheme {
        MaterialsActiveOrderReadyForPickupFooter(
            onReadyForPickupClick = {},
            onContactSupportClick = {},
        )
    }
}

@Preview(showBackground = true, widthDp = 411)
@Composable
private fun MaterialsActiveOrderDispatchFooterPreview() {
    AppTheme {
        MaterialsActiveOrderDispatchFooter(
            onDispatchOrderClick = {},
            onContactSupportClick = {},
        )
    }
}
