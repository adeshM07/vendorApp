package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.app.R
import com.l2b.vendor.core.ui.calendar.ScheduleMarkerStatus
import com.l2b.vendor.core.ui.calendar.buildCalendarDayCells
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorScheduleUiState
import com.l2b.vendor.feature.rental.presentation.state.ScheduleTask
import com.l2b.vendor.feature.rental.presentation.state.ScheduleTaskStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate
import java.time.YearMonth
import javax.inject.Inject

@HiltViewModel
class RentalVendorScheduleViewModel @Inject constructor() : ViewModel() {

    private val dayMarkers = mockDayMarkers()
    private val tasksByDate = mockTasksByDate()

    private val _uiState = MutableStateFlow(buildState())
    val uiState: StateFlow<RentalVendorScheduleUiState> = _uiState.asStateFlow()

    fun onPreviousMonth() {
        _uiState.update { state ->
            val month = state.visibleMonth.minusMonths(1)
            state.copy(
                visibleMonth = month,
                calendarDays = buildCalendarDayCells(month, state.selectedDate, dayMarkers),
            )
        }
    }

    fun onNextMonth() {
        _uiState.update { state ->
            val month = state.visibleMonth.plusMonths(1)
            state.copy(
                visibleMonth = month,
                calendarDays = buildCalendarDayCells(month, state.selectedDate, dayMarkers),
            )
        }
    }

    fun onDaySelected(day: Int) {
        _uiState.update { state ->
            val selectedDate = state.visibleMonth.atDay(day)
            state.copy(
                selectedDate = selectedDate,
                calendarDays = buildCalendarDayCells(state.visibleMonth, selectedDate, dayMarkers),
                tasksForSelectedDay = tasksByDate[selectedDate].orEmpty(),
            )
        }
    }

    private fun buildState(): RentalVendorScheduleUiState {
        val month = YearMonth.of(2026, 1)
        val selectedDate = LocalDate.of(2026, 1, 1)
        return RentalVendorScheduleUiState(
            visibleMonth = month,
            selectedDate = selectedDate,
            calendarDays = buildCalendarDayCells(month, selectedDate, dayMarkers),
            dayMarkers = dayMarkers,
            tasksForSelectedDay = tasksByDate[selectedDate].orEmpty(),
        )
    }

    private fun mockDayMarkers(): Map<Int, List<ScheduleMarkerStatus>> = mapOf(
        1 to listOf(
            ScheduleMarkerStatus.Started,
            ScheduleMarkerStatus.Upcoming,
            ScheduleMarkerStatus.Upcoming,
            ScheduleMarkerStatus.Upcoming,
        ),
        2 to listOf(ScheduleMarkerStatus.Upcoming, ScheduleMarkerStatus.Upcoming),
        3 to listOf(ScheduleMarkerStatus.Upcoming, ScheduleMarkerStatus.Upcoming),
        4 to listOf(ScheduleMarkerStatus.Upcoming),
        5 to listOf(ScheduleMarkerStatus.Completed),
        12 to listOf(ScheduleMarkerStatus.Upcoming),
        17 to listOf(ScheduleMarkerStatus.Upcoming),
        20 to listOf(
            ScheduleMarkerStatus.Upcoming,
            ScheduleMarkerStatus.Upcoming,
            ScheduleMarkerStatus.Upcoming,
        ),
    )

    private fun mockTasksByDate(): Map<LocalDate, List<ScheduleTask>> = mapOf(
        LocalDate.of(2026, 1, 1) to listOf(
            ScheduleTask(
                id = "1",
                title = "BullDozer · Dozer · Small",
                dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND",
                status = ScheduleTaskStatus.Started,
                timelineTime = "1:00 am",
                timelineLabel = "Start Task",
                machineImageRes = R.drawable.ic_upcoming_machine_bulldozer,
            ),
            ScheduleTask(
                id = "2",
                title = "Tipper · 6 wheel",
                dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                location = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND",
                dropAddress = "9th Cross Road MG, Secunderabad 500094, TS IND",
                status = ScheduleTaskStatus.Active,
                timelineLabel = "Active",
                machineImageRes = R.drawable.ic_fleet_machine_loader,
            ),
        ),
    )
}
