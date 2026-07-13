package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.zIndex
import com.l2b.vendor.core.designsystem.components.input.L2BInputFieldGap
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme

const val MATERIALS_CANCEL_ORDER_OTHER_REASON = "Other"

val MATERIALS_CANCEL_ORDER_REASONS = listOf(
    "Change of plans",
    "Accepted by mistake",
    "Found a better alternative",
    "Service no longer required",
    "Scheduling conflict",
    "Price concern",
    "Location issue",
    MATERIALS_CANCEL_ORDER_OTHER_REASON,
)

private enum class MaterialsCancelOrderDialogStep {
    Confirm,
    Reason,
    Success,
}

/**
 * Active-order footer + cancel confirmation / reason / success dialogs (UI only).
 * Calls [onCancelConfirmed] with the final reason when the user taps Ok on success.
 */
@Composable
fun MaterialsActiveOrderCancellationSection(
    orderId: String,
    onCancelConfirmed: (reason: String) -> Unit,
    modifier: Modifier = Modifier,
    totalSeconds: Int = MATERIALS_ACTIVE_ORDER_CANCELLATION_WINDOW_SECONDS,
    windowStartedAtEpochMs: Long? = null,
    onReadyForPickupClick: () -> Unit = {},
    onContactSupportClick: () -> Unit = {},
    deliveryRequestSent: Boolean = false,
    orderDispatched: Boolean = false,
    onDispatchOrderClick: () -> Unit = {},
) {
    var dialogStep by remember(orderId) { mutableStateOf<MaterialsCancelOrderDialogStep?>(null) }
    var pendingCancelReason by remember(orderId) { mutableStateOf<String?>(null) }
    var cancellationDismissed by remember(orderId) { mutableStateOf(false) }

    val remainingSeconds = rememberMaterialsActiveOrderCancellationRemainingSeconds(
        orderId = orderId,
        windowStartedAtEpochMs = windowStartedAtEpochMs,
        totalSeconds = totalSeconds,
    )

    when {
        deliveryRequestSent && !orderDispatched -> {
            MaterialsActiveOrderDispatchFooter(
                onDispatchOrderClick = onDispatchOrderClick,
                onContactSupportClick = onContactSupportClick,
                modifier = modifier,
            )
        }
        !cancellationDismissed -> {
            if (remainingSeconds > 0) {
                MaterialsActiveOrderCancellationBar(
                    remainingSeconds = remainingSeconds,
                    onCancelOrderClick = { dialogStep = MaterialsCancelOrderDialogStep.Confirm },
                    modifier = modifier,
                )
            } else {
                MaterialsActiveOrderReadyForPickupFooter(
                    onReadyForPickupClick = onReadyForPickupClick,
                    onContactSupportClick = onContactSupportClick,
                    modifier = modifier,
                )
            }
        }
    }

    when (dialogStep) {
        MaterialsCancelOrderDialogStep.Confirm -> {
            MaterialsCancelOrderConfirmDialog(
                onKeepOrder = { dialogStep = null },
                onProceedToReason = { dialogStep = MaterialsCancelOrderDialogStep.Reason },
                onDismiss = { dialogStep = null },
            )
        }
        MaterialsCancelOrderDialogStep.Reason -> {
            MaterialsCancelOrderReasonDialog(
                onKeepOrder = { dialogStep = null },
                onDismiss = { dialogStep = null },
                onCancelOrder = { reason ->
                    pendingCancelReason = reason
                    dialogStep = MaterialsCancelOrderDialogStep.Success
                },
            )
        }
        MaterialsCancelOrderDialogStep.Success -> {
            MaterialsCancelOrderSuccessDialog(
                onOk = {
                    cancellationDismissed = true
                    pendingCancelReason?.let(onCancelConfirmed)
                    pendingCancelReason = null
                    dialogStep = null
                },
            )
        }
        null -> Unit
    }
}

/** Step 1 — confirm cancellation. */
@Composable
fun MaterialsCancelOrderConfirmDialog(
    onKeepOrder: () -> Unit,
    onProceedToReason: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    MaterialsCancelOrderDialogShell(
        onDismissRequest = onDismiss,
        modifier = modifier,
    ) {
        Text(
            text = "Cancel Order?",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )
        Text(
            text = "Are you sure you want to cancel this booking? " +
                "Cancellation charges may apply as per policy.",
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd),
        )
        MaterialsCancelOrderDialogButtonRow(
            negativeLabel = "Keep Order",
            onNegativeClick = onKeepOrder,
            positiveLabel = "Cancel Order",
            onPositiveClick = onProceedToReason,
            positiveEnabled = true,
            modifier = Modifier.padding(top = L2BDimens.spacingXl),
        )
    }
}

