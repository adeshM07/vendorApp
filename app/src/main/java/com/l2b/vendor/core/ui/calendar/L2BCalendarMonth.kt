package com.l2b.vendor.core.ui.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

private val weekDays = listOf("S", "M", "T", "W", "T", "F", "S")

enum class ScheduleMarkerStatus {
    Started,
    Upcoming,
    Completed,
}

fun ScheduleMarkerStatus.toColor(): Color = when (this) {
    ScheduleMarkerStatus.Started -> L2BColors.Success1
    ScheduleMarkerStatus.Upcoming -> L2BColors.Primary1
    ScheduleMarkerStatus.Completed -> L2BColors.Danger1
}

data class CalendarDayCell(
    val day: Int,
    val inMonth: Boolean = true,
    val selected: Boolean = false,
    val markers: List<ScheduleMarkerStatus> = emptyList(),
)

fun buildCalendarDayCells(
    month: YearMonth,
    selectedDate: LocalDate,
    dayMarkers: Map<Int, List<ScheduleMarkerStatus>>,
): List<CalendarDayCell> {
    val firstDayOffset = month.atDay(1).dayOfWeek.value % 7
    val daysInMonth = month.lengthOfMonth()
    val leading = List(firstDayOffset) {
        CalendarDayCell(day = 0, inMonth = false)
    }
    val monthDays = (1..daysInMonth).map { day ->
        CalendarDayCell(
            day = day,
            selected = selectedDate.year == month.year &&
                selectedDate.month == month.month &&
                selectedDate.dayOfMonth == day,
            markers = dayMarkers[day].orEmpty(),
        )
    }
    val trailingCount = (7 - (leading.size + monthDays.size) % 7) % 7
    val trailing = List(trailingCount) { CalendarDayCell(day = 0, inMonth = false) }
    return leading + monthDays + trailing
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun L2BScheduleCalendar(
    month: YearMonth,
    days: List<CalendarDayCell>,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onDayClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val monthLabel = month.month.getDisplayName(TextStyle.FULL, Locale.ENGLISH)
    val datePickerColors = DatePickerDefaults.colors(
        selectedDayContainerColor = Color.Transparent,
        selectedDayContentColor = MaterialTheme.colorScheme.onBackground,
        todayDateBorderColor = L2BColors.Neutral4,
        dayContentColor = MaterialTheme.colorScheme.onBackground,
        weekdayContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
    )

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = L2BDimens.spacingSm),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start,
        ) {
            IconButton(onClick = onPreviousMonth) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Previous month",
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
            Text(
                text = monthLabel,
                style = L2BTheme.typography.title,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(horizontal = L2BDimens.spacingMd),
            )
            IconButton(onClick = onNextMonth) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = "Next month",
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            weekDays.forEach { label ->
                Text(
                    text = label,
                    style = L2BTheme.typography.subTitle,
                    color = datePickerColors.weekdayContentColor,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f),
                )
            }
        }
        val rows = days.chunked(7)
        rows.forEach { week ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingXs),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                week.forEach { cell ->
                    ScheduleCalendarDay(
                        cell = cell,
                        colors = datePickerColors,
                        onClick = { if (cell.day > 0) onDayClick(cell.day) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
fun L2BCalendarMonth(
    monthLabel: String,
    days: List<CalendarDayCell>,
    modifier: Modifier = Modifier,
    onDayClick: (Int) -> Unit = {},
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = monthLabel,
            style = L2BTheme.typography.title,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = L2BDimens.spacingMd),
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            weekDays.forEach { label ->
                Text(
                    text = label,
                    style = L2BTheme.typography.subTitle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f),
                )
            }
        }
        val rows = days.chunked(7)
        rows.forEach { week ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingXs),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                week.forEach { cell ->
                    LegacyCalendarDay(
                        cell = cell,
                        onClick = { if (cell.day > 0) onDayClick(cell.day) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ScheduleCalendarDay(
    cell: CalendarDayCell,
    colors: androidx.compose.material3.DatePickerColors,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val showDay = cell.inMonth && cell.day > 0

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(2.dp)
            .clip(RoundedCornerShape(8.dp))
            .then(
                if (cell.selected) {
                    Modifier.border(1.dp, L2BColors.Neutral4, RoundedCornerShape(8.dp))
                } else {
                    Modifier
                },
            )
            .clickable(enabled = showDay, onClick = onClick),
        contentAlignment = Alignment.TopCenter,
    ) {
        if (showDay) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp, bottom = 4.dp),
            ) {
                Text(
                    text = cell.day.toString(),
                    style = L2BTheme.typography.subTitle,
                    color = if (cell.selected) {
                        colors.selectedDayContentColor
                    } else {
                        colors.dayContentColor
                    },
                )
                Spacer(modifier = Modifier.height(4.dp))
                ScheduleDayMarkers(markers = cell.markers)
            }
        }
    }
}

@Composable
private fun ScheduleDayMarkers(markers: List<ScheduleMarkerStatus>) {
    if (markers.isEmpty()) return

    val visibleMarkers = markers.take(3)
    val hasOverflow = markers.size > 3

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        visibleMarkers.forEach { marker ->
            Box(
                modifier = Modifier
                    .width(10.dp)
                    .height(3.dp)
                    .clip(RoundedCornerShape(1.dp))
                    .background(marker.toColor()),
            )
        }
        if (hasOverflow) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(2.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                repeat(3) {
                    Box(
                        modifier = Modifier
                            .size(3.dp)
                            .clip(CircleShape)
                            .background(L2BColors.Primary1),
                    )
                }
            }
        }
    }
}

@Composable
private fun LegacyCalendarDay(
    cell: CalendarDayCell,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val showDay = cell.inMonth && cell.day > 0
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(L2BDimens.spacingXs)
            .clip(RoundedCornerShape(50))
            .then(
                if (cell.selected) {
                    Modifier.background(MaterialTheme.colorScheme.primary)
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
                color = if (cell.selected) {
                    MaterialTheme.colorScheme.onPrimary
                } else {
                    MaterialTheme.colorScheme.onBackground
                },
            )
        }
    }
}
