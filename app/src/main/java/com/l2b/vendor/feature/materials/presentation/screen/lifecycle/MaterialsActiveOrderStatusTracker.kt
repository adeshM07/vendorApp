package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDeliveryStep
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import com.l2b.vendor.core.designsystem.theme.L2BSemantic

private data class DeliveryStepVisual(
    val step: MaterialsActiveOrderDeliveryStep,
    val label: String,
    @DrawableRes val iconRes: Int,
)

private val deliverySteps = listOf(
    DeliveryStepVisual(
        step = MaterialsActiveOrderDeliveryStep.Confirmed,
        label = "Confirmed",
        iconRes = R.drawable.ic_order_status_confirmed,
    ),
    DeliveryStepVisual(
        step = MaterialsActiveOrderDeliveryStep.Ready,
        label = "Ready",
        iconRes = R.drawable.ic_order_status_ready,
    ),
    DeliveryStepVisual(
        step = MaterialsActiveOrderDeliveryStep.Dispatched,
        label = "Dispatched",
        iconRes = R.drawable.ic_order_status_dispatched,
    ),
    DeliveryStepVisual(
        step = MaterialsActiveOrderDeliveryStep.InTransit,
        label = "In Transit",
        iconRes = R.drawable.ic_order_status_in_transit,
    ),
    DeliveryStepVisual(
        step = MaterialsActiveOrderDeliveryStep.Delivered,
        label = "Delivered",
        iconRes = R.drawable.ic_order_status_delivered,
    ),
)

private val stepIconShape = RoundedCornerShape(8.dp)
private val stepIconSize = 34.dp

@Composable
fun MaterialsActiveOrderStatusCard(
    currentStep: MaterialsActiveOrderDeliveryStep,
    statusMessage: String,
    modifier: Modifier = Modifier,
    headerTitle: String = "Active Order",
    trailingStatusLabel: String? = null,
    trailingStatusLabelColor: Color = L2BSemantic.danger,
    isTrackEnabled: Boolean = false,
    onTrackClick: () -> Unit = {},
) {
    val currentIndex = deliverySteps.indexOfFirst { it.step == currentStep }.coerceAtLeast(0)

    L2BElevatedListCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = headerTitle,
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                modifier = Modifier.weight(1f),
            )
            when {
                trailingStatusLabel != null -> {
                    Text(
                        text = trailingStatusLabel,
                        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
                        color = trailingStatusLabelColor,
                    )
                }
                isTrackEnabled -> {
                    Text(
                        text = "Track",
                        style = L2BTheme.typography.subTitle.copy(
                            fontWeight = FontWeight.Medium,
                            textDecoration = TextDecoration.Underline,
                        ),
                        color = L2BSemantic.success,
                        modifier = Modifier.clickable(onClick = onTrackClick),
                    )
                }
            }
        }
        Text(
            text = statusMessage,
            style = L2BTheme.typography.subHeading,
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(top = 4.dp),
        )
        MaterialsActiveOrderStatusTracker(
            currentIndex = currentIndex,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd),
        )
    }
}

@Composable
private fun MaterialsActiveOrderStatusTracker(
    currentIndex: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.Top,
    ) {
        deliverySteps.forEachIndexed { index, stepVisual ->
            val isCompleted = index <= currentIndex
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                ) {
                    if (index > 0) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(1.dp)
                                .background(
                                    if (index <= currentIndex) L2BColors.Primary2 else L2BColors.Neutral5,
                                ),
                        )
                    }
                    MaterialsActiveOrderStepIcon(
                        iconRes = stepVisual.iconRes,
                        isCompleted = isCompleted,
                    )
                    if (index < deliverySteps.lastIndex) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(1.dp)
                                .background(
                                    if (index < currentIndex) L2BColors.Primary2 else L2BColors.Neutral5,
                                ),
                        )
                    }
                }
                Text(
                    text = stepVisual.label,
                    style = L2BTheme.typography.subHeading.copy(
                        fontSize = 9.sp,
                        fontWeight = if (isCompleted) FontWeight.Medium else FontWeight.Normal,
                    ),
                    color = if (isCompleted) L2BColors.Neutral1 else L2BColors.Neutral3,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 6.dp),
                )
            }
        }
    }
}

@Composable
private fun MaterialsActiveOrderStepIcon(
    @DrawableRes iconRes: Int,
    isCompleted: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(stepIconSize)
            .clip(stepIconShape)
            .then(
                if (isCompleted) {
                    Modifier.background(L2BColors.Primary5)
                } else {
                    Modifier
                        .background(L2BColors.White)
                        .border(L2BDimens.inputFieldBorder, L2BColors.Neutral5, stepIconShape)
                },
            ),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(iconRes),
            contentDescription = null,
            modifier = Modifier.size(22.dp),
        )
    }
}

@Preview(showBackground = true, widthDp = 411)
@Composable
private fun MaterialsActiveOrderStatusCardPreview() {
    AppTheme {
        MaterialsActiveOrderStatusCard(
            currentStep = MaterialsActiveOrderDeliveryStep.Ready,
            statusMessage = "A delivery partner will be assigned shortly.",
            isTrackEnabled = true,
            modifier = Modifier.padding(16.dp),
        )
    }
}
