package com.l2b.vendor.feature.rental.presentation.screen.schedule

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BIconButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.ui.calendar.L2BScheduleCalendar
import com.l2b.vendor.core.ui.calendar.buildCalendarDayCells
import com.l2b.vendor.core.ui.calendar.ScheduleMarkerStatus
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorScheduleUiState
import com.l2b.vendor.feature.rental.presentation.state.ScheduleTask
import com.l2b.vendor.feature.rental.presentation.state.ScheduleTaskStatus
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalVendorScheduleViewModel
import androidx.compose.ui.text.TextStyle
import java.time.LocalDate
import java.time.YearMonth

private object ScheduleLayout {
    val screenPadding = 16.dp
    val agendaTopRadius = 16.dp
    val timelineLabelsWidth = 44.dp
    val timelineRailWidth = 16.dp
    val timelineLineWidth = 4.dp
    val timelineDotSize = 12.dp
    val cardPadding = 12.dp
    val machineThumbSize = 40.dp
    val routeDotSize = 10.dp
}

private object ScheduleTypography {
    val cardTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val cardSubtitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val location = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 14.sp,
    )
    val timelineTime = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        lineHeight = 12.sp,
    )
    val timelineLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 14.sp,
    )
}

@Composable
fun RentalVendorScheduleScreen(
    modifier: Modifier = Modifier,
    onBackClick: (() -> Unit)? = null,
    viewModel: RentalVendorScheduleViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorScheduleContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onPreviousMonth = viewModel::onPreviousMonth,
        onNextMonth = viewModel::onNextMonth,
        onDaySelected = viewModel::onDaySelected,
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorScheduleContent(
    uiState: RentalVendorScheduleUiState,
    onBackClick: (() -> Unit)?,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onDaySelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(L2BColors.White),
    ) {
        ScheduleTopBar(
            yearLabel = uiState.yearLabel,
            onBackClick = onBackClick,
        )
        L2BScheduleCalendar(
            month = uiState.visibleMonth,
            days = uiState.calendarDays,
            onPreviousMonth = onPreviousMonth,
            onNextMonth = onNextMonth,
            onDayClick = onDaySelected,
            modifier = Modifier.padding(horizontal = ScheduleLayout.screenPadding),
        )
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(
                topStart = ScheduleLayout.agendaTopRadius,
                topEnd = ScheduleLayout.agendaTopRadius,
            ),
            color = L2BColors.White,
            shadowElevation = 0.dp,
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Text(
                    text = uiState.selectedDayHeader,
                    style = ScheduleTypography.cardTitle,
                    color = L2BColors.Neutral1,
                    modifier = Modifier.padding(
                        start = ScheduleLayout.screenPadding,
                        end = ScheduleLayout.screenPadding,
                        top = ScheduleLayout.screenPadding,
                        bottom = 12.dp,
                    ),
                )
                if (uiState.tasksForSelectedDay.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(ScheduleLayout.screenPadding),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "No bookings scheduled for this day",
                            style = ScheduleTypography.cardSubtitle,
                            color = L2BColors.Neutral3,
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            start = ScheduleLayout.screenPadding,
                            end = ScheduleLayout.screenPadding,
                            bottom = ScheduleLayout.screenPadding,
                        ),
                    ) {
                        item {
                            ScheduleTimelineList(tasks = uiState.tasksForSelectedDay)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ScheduleTopBar(
    yearLabel: String,
    onBackClick: (() -> Unit)?,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(L2BDimens.topBarHeight)
            .padding(horizontal = L2BDimens.spacingSm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (onBackClick != null) {
            L2BIconButton(
                icon = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
                onClick = onBackClick,
                contentDescription = "Back",
            )
        } else {
            Spacer(modifier = Modifier.width(48.dp))
        }
        Text(
            text = "Schedule",
            style = ScheduleTypography.cardTitle.copy(fontSize = 20.sp),
            color = L2BColors.Neutral1,
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingXs),
        )
        Text(
            text = yearLabel,
            style = ScheduleTypography.cardTitle.copy(fontSize = 20.sp),
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(end = L2BDimens.spacingMd),
        )
    }
}

@Composable
private fun ScheduleTimelineList(tasks: List<ScheduleTask>) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        tasks.forEachIndexed { index, task ->
            ScheduleTimelineTaskRow(
                task = task,
                isFirst = index == 0,
            )
        }
    }
}

@Composable
private fun ScheduleTimelineTaskRow(
    task: ScheduleTask,
    isFirst: Boolean,
) {
    val showStartHeader = isFirst && task.status == ScheduleTaskStatus.Started

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.Top,
    ) {
        Column(
            modifier = Modifier.width(ScheduleLayout.timelineLabelsWidth),
            horizontalAlignment = Alignment.Start,
        ) {
            if (showStartHeader && task.timelineTime != null) {
                Text(
                    text = task.timelineTime,
                    style = ScheduleTypography.timelineTime,
                    color = L2BColors.Neutral3,
                    maxLines = 1,
                )
            }
            if (showStartHeader && task.timelineLabel != null) {
                Text(
                    text = task.timelineLabel,
                    style = ScheduleTypography.timelineLabel,
                    color = task.timelineLabelColor,
                    modifier = Modifier.padding(top = 4.dp),
                    maxLines = 1,
                )
            } else if (task.status == ScheduleTaskStatus.Active && task.timelineLabel != null) {
                Text(
                    text = task.timelineLabel,
                    style = ScheduleTypography.timelineLabel,
                    color = L2BColors.Neutral3,
                    maxLines = 1,
                )
            }
        }
        ScheduleTimelineRailSegment(
            task = task,
            showStartDot = showStartHeader,
            modifier = Modifier
                .width(ScheduleLayout.timelineRailWidth)
                .fillMaxHeight()
                .padding(start = 4.dp),
        )
        ScheduleTaskCard(
            task = task,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
        )
    }
}

