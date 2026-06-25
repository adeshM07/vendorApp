package com.l2b.vendor.core.ui.sheet

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.sheet.L2BModalBottomSheet
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.calendar.CalendarDayCell
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

private val reportDateFormatter = DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH)
private val weekDays = listOf("S", "M", "T", "W", "T", "F", "S")

private enum class DateRangeField {
    Start,
    End,
}

@Composable
fun DateRangeBottomSheet(
    visible: Boolean,
    onDismiss: () -> Unit,
    onDownload: (startDate: LocalDate, endDate: LocalDate) -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Select Date & time",
) {
    var startDate by rememberSaveable { mutableStateOf<LocalDate?>(null) }
    var endDate by rememberSaveable { mutableStateOf<LocalDate?>(null) }
    var activeField by rememberSaveable { mutableStateOf(DateRangeField.Start) }
    var visibleMonth by rememberSaveable { mutableStateOf(YearMonth.now()) }
    var pendingDate by rememberSaveable { mutableStateOf(LocalDate.now()) }

    val canDownload = startDate != null && endDate != null && !startDate!!.isAfter(endDate!!)

    L2BModalBottomSheet(
        visible = visible,
        onDismiss = onDismiss,
        modifier = modifier,
        skipPartiallyExpanded = true,
        showDragHandle = true,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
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
                        activeField = DateRangeField.Start
                        pendingDate = startDate ?: visibleMonth.atDay(1)
                        visibleMonth = YearMonth.from(pendingDate)
                    },
                    modifier = Modifier.weight(1f),
                )
                DateRangeFieldChip(
                    label = endDate?.format(reportDateFormatter) ?: "End date",
                    isPlaceholder = endDate == null,
                    selected = activeField == DateRangeField.End,
                    onClick = {
                        activeField = DateRangeField.End
                        pendingDate = endDate ?: visibleMonth.atDay(1)
                        visibleMonth = YearMonth.from(pendingDate)
                    },
                    modifier = Modifier.weight(1f),
                )
            }
            ReportCalendar(
                month = visibleMonth,
                startDate = startDate,
                endDate = endDate,
                pendingDate = pendingDate,
                onPreviousMonth = { visibleMonth = visibleMonth.minusMonths(1) },
                onNextMonth = { visibleMonth = visibleMonth.plusMonths(1) },
                onDayClick = { day ->
                    val picked = visibleMonth.atDay(day)
                    pendingDate = picked
                    when (activeField) {
                        DateRangeField.Start -> startDate = picked
                        DateRangeField.End -> endDate = picked
                    }
                },
                onCalendarCancel = {
                    pendingDate = when (activeField) {
                        DateRangeField.Start -> startDate ?: visibleMonth.atDay(1)
                        DateRangeField.End -> endDate ?: visibleMonth.atDay(1)
                    }
                },
                onCalendarOk = {
                    when (activeField) {
                        DateRangeField.Start -> startDate = pendingDate
                        DateRangeField.End -> endDate = pendingDate
                    }
                },
                modifier = Modifier.padding(
                    horizontal = L2BDimens.screenPadding,
                    vertical = L2BDimens.spacingMd,
                ),
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = L2BDimens.screenPadding),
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
                    text = "Download",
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

@Composable
private fun ReportCalendar(
    month: YearMonth,
    startDate: LocalDate?,
    endDate: LocalDate?,
    pendingDate: LocalDate,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onDayClick: (Int) -> Unit,
    onCalendarCancel: () -> Unit,
    onCalendarOk: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val days = buildReportCalendarDayCells(
        month = month,
        startDate = startDate,
        endDate = endDate,
        pendingDate = pendingDate,
    )
    val monthLabel = month.month.getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
    val yearLabel = month.year.toString()

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onPreviousMonth) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Previous month",
                    tint = L2BColors.Neutral1,
                )
            }
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                ReportCalendarDropdownLabel(label = monthLabel)
                ReportCalendarDropdownLabel(
                    label = yearLabel,
                    modifier = Modifier.padding(start = L2BDimens.spacingMd),
                )
            }
            IconButton(onClick = onNextMonth) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "Next month",
                    tint = L2BColors.Neutral1,
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingSm),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            weekDays.forEach { label ->
                Text(
                    text = label,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral1,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f),
                )
            }
        }
        days.chunked(7).forEach { week ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingXs),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                week.forEach { cell ->
                    ReportCalendarDay(
                        cell = cell,
                        onClick = { if (cell.day > 0) onDayClick(cell.day) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingSm),
            horizontalArrangement = Arrangement.End,
        ) {
            TextButton(onClick = onCalendarCancel) {
                Text(
                    text = "Cancel",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Primary1,
                )
            }
            TextButton(onClick = onCalendarOk) {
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
private fun ReportCalendarDropdownLabel(
    label: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral1,
        )
        Icon(
            imageVector = Icons.Filled.KeyboardArrowDown,
            contentDescription = null,
            tint = L2BColors.Neutral3,
            modifier = Modifier.padding(start = 2.dp),
        )
    }
}

@Composable
private fun ReportCalendarDay(
    cell: CalendarDayCell,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val showDay = cell.inMonth && cell.day > 0
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(2.dp)
            .clip(CircleShape)
            .then(
                if (cell.selected) {
                    Modifier.background(L2BColors.Primary1)
                } else {
                    Modifier
                },
            )
            .clickable(enabled = showDay, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        if (showDay) {
            Text(
                text = cell.day.toString(),
                style = L2BTheme.typography.subTitle,
                color = when {
                    cell.selected -> L2BColors.White
                    cell.inMonth -> L2BColors.Neutral1
                    else -> L2BColors.Neutral4
                },
            )
        }
    }
}

private fun buildReportCalendarDayCells(
    month: YearMonth,
    startDate: LocalDate?,
    endDate: LocalDate?,
    pendingDate: LocalDate,
): List<CalendarDayCell> {
    val firstDayOffset = month.atDay(1).dayOfWeek.value % 7
    val daysInMonth = month.lengthOfMonth()

    val leading = List(firstDayOffset) {
        CalendarDayCell(day = 0, inMonth = false)
    }
    val monthDays = (1..daysInMonth).map { day ->
        val date = month.atDay(day)
        CalendarDayCell(
            day = day,
            selected = date == pendingDate ||
                date == startDate ||
                date == endDate,
        )
    }
    val trailingCount = (7 - (leading.size + monthDays.size) % 7) % 7
    val trailing = List(trailingCount) { CalendarDayCell(day = 0, inMonth = false) }
    return leading + monthDays + trailing
}
