package com.l2b.vendor.core.ui.dialog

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
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BInputFieldGap
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme

const val DECLINE_BOOKING_OTHER_REASON = "Other"

/** Rental vendor decline reasons (FR-VENDOR-026). */
val DECLINE_BOOKING_REASONS = listOf(
    "Machine not available",
    "Already booked for another job",
    "Location too far",
    "Pricing issue",
    "Maintenance / Breakdown",
    "Operator unavailable",
    "Invalid booking details",
    DECLINE_BOOKING_OTHER_REASON,
)

const val MATERIALS_DECLINE_BOOKING_OTHER_REASON = "Other (Mandatory Comment)"

/** Materials vendor decline reasons. */
val MATERIALS_DECLINE_BOOKING_REASONS = listOf(
    "Insufficient Stock",
    "Product Currently Unavailable",
    "Location too far",
    "Price Updated / Price Mismatch",
    "Unable to Fulfill Within Required Timeline",
    "Order Quantity Exceeds Available Stock",
    "Technical / System Issue",
    MATERIALS_DECLINE_BOOKING_OTHER_REASON,
)

private enum class DeclineBookingDialogStep {
    Reason,
    Success,
}

/**
 * Decline booking reason + success dialogs (UI only).
 * Set [requestId] when the user taps Decline; calls [onDeclineConfirmed] on success Ok.
 */
@Composable
fun DeclineBookingDialogHost(
    requestId: String?,
    onDismiss: () -> Unit,
    onDeclineConfirmed: (requestId: String, reason: String) -> Unit,
    reasons: List<String> = DECLINE_BOOKING_REASONS,
    otherReasonLabel: String = DECLINE_BOOKING_OTHER_REASON,
) {
    var dialogStep by remember(requestId) {
        mutableStateOf(
            if (requestId != null) DeclineBookingDialogStep.Reason else null,
        )
    }
    var pendingReason by remember(requestId) { mutableStateOf<String?>(null) }

    when (dialogStep) {
        DeclineBookingDialogStep.Reason -> {
            DeclineBookingReasonDialog(
                onCancel = onDismiss,
                onDismiss = onDismiss,
                onConfirmDecline = { reason ->
                    pendingReason = reason
                    dialogStep = DeclineBookingDialogStep.Success
                },
                reasons = reasons,
                otherReasonLabel = otherReasonLabel,
            )
        }
        DeclineBookingDialogStep.Success -> {
            DeclineBookingSuccessDialog(
                onOk = {
                    val id = requestId ?: return@DeclineBookingSuccessDialog
                    val reason = pendingReason ?: return@DeclineBookingSuccessDialog
                    onDeclineConfirmed(id, reason)
                    pendingReason = null
                    onDismiss()
                },
            )
        }
        null -> Unit
    }
}

/** Decline reason capture (FR-VENDOR-026). */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeclineBookingReasonDialog(
    onCancel: () -> Unit,
    onConfirmDecline: (reason: String) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    reasons: List<String> = DECLINE_BOOKING_REASONS,
    otherReasonLabel: String = DECLINE_BOOKING_OTHER_REASON,
) {
    var selectedReason by remember { mutableStateOf<String?>(null) }
    var otherExplanation by remember { mutableStateOf("") }
    var dropdownExpanded by remember { mutableStateOf(false) }
    val explanationFocusRequester = remember { FocusRequester() }
    val scrollState = rememberScrollState()
    val chevronRotation by animateFloatAsState(
        targetValue = if (dropdownExpanded) 180f else 0f,
        label = "declineReasonChevron",
    )

    val otherReasonProvided = otherExplanation.trim().isNotEmpty()
    val canConfirmDecline = when (selectedReason) {
        null -> false
        otherReasonLabel -> otherReasonProvided
        else -> true
    }

    LaunchedEffect(selectedReason) {
        if (selectedReason == otherReasonLabel) {
            explanationFocusRequester.requestFocus()
        }
    }

    DeclineBookingDialogShell(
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
                text = "Decline Booking?",
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                modifier = Modifier.fillMaxWidth(),
            )
            Text(
                text = "Please select a reason for declining this booking.",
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
                                if (reason != otherReasonLabel) {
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
                visible = selectedReason == otherReasonLabel,
                enter = expandVertically(),
                exit = shrinkVertically(),
            ) {
                DeclineBookingExplanationField(
                    value = otherExplanation,
                    onValueChange = { otherExplanation = it },
                    focusRequester = explanationFocusRequester,
                    modifier = Modifier.padding(top = L2BInputFieldGap),
                )
            }

            DeclineBookingDialogButtonRow(
                negativeLabel = "Cancel",
                onNegativeClick = onCancel,
                positiveLabel = "Confirm Decline",
                onPositiveClick = {
                    val reason = selectedReason ?: return@DeclineBookingDialogButtonRow
                    if (reason == otherReasonLabel) {
                        val explanation = otherExplanation.trim()
                        if (explanation.isEmpty()) return@DeclineBookingDialogButtonRow
                        onConfirmDecline("$reason: $explanation")
                    } else {
                        onConfirmDecline(reason)
                    }
                },
                positiveEnabled = canConfirmDecline,
                modifier = Modifier.padding(top = L2BDimens.spacingXl),
            )
        }
    }
}

/** Decline success confirmation. */
@Composable
fun DeclineBookingSuccessDialog(
    onOk: () -> Unit,
    modifier: Modifier = Modifier,
) {
    DeclineBookingDialogShell(
        onDismissRequest = onOk,
        dismissOnClickOutside = false,
        modifier = modifier,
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
                text = "Request Declined",
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingLg),
            )
            Text(
                text = "You have successfully declined this booking.",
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
private fun DeclineBookingExplanationField(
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
private fun DeclineBookingDialogButtonRow(
    negativeLabel: String,
    onNegativeClick: () -> Unit,
    positiveLabel: String,
    onPositiveClick: () -> Unit,
    positiveEnabled: Boolean,
    modifier: Modifier = Modifier,
) {
    val dialogButtonTextStyle = L2BTheme.typography.subTitle.copy(
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 16.sp,
    )

    Row(modifier = modifier.fillMaxWidth()) {
        L2BOutlinedButton(
            text = negativeLabel,
            onClick = onNegativeClick,
            modifier = Modifier
                .weight(1f)
                .padding(end = 6.dp),
            contentColor = L2BColors.Neutral1,
            textStyle = dialogButtonTextStyle,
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
            textStyle = dialogButtonTextStyle,
        )
    }
}

@Composable
private fun DeclineBookingDialogShell(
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
private fun DeclineBookingReasonDialogPreview() {
    AppTheme {
        DeclineBookingReasonDialog(
            onCancel = {},
            onConfirmDecline = {},
            onDismiss = {},
        )
    }
}

@Preview
@Composable
private fun DeclineBookingSuccessDialogPreview() {
    AppTheme {
        DeclineBookingSuccessDialog(onOk = {})
    }
}