@Composable
private fun ScheduleTimelineRailSegment(
    task: ScheduleTask,
    showStartDot: Boolean,
    modifier: Modifier = Modifier,
) {
    val lineColor = when (task.status) {
        ScheduleTaskStatus.Active, ScheduleTaskStatus.Started -> L2BColors.Primary1
        else -> L2BColors.Neutral5
    }

    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val x = size.width / 2f
            val lineTop = if (showStartDot) ScheduleLayout.timelineDotSize.toPx() / 2f else 0f
            drawLine(
                color = lineColor,
                start = Offset(x, lineTop),
                end = Offset(x, size.height),
                strokeWidth = ScheduleLayout.timelineLineWidth.toPx(),
                cap = StrokeCap.Round,
            )
        }
        if (showStartDot) {
            Box(
                modifier = Modifier
                    .size(ScheduleLayout.timelineDotSize)
                    .align(Alignment.TopCenter)
                    .clip(CircleShape)
                    .background(L2BColors.Success1),
            )
        }
    }
}

@Composable
private fun ScheduleTaskCard(
    task: ScheduleTask,
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(L2BDimens.inputFieldBorder, L2BColors.Neutral5, cardShape),
        shape = cardShape,
        color = L2BColors.White,
    ) {
        Column(modifier = Modifier.padding(ScheduleLayout.cardPadding)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
            ) {
                ScheduleMachineImage(
                    imageRes = task.machineImageRes,
                    modifier = Modifier.size(ScheduleLayout.machineThumbSize),
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp),
                ) {
                    Text(
                        text = task.title,
                        style = ScheduleTypography.cardTitle,
                        color = L2BColors.Neutral1,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = task.dateRange,
                        style = ScheduleTypography.cardSubtitle,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = 4.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                thickness = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
            )
            if (task.dropAddress != null) {
                ScheduleRouteAddresses(
                    pickup = task.location,
                    drop = task.dropAddress,
                )
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.LocationOn,
                        contentDescription = null,
                        tint = L2BColors.Neutral3,
                        modifier = Modifier.size(20.dp),
                    )
                    Column(modifier = Modifier.padding(start = 8.dp)) {
                        Text(
                            text = "Booking for",
                            style = ScheduleTypography.cardSubtitle,
                            color = L2BColors.Neutral1,
                        )
                        Text(
                            text = task.location,
                            style = ScheduleTypography.location,
                            color = L2BColors.Neutral3,
                            modifier = Modifier.padding(top = 4.dp),
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ScheduleMachineImage(
    @DrawableRes imageRes: Int,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .border(L2BDimens.inputFieldBorder, L2BColors.Neutral5, CircleShape)
            .background(L2BColors.White),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .padding(4.dp),
            contentScale = ContentScale.Fit,
        )
    }
}

@Composable
private fun ScheduleRouteAddresses(
    pickup: String,
    drop: String,
) {
    Row(modifier = Modifier.height(IntrinsicSize.Min)) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 4.dp),
        ) {
            ScheduleRouteDot(color = L2BColors.Danger1)
            ScheduleDottedLine(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 2.dp),
            )
            ScheduleRouteDot(color = L2BColors.Success1)
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp),
        ) {
            Text(
                text = pickup,
                style = ScheduleTypography.location,
                color = L2BColors.Neutral3,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = drop,
                style = ScheduleTypography.location,
                color = L2BColors.Neutral3,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun ScheduleRouteDot(color: Color) {
    Box(
        modifier = Modifier
            .size(ScheduleLayout.routeDotSize)
            .clip(CircleShape)
            .background(L2BColors.White)
            .border(1.5.dp, color, CircleShape),
    )
}

@Composable
private fun ScheduleDottedLine(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.width(2.dp)) {
        drawLine(
            color = L2BColors.Neutral4,
            start = Offset(size.width / 2f, 0f),
            end = Offset(size.width / 2f, size.height),
            strokeWidth = 1.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(3.dp.toPx(), 3.dp.toPx()),
                0f,
            ),
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorScheduleScreenPreview() {
    val month = YearMonth.of(2026, 1)
    val selectedDate = LocalDate.of(2026, 1, 1)
    val markers = mapOf(
        1 to listOf(
            ScheduleMarkerStatus.Started,
            ScheduleMarkerStatus.Upcoming,
            ScheduleMarkerStatus.Upcoming,
            ScheduleMarkerStatus.Upcoming,
        ),
    )

    AppTheme {
        RentalVendorScheduleContent(
            uiState = RentalVendorScheduleUiState(
                visibleMonth = month,
                selectedDate = selectedDate,
                calendarDays = buildCalendarDayCells(month, selectedDate, markers),
                dayMarkers = markers,
                tasksForSelectedDay = listOf(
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
            ),
            onBackClick = {},
            onPreviousMonth = {},
            onNextMonth = {},
            onDaySelected = {},
        )
    }
}