/** Step 2 — select cancellation reason (with explanation when Other). */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaterialsCancelOrderReasonDialog(
    onKeepOrder: () -> Unit,
    onCancelOrder: (reason: String) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    reasons: List<String> = MATERIALS_CANCEL_ORDER_REASONS,
) {
    var selectedReason by remember { mutableStateOf<String?>(null) }
    var otherExplanation by remember { mutableStateOf("") }
    var dropdownExpanded by remember { mutableStateOf(false) }
    val explanationFocusRequester = remember { FocusRequester() }
    val scrollState = rememberScrollState()
    val chevronRotation by animateFloatAsState(
        targetValue = if (dropdownExpanded) 180f else 0f,
        label = "cancelReasonChevron",
    )

    val otherReasonProvided = otherExplanation.trim().isNotEmpty()
    val canCancel = when (selectedReason) {
        null -> false
        MATERIALS_CANCEL_ORDER_OTHER_REASON -> otherReasonProvided
        else -> true
    }

    LaunchedEffect(selectedReason) {
        if (selectedReason == MATERIALS_CANCEL_ORDER_OTHER_REASON) {
            explanationFocusRequester.requestFocus()
        }
    }

    MaterialsCancelOrderDialogShell(
        onDismissRequest = onDismiss,
        dismissOnClickOutside = false,
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 480.dp)
                .verticalScroll(scrollState),
        ) {
        Text(
            text = "Why are you cancelling?",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
            modifier = Modifier.fillMaxWidth(),
        )
        Text(
            text = "Please select a reason for Cancel this booking.",
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingSm),
        )

        ExposedDropdownMenuBox(
            expanded = dropdownExpanded,
            onExpandedChange = { dropdownExpanded = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingLg)
                .zIndex(1f),
        ) {
            Row(
                modifier = Modifier
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable, enabled = true)
                    .fillMaxWidth()
                    .height(L2BDimens.inputFieldHeight)
                    .clip(L2BShapes.inputField)
                    .border(
                        width = L2BDimens.inputFieldBorder,
                        color = L2BColors.Neutral5,
                        shape = L2BShapes.inputField,
                    )
                    .background(L2BColors.White)
                    .padding(horizontal = L2BDimens.inputFieldPadding),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = selectedReason ?: "Select a reason",
                    style = L2BTheme.typography.subTitle,
                    color = if (selectedReason == null) L2BColors.Neutral4 else L2BColors.Neutral1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = L2BColors.Neutral3,
                    modifier = Modifier
                        .size(L2BDimens.iconSizeSmall)
                        .rotate(chevronRotation),
                )
            }
            ExposedDropdownMenu(
                expanded = dropdownExpanded,
                onDismissRequest = { dropdownExpanded = false },
                modifier = Modifier.offset(y = 4.dp),
                containerColor = L2BColors.White,
                tonalElevation = 0.dp,
            ) {
                reasons.forEach { reason ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = reason,
                                style = L2BTheme.typography.subTitle,
                                color = if (selectedReason == reason) {
                                    L2BColors.Neutral1
                                } else {
                                    L2BColors.Neutral3
                                },
                                fontWeight = if (selectedReason == reason) {
                                    FontWeight.SemiBold
                                } else {
                                    FontWeight.Normal
                                },
                            )
                        },
                        onClick = {
                            selectedReason = reason
                            if (reason != MATERIALS_CANCEL_ORDER_OTHER_REASON) {
                                otherExplanation = ""
                            }
                            dropdownExpanded = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                    )
                }
            }
        }

        AnimatedVisibility(
            visible = selectedReason == MATERIALS_CANCEL_ORDER_OTHER_REASON,
            enter = expandVertically(),
            exit = shrinkVertically(),
        ) {
            MaterialsCancelOrderExplanationField(
                value = otherExplanation,
                onValueChange = { otherExplanation = it },
                focusRequester = explanationFocusRequester,
                modifier = Modifier.padding(top = L2BInputFieldGap),
            )
        }

        MaterialsCancelOrderDialogButtonRow(
            negativeLabel = "Keep Order",
            onNegativeClick = onKeepOrder,
            positiveLabel = "Cancel Order",
            onPositiveClick = {
                val reason = selectedReason ?: return@MaterialsCancelOrderDialogButtonRow
                if (reason == MATERIALS_CANCEL_ORDER_OTHER_REASON) {
                    val explanation = otherExplanation.trim()
                    if (explanation.isEmpty()) return@MaterialsCancelOrderDialogButtonRow
                    onCancelOrder("$reason: $explanation")
                } else {
                    onCancelOrder(reason)
                }
            },
            positiveEnabled = canCancel,
            modifier = Modifier.padding(top = L2BDimens.spacingXl),
        )
        }
    }
}

