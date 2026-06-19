package com.l2b.vendor.feature.rental.presentation.state

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.ui.calendar.CalendarDayCell
import com.l2b.vendor.core.ui.calendar.ScheduleMarkerStatus
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

data class RentalVendorScheduleUiState(
    val visibleMonth: YearMonth = YearMonth.of(2026, 1),
    val selectedDate: LocalDate = LocalDate.of(2026, 1, 1),
    val calendarDays: List<CalendarDayCell> = emptyList(),
    val dayMarkers: Map<Int, List<ScheduleMarkerStatus>> = emptyMap(),
    val tasksForSelectedDay: List<ScheduleTask> = emptyList(),
) {
    val yearLabel: String get() = visibleMonth.year.toString()

    val monthLabel: String
        get() = visibleMonth.month.getDisplayName(TextStyle.FULL, Locale.ENGLISH)

    val selectedDayHeader: String
        get() {
            val dayOfWeek = selectedDate.dayOfWeek.getDisplayName(TextStyle.FULL, Locale.ENGLISH)
            val month = selectedDate.month.getDisplayName(TextStyle.FULL, Locale.ENGLISH)
            return "${selectedDate.dayOfMonth} $month, $dayOfWeek"
        }
}

enum class ScheduleTaskStatus {
    Started,
    Active,
    Upcoming,
    Completed,
}

data class ScheduleTask(
    val id: String,
    val title: String,
    val dateRange: String,
    val location: String,
    val dropAddress: String? = null,
    val status: ScheduleTaskStatus,
    val timelineTime: String? = null,
    val timelineLabel: String? = null,
    @DrawableRes val machineImageRes: Int,
) {
    val timelineLabelColor: Color
        get() = when (status) {
            ScheduleTaskStatus.Started -> L2BColors.Success1
            ScheduleTaskStatus.Active -> L2BColors.Primary1
            ScheduleTaskStatus.Upcoming -> L2BColors.Primary2
            ScheduleTaskStatus.Completed -> L2BColors.Danger1
        }
}
