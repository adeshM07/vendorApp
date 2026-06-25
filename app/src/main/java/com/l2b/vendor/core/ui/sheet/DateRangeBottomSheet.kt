package com.l2b.vendor.core.ui.sheet

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.sheet.L2BModalBottomSheet
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

private val reportDateFormatter = DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH)

private enum class DateRangeField {
    Start,
    End,
}

private fun Long.toLocalDate(): LocalDate =
    Instant.ofEpochMilli(this).atZone(ZoneId.systemDefault()).toLocalDate()

private fun LocalDate.toEpochMillis(): Long =
    atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateRangeBottomSheet(
    visible: Boolean,
    onDismiss: () -> Unit,
    onDownload: (startDate: LocalDate, endDate: LocalDate) -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Select Date & time",
    primaryActionLabel: String = "Download",
) {
    var startDate by rememberSaveable { mutableStateOf<LocalDate?>(null) }
    var endDate by rememberSaveable { mutableStateOf<LocalDate?>(null) }
    var activeField by rememberSaveable { mutableStateOf<DateRangeField?>(null) }

    LaunchedEffect(visible) {
        if (!visible) {
            activeField = null
        }
    }

    val canDownload = startDate != null && endDate != null && !startDate!!.isAfter(endDate!!)

    val calendarVisible = activeField != null

    L2BModalBottomSheet(
        visible = visible,
        onDismiss = onDismiss,
        modifier = modifier,
        skipPartiallyExpanded = true,
        showDragHandle = true,
        requestExpanded = calendarVisible,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .animateContentSize(
                    animationSpec = tween(
                        durationMillis = 300,
                        easing = FastOutSlowInEasing,
                    ),
                )
                .navigationBarsPadding()
                .padding(bottom = L2BDimens.spacingMd),
        ) {
            Text(
                text = title,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(
                    horizontal = L2BDimens.screenPadding,
                    vertical = L2BDimens.spacingSm,
                ),
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = L2BDimens.screenPadding),
                horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
            ) {
                DateRangeFieldChip(
                    label = startDate?.format(reportDateFormatter) ?: "Start date",
                    isPlaceholder = startDate == null,
                    selected = activeField == DateRangeField.Start,
                    onClick = {
                        activeField = if (activeField == DateRangeField.Start) {
                            null
                        } else {
                            DateRangeField.Start
                        }
                    },
                    modifier = Modifier.weight(1f),
                )
                DateRangeFieldChip(
                    label = endDate?.format(reportDateFormatter) ?: "End date",
                    isPlaceholder = endDate == null,
                    selected = activeField == DateRangeField.End,
                    onClick = {
                        activeField = if (activeField == DateRangeField.End) {
                            null
                        } else {
                            DateRangeField.End
                        }
                    },
                    modifier = Modifier.weight(1f),
                )
            }
            if (activeField != null) {
                activeField?.let { field ->
                    key(field) {
                        ReportDatePickerSection(
                            initialDateMillis = when (field) {
                                DateRangeField.Start -> startDate?.toEpochMillis()
                                DateRangeField.End -> endDate?.toEpochMillis()
                                    ?: startDate?.toEpochMillis()
                            },
                            onCancel = { activeField = null },
                            onConfirm = { selectedMillis ->
                                selectedMillis?.toLocalDate()?.let { picked ->
                                    when (field) {
                                        DateRangeField.Start -> startDate = picked
                                        DateRangeField.End -> endDate = picked
                                    }
                                }
                                activeField = null
                            },
                            modifier = Modifier.padding(
                                top = L2BDimens.spacingMd,
                                start = L2BDimens.spacingSm,
                                end = L2BDimens.spacingSm,
                            ),
                        )
                    }
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = L2BDimens.screenPadding,
                        end = L2BDimens.screenPadding,
                        top = L2BDimens.spacingMd,
                    ),
                horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
            ) {
                L2BOutlinedButton(
                    text = "Cancel",
                    onClick = onDismiss,
                    contentColor = L2BColors.Primary1,
                    textStyle = L2BTheme.typography.subTitle,
                    modifier = Modifier.weight(1f),
                )
                L2BPrimaryButton(
                    text = primaryActionLabel,
                    onClick = {
                        val start = startDate ?: return@L2BPrimaryButton
                        val end = endDate ?: return@L2BPrimaryButton
                        onDownload(start, end)
                    },
                    enabled = canDownload,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ReportDatePickerSection(
    initialDateMillis: Long?,
    onCancel: () -> Unit,
    onConfirm: (Long?) -> Unit,
    modifier: Modifier = Modifier,
) {
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = initialDateMillis ?: LocalDate.now().toEpochMillis(),
    )
    val datePickerColors = DatePickerDefaults.colors(
        containerColor = L2BColors.White,
        selectedDayContainerColor = L2BColors.Primary1,
        selectedDayContentColor = L2BColors.White,
        todayDateBorderColor = L2BColors.Primary1,
        todayContentColor = L2BColors.Primary1,
        selectedYearContainerColor = L2BColors.Primary1,
        selectedYearContentColor = L2BColors.White,
        currentYearContentColor = L2BColors.Primary1,
    )

    Column(modifier = modifier.fillMaxWidth()) {
        DatePicker(
            state = datePickerState,
            title = null,
            headline = null,
            showModeToggle = false,
            colors = datePickerColors,
            modifier = Modifier.fillMaxWidth(),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = L2BDimens.spacingSm),
            horizontalArrangement = Arrangement.End,
        ) {
            TextButton(onClick = onCancel) {
                Text(
                    text = "Cancel",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Primary1,
                )
            }
            TextButton(
                onClick = { onConfirm(datePickerState.selectedDateMillis) },
            ) {
                Text(
                    text = "OK",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Primary1,
                )
            }
        }
    }
}

@Composable
private fun DateRangeFieldChip(
    label: String,
    isPlaceholder: Boolean,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(L2BDimens.spacingSm)
    Row(
        modifier = modifier
            .height(L2BDimens.inputFieldHeight)
            .clip(shape)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = if (selected) L2BColors.Primary1 else L2BColors.Neutral5,
                shape = shape,
            )
            .background(L2BColors.White)
            .clickable(onClick = onClick)
            .padding(horizontal = L2BDimens.spacingMd),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = label,
            style = L2BTheme.typography.subTitle,
            color = if (isPlaceholder) L2BColors.Neutral4 else L2BColors.Neutral1,
            modifier = Modifier.weight(1f),
        )
        Icon(
            imageVector = Icons.Filled.KeyboardArrowDown,
            contentDescription = null,
            tint = L2BColors.Neutral3,
        )
    }
}
