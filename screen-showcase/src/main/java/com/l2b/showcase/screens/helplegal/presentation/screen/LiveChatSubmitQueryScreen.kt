package com.l2b.showcase.screens.helplegal.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.showcase.foundation.components.button.L2BPrimaryButton
import com.l2b.showcase.foundation.components.input.L2BInputFieldGap
import com.l2b.showcase.foundation.components.input.L2BOutlinedTextField
import com.l2b.showcase.foundation.components.navigation.L2BTopBar
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.foundation.theme.L2BDimens
import com.l2b.showcase.foundation.theme.L2BTheme
import com.l2b.showcase.screens.helplegal.domain.model.SupportTicketConcern
import com.l2b.showcase.screens.helplegal.presentation.state.LiveChatSubmitQueryForm

private object LiveChatLayout {
    val screenPadding = 16.dp
    val sectionTitleBottom = 12.dp
}

@Composable
fun LiveChatSubmitQueryScreen(
    onBackClick: () -> Unit = {},
    onChatStarted: () -> Unit = onBackClick,
    modifier: Modifier = Modifier
) {
    LiveChatSubmitQueryContent(
        uiState = LiveChatSubmitQueryForm(
                selectedConcern = SupportTicketConcern.PAYMENT_BILLING,
                orderId = "#PM47247842324",
            ),
        onBackClick = onBackClick,
        onConcernExpandedChange = { _ -> },
        onConcernSelected = { _ -> },
        onOrderIdChanged = { _ -> },
        onChatNowClick = {},
    )
}


@Composable
private fun LiveChatSubmitQueryContent(
    uiState: LiveChatSubmitQueryForm,
    onBackClick: () -> Unit,
    onConcernExpandedChange: (Boolean) -> Unit,
    onConcernSelected: (SupportTicketConcern) -> Unit,
    onOrderIdChanged: (String) -> Unit,
    onChatNowClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBar(
                title = "Live Chat",
                onBackClick = onBackClick,
                containerColor = L2BColors.White,
            )
        },
        bottomBar = {
            L2BPrimaryButton(
                text = "Chat now",
                onClick = onChatNowClick,
                enabled = uiState.canChatNow,
                loading = uiState.isStartingChat,
                contentColor = L2BColors.Neutral1,
                containerColor = L2BColors.Primary2,
                modifier = Modifier
                    .padding(
                        horizontal = LiveChatLayout.screenPadding,
                        vertical = L2BDimens.spacingMd,
                    )
                    .navigationBarsPadding(),
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = LiveChatLayout.screenPadding,
                end = LiveChatLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingMd,
            ),
        ) {
            item {
                Text(
                    text = "Submit a query",
                    style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                    modifier = Modifier.padding(bottom = LiveChatLayout.sectionTitleBottom),
                )
                SupportTicketConcernSelector(
                    selectedConcern = uiState.selectedConcern,
                    concerns = uiState.concerns,
                    expanded = uiState.isConcernExpanded,
                    onExpandedChange = onConcernExpandedChange,
                    onConcernSelected = onConcernSelected,
                    showFieldLabel = false,
                )
                L2BOutlinedTextField(
                    value = uiState.orderId,
                    onValueChange = onOrderIdChanged,
                    placeholder = "Enter order ID",
                    modifier = Modifier.padding(top = L2BInputFieldGap),
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LiveChatSubmitQueryScreenPreview() {
    AppTheme {
        LiveChatSubmitQueryContent(
            uiState = LiveChatSubmitQueryForm(
                selectedConcern = SupportTicketConcern.PAYMENT_BILLING,
                orderId = "#PM47247842324",
            ),
            onBackClick = {},
            onConcernExpandedChange = {},
            onConcernSelected = {},
            onOrderIdChanged = {},
            onChatNowClick = {},
            modifier = Modifier.background(L2BColors.White),
        )
    }
}