/** Step 3 — cancellation success. */
@Composable
fun MaterialsCancelOrderSuccessDialog(
    onOk: () -> Unit,
    modifier: Modifier = Modifier,
) {
    MaterialsCancelOrderDialogShell(
        onDismissRequest = onOk,
        modifier = modifier,
        dismissOnClickOutside = false,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(L2BColors.Success1, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = null,
                    tint = L2BColors.White,
                    modifier = Modifier.size(36.dp),
                )
            }
            Text(
                text = "Order Cancelled",
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingLg),
            )
            Text(
                text = "Your booking has been cancelled successfully. " +
                    "Refund will be processed within 7-10 business days.",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingSm),
            )
            L2BPrimaryButton(
                text = "Ok",
                onClick = onOk,
                containerColor = L2BColors.Primary2,
                contentColor = L2BColors.Neutral2,
                modifier = Modifier.padding(top = L2BDimens.spacingXl),
            )
        }
    }
}

@Composable
private fun MaterialsCancelOrderExplanationField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    focusRequester: FocusRequester = remember { FocusRequester() },
) {
    val textStyle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = L2BColors.Neutral1,
    )
    val placeholderStyle = textStyle.copy(color = L2BColors.Neutral4)

    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        textStyle = textStyle,
        cursorBrush = SolidColor(L2BColors.Primary1),
        singleLine = false,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 120.dp)
            .focusRequester(focusRequester)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
                shape = L2BShapes.inputField,
            )
            .background(L2BColors.White, L2BShapes.inputField)
            .padding(L2BDimens.inputFieldPadding),
        decorationBox = { innerTextField ->
            Box(modifier = Modifier.fillMaxWidth()) {
                if (value.isEmpty()) {
                    Text(
                        text = "Please explain the reason",
                        style = placeholderStyle,
                    )
                }
                innerTextField()
            }
        },
    )
}

@Composable
private fun MaterialsCancelOrderDialogButtonRow(
    negativeLabel: String,
    onNegativeClick: () -> Unit,
    positiveLabel: String,
    onPositiveClick: () -> Unit,
    positiveEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier.fillMaxWidth()) {
        L2BOutlinedButton(
            text = negativeLabel,
            onClick = onNegativeClick,
            modifier = Modifier
                .weight(1f)
                .padding(end = 6.dp),
            contentColor = L2BColors.Neutral1,
            textStyle = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
        )
        L2BPrimaryButton(
            text = positiveLabel,
            onClick = onPositiveClick,
            enabled = positiveEnabled,
            modifier = Modifier
                .weight(1f)
                .padding(start = 6.dp),
            fillWidth = false,
            containerColor = if (positiveEnabled) L2BColors.Primary2 else L2BColors.Neutral5,
            contentColor = if (positiveEnabled) L2BColors.Neutral1 else L2BColors.Neutral4,
        )
    }
}

@Composable
private fun MaterialsCancelOrderDialogShell(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    dismissOnClickOutside: Boolean = true,
    content: @Composable () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = dismissOnClickOutside,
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
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 24.dp),
                ) {
                    content()
                }
            }
        }
    }
}

@Preview
@Composable
private fun MaterialsCancelOrderConfirmDialogPreview() {
    AppTheme {
        MaterialsCancelOrderConfirmDialog(
            onKeepOrder = {},
            onProceedToReason = {},
            onDismiss = {},
        )
    }
}

@Preview
@Composable
private fun MaterialsCancelOrderReasonDialogPreview() {
    AppTheme {
        MaterialsCancelOrderReasonDialog(
            onKeepOrder = {},
            onCancelOrder = {},
            onDismiss = {},
        )
    }
}

@Preview
@Composable
private fun MaterialsCancelOrderSuccessDialogPreview() {
    AppTheme {
        MaterialsCancelOrderSuccessDialog(onOk = {})
    }
}
