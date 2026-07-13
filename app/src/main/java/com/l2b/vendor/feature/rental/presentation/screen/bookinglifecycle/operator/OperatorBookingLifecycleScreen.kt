package com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.operator

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.feature.rental.data.session.OperatorEndTaskSession
import com.l2b.vendor.feature.rental.data.session.OperatorPauseTaskSession
import com.l2b.vendor.feature.rental.data.session.OperatorResumeTaskSession
import com.l2b.vendor.feature.rental.data.session.OperatorStartTaskSession
import com.l2b.vendor.feature.rental.presentation.screen.bookinglifecycle.shared.BookingLifecycleScaffold
import com.l2b.vendor.feature.rental.presentation.screen.endtask.EndTaskSuccessDialog
import com.l2b.vendor.feature.rental.presentation.screen.resumetask.ResumeTaskSuccessDialog
import com.l2b.vendor.feature.rental.presentation.screen.starttask.StartTaskSuccessDialog
import com.l2b.vendor.feature.rental.presentation.viewmodel.OperatorBookingLifecycleViewModel

@Composable
fun OperatorBookingLifecycleScreen(
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit = {},
    onCompletedBookingClick: (String) -> Unit = {},
    onMaterialDeliveryActiveOrderClick: (String) -> Unit = {},
    onStartTaskClick: (String) -> Unit = {},
    onPauseTaskClick: (String) -> Unit = {},
    onResumeTaskClick: (String) -> Unit = {},
    onEndTaskClick: (String) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: OperatorBookingLifecycleViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        fun tryConsumeStartTaskResult() {
            OperatorStartTaskSession.consumeActivation()?.let { (bookingId, showSuccess) ->
                viewModel.onBookingActivated(
                    bookingId = bookingId,
                    showSuccessDialog = showSuccess,
                )
            }
        }

        fun tryConsumePauseTaskResult() {
            OperatorPauseTaskSession.consumePauseCompleted()?.let { bookingId ->
                viewModel.onTaskPauseChanged(bookingId, paused = true)
            }
        }

        fun tryConsumeResumeTaskResult() {
            OperatorResumeTaskSession.consumeResumeCompleted()?.let { (bookingId, showSuccess) ->
                viewModel.onTaskResumed(
                    bookingId = bookingId,
                    showSuccessDialog = showSuccess,
                )
            }
        }

        fun tryConsumeEndTaskResult() {
            OperatorEndTaskSession.consumeCompletion()?.let { (bookingId, showSuccess) ->
                viewModel.onBookingCompleted(
                    bookingId = bookingId,
                    showSuccessDialog = showSuccess,
                )
            }
        }

        tryConsumeStartTaskResult()
        tryConsumePauseTaskResult()
        tryConsumeResumeTaskResult()
        tryConsumeEndTaskResult()

        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                tryConsumeStartTaskResult()
                tryConsumePauseTaskResult()
                tryConsumeResumeTaskResult()
                tryConsumeEndTaskResult()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    BookingLifecycleScaffold(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onTabSelected = viewModel::onTabSelected,
        onCompletedBookingClick = onCompletedBookingClick,
        upcomingCard = { booking ->
            OperatorUpcomingBookingCard(
                booking = booking,
                onStartTaskClick = { onStartTaskClick(booking.id) },
            )
        },
        activeCard = { booking, onViewLogsClick ->
            OperatorActiveBookingCard(
                booking = booking,
                onPauseClick = { onPauseTaskClick(booking.id) },
                onResumeClick = { onResumeTaskClick(booking.id) },
                onEndTaskClick = { onEndTaskClick(booking.id) },
                onViewLogsClick = onViewLogsClick,
                onMaterialDeliveryClick = { onMaterialDeliveryActiveOrderClick(booking.id) },
            )
        },
        modifier = modifier,
    )

    if (uiState.showStartTaskSuccessDialog) {
        StartTaskSuccessDialog(
            onOkClick = viewModel::onStartTaskSuccessAcknowledged,
        )
    }

    if (uiState.showResumeTaskSuccessDialog) {
        ResumeTaskSuccessDialog(
            onOkClick = viewModel::onResumeTaskSuccessAcknowledged,
        )
    }

    if (uiState.showEndTaskSuccessDialog) {
        EndTaskSuccessDialog(
            onOkClick = viewModel::onEndTaskSuccessAcknowledged,
        )
    }
}
