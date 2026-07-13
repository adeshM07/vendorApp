package com.l2b.showcase.screens.rental.presentation.screen.earning

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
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
import com.l2b.showcase.foundation.theme.L2BShapes
import com.l2b.showcase.foundation.theme.L2BTheme
import com.l2b.showcase.screens.rental.presentation.state.RentalVendorTransferMoneyForm
import com.l2b.showcase.screens.rental.presentation.state.TransferTeamMember

private object TransferMoneyLayout {
    val screenPadding = 16.dp
}

@Composable
fun RentalVendorTransferMoneyScreen(
    onBackClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    RentalVendorTransferMoneyContent(
        uiState = RentalVendorTransferMoneyForm(
                walletUsageNote = "L2B wallet can be used for all your orders and operators salaries.",
                availableBalance = 600_000L,
                teamMembers = listOf(
                    TransferTeamMember(id = "tm-1", displayName = "Samadhan"),
                    TransferTeamMember(id = "tm-2", displayName = "Adesh klk"),
                    TransferTeamMember(id = "tm-3", displayName = "Shruti Sheel"),
                ),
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
        onTeamMemberSelected = { _ -> },
        onAmountChanged = { _ -> },
        onQuickAmountSelected = { _ -> },
        onTransferMoneyClick = {},
    )
}


@Composable
private fun RentalVendorTransferMoneyContent(
    uiState: RentalVendorTransferMoneyForm,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onTeamMemberSelected: (String) -> Unit,
    onAmountChanged: (String) -> Unit,
    onQuickAmountSelected: (String) -> Unit,
    onTransferMoneyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BOrderDetailTopBar(
                title = "Transfer Money",
                onBackClick = onBackClick,
                onHelpClick = onHelpClick,
            )
        },
        bottomBar = {
            L2BPrimaryButton(
                text = "Transfer Money",
                onClick = onTransferMoneyClick,
                enabled = uiState.isSubmitEnabled,
                loading = uiState.isSubmitting,
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(
                        horizontal = TransferMoneyLayout.screenPadding,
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
                start = TransferMoneyLayout.screenPadding,
                end = TransferMoneyLayout.screenPadding,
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
                    text = "Transfer to",
                    style = L2BTheme.typography.title.copy(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                    ),
                    color = L2BColors.Neutral1,
                    modifier = Modifier.padding(top = L2BDimens.spacingLg),
                )
            }
            item {
                TransferTeamMemberDropdown(
                    teamMembers = uiState.teamMembers,
                    selectedTeamMemberId = uiState.selectedTeamMemberId,
                    onTeamMemberSelected = onTeamMemberSelected,
                    modifier = Modifier.padding(top = L2BDimens.spacingSm),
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
                TransferMoneyNoteCard(
                    noteItems = uiState.noteItems,
                    modifier = Modifier.padding(top = L2BDimens.spacingLg),
                )
            }
        }
    }
}

@Composable
private fun TransferTeamMemberDropdown(
    teamMembers: List<TransferTeamMember>,
    selectedTeamMemberId: String?,
    onTeamMemberSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedMember = teamMembers.find { it.id == selectedTeamMemberId }
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "transferTeamMemberChevron",
    )

    Box(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(L2BDimens.inputFieldHeight)
                .clip(L2BShapes.inputField)
                .border(
                    width = L2BDimens.inputFieldBorder,
                    color = if (expanded) L2BColors.Neutral4 else L2BColors.Neutral5,
                    shape = L2BShapes.inputField,
                )
                .background(L2BColors.White, L2BShapes.inputField)
                .clickable(enabled = teamMembers.isNotEmpty()) { expanded = true }
                .padding(horizontal = L2BDimens.inputFieldPadding),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = selectedMember?.displayName ?: "Select team member",
                style = L2BTheme.typography.subTitle,
                color = if (selectedMember != null) L2BColors.Neutral1 else L2BColors.Neutral4,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = L2BColors.Neutral3,
                modifier = Modifier
                    .size(L2BDimens.iconSizeSmall)
                    .rotate(chevronRotation),
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .background(L2BColors.White),
            containerColor = L2BColors.White,
            tonalElevation = 0.dp,
            shadowElevation = 6.dp,
            shape = L2BShapes.inputField,
            border = BorderStroke(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
            ),
        ) {
            teamMembers.forEach { member ->
                val isSelected = member.id == selectedTeamMemberId
                DropdownMenuItem(
                    text = {
                        Text(
                            text = member.displayName,
                            style = L2BTheme.typography.subTitle,
                            color = L2BColors.Neutral1,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    onClick = {
                        onTeamMemberSelected(member.id)
                        expanded = false
                    },
                    colors = MenuDefaults.itemColors(textColor = L2BColors.Neutral1),
                    contentPadding = PaddingValues(
                        horizontal = L2BDimens.inputFieldPadding,
                        vertical = L2BDimens.spacingXs,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isSelected) L2BColors.Neutral7 else L2BColors.White),
                )
            }
        }
    }
}

@Composable
private fun TransferMoneyNoteCard(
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
private fun RentalVendorTransferMoneyScreenPreview() {
    AppTheme {
        RentalVendorTransferMoneyContent(
            uiState = RentalVendorTransferMoneyForm(
                walletUsageNote = "L2B wallet can be used for all your orders and operators salaries.",
                availableBalance = 600_000L,
                teamMembers = listOf(
                    TransferTeamMember(id = "tm-1", displayName = "Samadhan"),
                    TransferTeamMember(id = "tm-2", displayName = "Adesh klk"),
                    TransferTeamMember(id = "tm-3", displayName = "Shruti Sheel"),
                ),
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
            onTeamMemberSelected = {},
            onAmountChanged = {},
            onQuickAmountSelected = {},
            onTransferMoneyClick = {},
            modifier = Modifier.background(L2BColors.White),
        )
    }
}
