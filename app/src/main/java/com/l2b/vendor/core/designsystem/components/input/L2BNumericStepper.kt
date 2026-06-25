package com.l2b.vendor.core.designsystem.components.input

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

private val stepperHeight = 32.dp
private val stepperButtonWidth = 32.dp
private val stepperCornerRadius = 4.dp
private val stepperValueMinWidth = 52.dp
private val stepperIconSize = 16.dp

/**
 * Compact +/- stepper — orange action buttons, white value panel (inventory quantity, etc.).
 */
@Composable
fun L2BNumericStepper(
    value: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    minValue: Int = 0,
) {
    val shape = RoundedCornerShape(stepperCornerRadius)
    val canDecrement = enabled && value > minValue
    val canIncrement = enabled

    Row(
        modifier = modifier
            .height(stepperHeight)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
                shape = shape,
            )
            .clip(shape),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        StepperActionButton(
            icon = Icons.Filled.Remove,
            contentDescription = "Decrease",
            enabled = canDecrement,
            onClick = onDecrement,
            roundStart = true,
        )
        Box(
            modifier = Modifier
                .defaultMinSize(minWidth = stepperValueMinWidth)
                .height(stepperHeight)
                .background(L2BColors.White)
                .padding(horizontal = 8.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = value.toString(),
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                textAlign = TextAlign.Center,
            )
        }
        StepperActionButton(
            icon = Icons.Filled.Add,
            contentDescription = "Increase",
            enabled = canIncrement,
            onClick = onIncrement,
            roundStart = false,
        )
    }
}

@Composable
private fun StepperActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    enabled: Boolean,
    onClick: () -> Unit,
    roundStart: Boolean,
    modifier: Modifier = Modifier,
) {
    val shape = if (roundStart) {
        RoundedCornerShape(
            topStart = stepperCornerRadius,
            bottomStart = stepperCornerRadius,
        )
    } else {
        RoundedCornerShape(
            topEnd = stepperCornerRadius,
            bottomEnd = stepperCornerRadius,
        )
    }

    Box(
        modifier = modifier
            .size(width = stepperButtonWidth, height = stepperHeight)
            .clip(shape)
            .background(if (enabled) L2BColors.Primary2 else L2BColors.Primary4)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = L2BColors.White,
            modifier = Modifier.size(stepperIconSize),
        )
    }
}
