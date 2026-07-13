package com.l2b.showcase.screens.rental.presentation.screen.earning

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.showcase.foundation.components.button.L2BPrimaryButton
import com.l2b.showcase.foundation.components.card.L2BElevatedListCard
import com.l2b.showcase.foundation.components.input.L2BAmountChipRow
import com.l2b.showcase.foundation.components.input.L2BInputFieldGap
import com.l2b.showcase.foundation.components.input.L2BOutlinedTextField
import com.l2b.showcase.foundation.components.navigation.L2BOrderDetailTopBar
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.foundation.theme.L2BDimens
import com.l2b.showcase.foundation.theme.L2BTheme
import com.l2b.showcase.screens.rental.presentation.state.RentalVendorWithdrawMoneyForm

private object WithdrawMoneyLayout {
    val screenPadding = 16.dp
}

@Composable
fun RentalVendorWithdrawMoneyScreen(
    onBackClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    RentalVendorWithdrawMoneyContent(
        uiState = RentalVendorWithdrawMoneyForm(
                walletUsageNote = "L2B wallet can be used for all your orders and operators salaries.",
                availableBalance = 600_000L,
                quickAmountOptions = listOf("₹500", "₹1000", "₹2000", "₹5000"),
                noteItems = listOf(
                    "Share your team invite code.",
                    "Share your team invite code. invite",
                    "Share your team invite code.",
                    "Share your team invite code.",
                ),
            ),
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onAmountChanged = { _ -> },
        onQuickAmountSelected = { _ -> },
        onWithdrawMoneyClick = {},
    )
}


@Composable
private fun RentalVendorWithdrawMoneyContent(
    uiState: RentalVendorWithdrawMoneyForm,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onAmountChanged: (String) -> Unit,
    onQuickAmountSelected: (String) -> Unit,
    onWithdrawMoneyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BOrderDetailTopBar(
                title = "Withdraw Money",
                onBackClick = onBackClick,
                onHelpClick = onHelpClick,
            )
        },
        bottomBar = {
            L2BPrimaryButton(
                text = "Withdraw Money",
                onClick = onWithdrawMoneyClick,
                enabled = uiState.isSubmitEnabled,
                loading = uiState.isSubmitting,
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(
                        horizontal = WithdrawMoneyLayout.screenPadding,
                        vertical = L2BDimens.spacingMd,
                    ),
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = WithdrawMoneyLayout.screenPadding,
                end = WithdrawMoneyLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingXl,
            ),
        ) {
            item {
                Text(
                    text = uiState.walletUsageNote,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral3,
                )
            }
            item {
                Text(
                    text = "Enter Amount",
                    style = L2BTheme.typography.title.copy(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                    ),
                    color = L2BColors.Neutral1,
                    modifier = Modifier.padding(top = L2BDimens.spacingLg),
                )
            }
            item {
                L2BOutlinedTextField(
                    value = uiState.amount,
                    onValueChange = onAmountChanged,
                    placeholder = "Enter Amount (in ₹)",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.padding(top = L2BDimens.spacingSm),
                )
            }
            item {
                L2BAmountChipRow(
                    amounts = uiState.quickAmountOptions,
                    selectedAmount = uiState.selectedQuickAmount,
                    onAmountSelected = onQuickAmountSelected,
                    modifier = Modifier.padding(top = L2BDimens.spacingMd),
                )
            }
            item {
                WithdrawMoneyNoteCard(
                    noteItems = uiState.noteItems,
                    modifier = Modifier.padding(top = L2BDimens.spacingLg),
                )
            }
        }
    }
}

@Composable
private fun WithdrawMoneyNoteCard(
    noteItems: List<String>,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        Text(
            text = "Note",
            style = L2BTheme.typography.title.copy(
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
            ),
            color = L2BColors.Neutral1,
        )
        noteItems.forEach { item ->
            Text(
                text = "• $item",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = L2BInputFieldGap),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RentalVendorWithdrawMoneyScreenPreview() {
    AppTheme {
        RentalVendorWithdrawMoneyContent(
            uiState = RentalVendorWithdrawMoneyForm(
                walletUsageNote = "L2B wallet can be used for all your orders and operators salaries.",
                availableBalance = 600_000L,
                quickAmountOptions = listOf("₹500", "₹1000", "₹2000", "₹5000"),
                noteItems = listOf(
                    "Share your team invite code.",
                    "Share your team invite code. invite",
                    "Share your team invite code.",
                    "Share your team invite code.",
                ),
            ),
            onBackClick = {},
            onHelpClick = {},
            onAmountChanged = {},
            onQuickAmountSelected = {},
            onWithdrawMoneyClick = {},
            modifier = Modifier.background(L2BColors.White),
        )
    }
}
