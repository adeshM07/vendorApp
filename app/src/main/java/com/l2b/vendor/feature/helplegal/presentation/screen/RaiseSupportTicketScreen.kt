package com.l2b.vendor.feature.helplegal.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.input.L2BInputFieldGap
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.helplegal.domain.model.SupportTicketConcern
import com.l2b.vendor.feature.helplegal.presentation.state.RaiseSupportTicketUiState
import com.l2b.vendor.feature.helplegal.presentation.viewmodel.RaiseSupportTicketViewModel

private object RaiseTicketLayout {
    val screenPadding = 16.dp
    val sectionTitleBottom = 12.dp
    val descriptionFieldHeight = 120.dp
    val unavailableBannerCorner = 8.dp
}

@Composable
fun RaiseSupportTicketScreen(
    onBackClick: () -> Unit,
    onTicketRaised: () -> Unit = onBackClick,
    modifier: Modifier = Modifier,
    viewModel: RaiseSupportTicketViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    if (uiState.showSuccessDialog) {
        RaiseTicketSuccessDialog(
            onOkClick = {
                viewModel.onDismissSuccessDialog()
                onTicketRaised()
            },
        )
    }

    RaiseSupportTicketContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onConcernExpandedChange = viewModel::onConcernExpandedChange,
        onConcernSelected = viewModel::onConcernSelected,
        onOrderIdChanged = viewModel::onOrderIdChanged,
        onDescriptionChanged = viewModel::onDescriptionChanged,
        onSubmitClick = viewModel::onSubmitClick,
        modifier = modifier,
    )
}

@Composable
private fun RaiseSupportTicketContent(
    uiState: RaiseSupportTicketUiState,
    onBackClick: () -> Unit,
    onConcernExpandedChange: (Boolean) -> Unit,
    onConcernSelected: (SupportTicketConcern) -> Unit,
    onOrderIdChanged: (String) -> Unit,
    onDescriptionChanged: (String) -> Unit,
    onSubmitClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBar(
                title = "Raise Ticket",
                onBackClick = onBackClick,
                containerColor = L2BColors.White,
            )
        },
        bottomBar = {
            L2BPrimaryButton(
                text = "Submit",
                onClick = onSubmitClick,
                enabled = uiState.canSubmit,
                loading = uiState.isSubmitting,
                contentColor = L2BColors.Neutral8,
                modifier = Modifier
                    .padding(
                        horizontal = RaiseTicketLayout.screenPadding,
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
                start = RaiseTicketLayout.screenPadding,
                end = RaiseTicketLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingMd,
            ),
        ) {
            item {
                L2BElevatedListCard {
                    Text(
                        text = "Support",
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                    )
                    Text(
                        text = "Working Hours : 8:00 AM - 8:00 PM",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = L2BDimens.spacingXs),
                    )
                    SupportUnavailableBanner(
                        modifier = Modifier.padding(top = L2BDimens.spacingMd),
                    )
                }
            }
            item {
                L2BElevatedListCard(
                    modifier = Modifier.padding(top = L2BDimens.spacingMd),
                ) {
                    Text(
                        text = "Submit a query",
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                        modifier = Modifier.padding(bottom = RaiseTicketLayout.sectionTitleBottom),
                    )
                    SupportTicketConcernSelector(
                        selectedConcern = uiState.selectedConcern,
                        concerns = uiState.concerns,
                        expanded = uiState.isConcernExpanded,
                        onExpandedChange = onConcernExpandedChange,
                        onConcernSelected = onConcernSelected,
                    )
                    Text(
                        text = "Order ID",
                        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
                        color = L2BColors.Neutral2,
                        modifier = Modifier.padding(top = L2BInputFieldGap),
                    )
                    L2BOutlinedTextField(
                        value = uiState.orderId,
                        onValueChange = onOrderIdChanged,
                        placeholder = "Enter order ID",
                        modifier = Modifier.padding(top = L2BDimens.spacingXs),
                    )
                    Text(
                        text = "Issue description",
                        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
                        color = L2BColors.Neutral2,
                        modifier = Modifier.padding(top = L2BInputFieldGap),
                    )
                    L2BOutlinedTextField(
                        value = uiState.description,
                        onValueChange = onDescriptionChanged,
                        placeholder = "Your description",
                        singleLine = false,
                        modifier = Modifier
                            .padding(top = L2BDimens.spacingXs)
                            .height(RaiseTicketLayout.descriptionFieldHeight),
                    )
                }
            }
        }
    }
}

@Composable
private fun SupportUnavailableBanner(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(RaiseTicketLayout.unavailableBannerCorner))
            .background(L2BColors.Neutral7)
            .padding(horizontal = L2BDimens.spacingMd, vertical = L2BDimens.spacingSm),
    ) {
        Text(
            text = "Support is currently unavailable. please submit your query and we'll get back to you on the next working day",
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RaiseSupportTicketScreenPreview() {
    AppTheme {
        RaiseSupportTicketContent(
            uiState = RaiseSupportTicketUiState(),
            onBackClick = {},
            onConcernExpandedChange = {},
            onConcernSelected = {},
            onOrderIdChanged = {},
            onDescriptionChanged = {},
            onSubmitClick = {},
            modifier = Modifier.background(L2BColors.White),
        )
    }
}
