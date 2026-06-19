package com.l2b.vendor.core.ui.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

private val weekDays = listOf("S", "M", "T", "W", "T", "F", "S")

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
                    style = L2BTheme.typography.subHeading,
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
                    CalendarDay(
                        cell = cell,
                        onClick = { if (cell.day > 0) onDayClick(cell.day) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

data class CalendarDayCell(
    val day: Int,
    val inMonth: Boolean = true,
    val selected: Boolean = false,
)

@Composable
private fun CalendarDay(
    cell: CalendarDayCell,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val showDay = cell.inMonth && cell.day > 0
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(L2BDimens.spacingXs)
            .clip(CircleShape)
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
                style = L2BTheme.typography.subHeading,
                color = if (cell.selected) {
                    MaterialTheme.colorScheme.onPrimary
                } else {
                    MaterialTheme.colorScheme.onBackground
                },
            )
        }
    }
}
