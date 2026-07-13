package com.l2b.showcase.screens.helplegal.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ConfirmationNumber
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.showcase.foundation.components.card.L2BElevatedListCard
import com.l2b.showcase.foundation.components.navigation.L2BTopBar
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.foundation.theme.L2BDimens
import com.l2b.showcase.foundation.theme.L2BTheme
import com.l2b.showcase.ui.details.L2BDetailRow
import com.l2b.showcase.ui.layout.SectionHeader
import com.l2b.showcase.screens.helplegal.domain.model.SupportTicketHistoryItem
import com.l2b.showcase.screens.helplegal.domain.model.SupportTicketStatus
import com.l2b.showcase.screens.helplegal.presentation.state.TicketHistoryForm

private object TicketHistoryLayout {
    val screenPadding = 16.dp
    val sectionGap = 20.dp
    val cardGap = 12.dp
    val emptyIconCircleSize = 96.dp
    val emptyIconSize = 40.dp
}

@Composable
fun TicketHistoryScreen(
    onBackClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    TicketHistoryContent(
        uiState = TicketHistoryForm(
                recentTickets = listOf(
                    SupportTicketHistoryItem(
                        id = "1",
                        ticketId = "TKT-2451",
                        status = SupportTicketStatus.PENDING,
                        dateLabel = "14-11-2025",
                        orderId = "#PMNMPB121212",
                        topicOfConcern = "Payment & Billing Issues",
                    ),
                ),
                pastTickets = emptyList(),
            ),
        onBackClick = onBackClick,
        onTicketClick = { _ -> },
        onSectionSeeAllClick = { _ -> },
    )
}


@Composable
private fun TicketHistoryContent(
    uiState: TicketHistoryForm,
    onBackClick: () -> Unit,
    onTicketClick: (String) -> Unit,
    onSectionSeeAllClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(L2BColors.White)
            .navigationBarsPadding(),
    ) {
        L2BTopBar(
            title = "Ticket history",
            onBackClick = onBackClick,
            containerColor = L2BColors.White,
        )
        if (uiState.isEmpty) {
            TicketHistoryEmptyState(modifier = Modifier.fillMaxSize())
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = TicketHistoryLayout.screenPadding,
                    end = TicketHistoryLayout.screenPadding,
                    top = L2BDimens.spacingMd,
                    bottom = L2BDimens.spacingXl,
                ),
            ) {
                if (uiState.recentTickets.isNotEmpty()) {
                    item(key = "recent-header") {
                        SectionHeader(
                            title = "Recent tickets",
                            actionLabel = "See all",
                            onActionClick = { onSectionSeeAllClick("recent") },
                        )
                    }
                    items(
                        items = uiState.recentTickets,
                        key = { it.id },
                    ) { ticket ->
                        TicketHistoryCard(
                            ticket = ticket,
                            onClick = { onTicketClick(ticket.id) },
                            modifier = Modifier.padding(top = TicketHistoryLayout.cardGap),
                        )
                    }
                    item(key = "recent-spacer") {
                        Spacer(modifier = Modifier.height(TicketHistoryLayout.sectionGap))
                    }
                }
                if (uiState.pastTickets.isNotEmpty()) {
                    item(key = "past-header") {
                        SectionHeader(
                            title = "Past tickets",
                            actionLabel = "See all",
                            onActionClick = { onSectionSeeAllClick("past") },
                        )
                    }
                    items(
                        items = uiState.pastTickets,
                        key = { it.id },
                    ) { ticket ->
                        TicketHistoryCard(
                            ticket = ticket,
                            onClick = { onTicketClick(ticket.id) },
                            modifier = Modifier.padding(top = TicketHistoryLayout.cardGap),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TicketHistoryEmptyState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(
            modifier = Modifier
                .size(TicketHistoryLayout.emptyIconCircleSize)
                .clip(CircleShape)
                .border(
                    width = 2.dp,
                    color = L2BColors.Primary3,
                    shape = CircleShape,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Outlined.ConfirmationNumber,
                contentDescription = null,
                tint = L2BColors.Primary2,
                modifier = Modifier.size(TicketHistoryLayout.emptyIconSize),
            )
        }
        Text(
            text = "No tickets",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.Normal),
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
    }
}

@Composable
private fun TicketHistoryCard(
    ticket: SupportTicketHistoryItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(
        modifier = modifier,
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = ticket.ticketId,
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
            )
            Text(
                text = ticket.status.label,
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                color = ticket.status.toColor(),
            )
        }
        HorizontalDivider(
            modifier = Modifier.padding(vertical = L2BDimens.spacingSm),
            thickness = L2BDimens.inputFieldBorder,
            color = L2BColors.Neutral5,
        )
        L2BDetailRow(
            label = "Date",
            value = ticket.dateLabel,
        )
        L2BDetailRow(
            label = "Order ID",
            value = ticket.orderId,
            modifier = Modifier.padding(top = L2BDimens.spacingXs),
        )
        L2BDetailRow(
            label = "Topic of Concern",
            value = ticket.topicOfConcern,
            modifier = Modifier.padding(top = L2BDimens.spacingXs),
        )
    }
}

private fun SupportTicketStatus.toColor(): Color = when (this) {
    SupportTicketStatus.PENDING -> L2BColors.Primary1
    SupportTicketStatus.ON_HOLD -> L2BColors.Danger1
    SupportTicketStatus.RESOLVED -> L2BColors.Success1
}

@Preview(showBackground = true, name = "Ticket history list")
@Composable
private fun TicketHistoryScreenPreview() {
    AppTheme {
        TicketHistoryContent(
            uiState = TicketHistoryForm(
                recentTickets = listOf(
                    SupportTicketHistoryItem(
                        id = "1",
                        ticketId = "TKT-2451",
                        status = SupportTicketStatus.PENDING,
                        dateLabel = "14-11-2025",
                        orderId = "#PMNMPB121212",
                        topicOfConcern = "Payment & Billing Issues",
                    ),
                ),
                pastTickets = emptyList(),
            ),
            onBackClick = {},
            onTicketClick = {},
            onSectionSeeAllClick = {},
        )
    }
}

@Preview(showBackground = true, name = "Ticket history empty")
@Composable
private fun TicketHistoryEmptyPreview() {
    AppTheme {
        TicketHistoryContent(
            uiState = TicketHistoryForm(),
            onBackClick = {},
            onTicketClick = {},
            onSectionSeeAllClick = {},
        )
    }
}
