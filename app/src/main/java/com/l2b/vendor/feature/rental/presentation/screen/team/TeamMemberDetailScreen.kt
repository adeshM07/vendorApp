package com.l2b.vendor.feature.rental.presentation.screen.team

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBarBackButton
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.feature.rental.data.mock.TeamMemberDetailMockData
import com.l2b.vendor.feature.rental.domain.model.TeamMachinePriority
import com.l2b.vendor.feature.rental.domain.model.TeamMemberBankDetails
import com.l2b.vendor.feature.rental.domain.model.TeamMemberKycDetails
import com.l2b.vendor.feature.rental.domain.model.TeamMemberSkillAssignment
import com.l2b.vendor.feature.rental.presentation.state.TeamMemberDetailUiState
import com.l2b.vendor.feature.rental.presentation.viewmodel.TeamMemberDetailViewModel

private object TeamMemberDetailLayout {
    val screenPadding = 16.dp
    val sectionGap = 16.dp
    val skillCardGap = 12.dp
}

@Composable
fun TeamMemberDetailScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TeamMemberDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    TeamMemberDetailContent(
        uiState = uiState,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Composable
private fun TeamMemberDetailContent(
    uiState: TeamMemberDetailUiState,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(L2BColors.White)
            .navigationBarsPadding(),
    ) {
        TeamMemberDetailTopBar(
            displayName = uiState.displayName,
            phone = uiState.phone,
            onBackClick = onBackClick,
        )
        if (uiState.notFound) {
            Text(
                text = "Team member not found",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(TeamMemberDetailLayout.screenPadding),
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = TeamMemberDetailLayout.screenPadding,
                    end = TeamMemberDetailLayout.screenPadding,
                    top = L2BDimens.spacingMd,
                    bottom = L2BDimens.spacingXl,
                ),
                verticalArrangement = Arrangement.spacedBy(TeamMemberDetailLayout.sectionGap),
            ) {
                uiState.kyc?.let { kyc ->
                    item {
                        TeamMemberKycCard(kyc = kyc)
                    }
                }
                uiState.bank?.let { bank ->
                    item {
                        TeamMemberBankCard(bank = bank)
                    }
                }
                if (uiState.skillAssignments.isNotEmpty()) {
                    item {
                        Text(
                            text = "Skills & Assigned Machines",
                            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                            color = L2BColors.Neutral1,
                        )
                    }
                    items(
                        items = uiState.skillAssignments,
                        key = { "${it.machineType}-${it.priority}-${it.capacity}" },
                    ) { assignment ->
                        TeamMemberSkillCard(assignment = assignment)
                    }
                }
            }
        }
    }
}

@Composable
private fun TeamMemberDetailTopBar(
    displayName: String,
    phone: String,
    onBackClick: () -> Unit,
) {
    L2BTopBarLayout(containerColor = L2BColors.White) {
        L2BTopBarBackButton(onClick = onBackClick)
        Text(
            text = displayName,
            style = L2BTheme.typography.title.copy(
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
            ),
            color = L2BColors.Neutral1,
            maxLines = 1,
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.topBarBackTitleGap),
        )
        Text(
            text = phone,
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
            textAlign = TextAlign.End,
            maxLines = 1,
        )
    }
}

@Composable
private fun TeamMemberKycCard(kyc: TeamMemberKycDetails) {
    L2BElevatedListCard {
        Text(
            text = "Kyc details",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        L2BDetailRow(
            label = "Document type",
            value = kyc.aadhaarDocumentType,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
        L2BDetailRow(
            label = "Aadhar number",
            value = kyc.maskedAadhaarNumber,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "Document type",
            value = kyc.panDocumentType,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "PAN card number",
            value = kyc.maskedPanNumber,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
    }
}

@Composable
private fun TeamMemberBankCard(bank: TeamMemberBankDetails) {
    L2BElevatedListCard {
        Text(
            text = "Bank details",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        L2BDetailRow(
            label = "Bank Name",
            value = bank.bankName,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
        L2BDetailRow(
            label = "Account no.",
            value = bank.maskedAccountNumber,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "Branch Address",
            value = bank.branchAddress,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "Mobile Linked to Bank",
            value = bank.maskedMobileLinkedToBank,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "UPI Id",
            value = bank.upiId,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
    }
}

@Composable
private fun TeamMemberSkillCard(
    assignment: TeamMemberSkillAssignment,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
        ) {
            Text(
                text = assignment.contactId,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral2,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = buildSkillMachineTitle(assignment),
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                textAlign = TextAlign.End,
                modifier = Modifier.weight(1f),
            )
        }
        L2BDetailRow(
            label = "Capacity",
            value = assignment.capacity,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
        L2BDetailRow(
            label = "Experience",
            value = assignment.experience,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "DL No",
            value = assignment.dlNumber,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
    }
}

private fun buildSkillMachineTitle(assignment: TeamMemberSkillAssignment) = buildAnnotatedString {
    assignment.priority?.let { priority ->
        withStyle(
            SpanStyle(
                color = L2BColors.Success1,
                fontWeight = FontWeight.Medium,
                fontSize = 10.sp,
            ),
        ) {
            append("(${priority.shortLabel}) ")
        }
    }
    append(assignment.machineType)
}

private val TeamMachinePriority.shortLabel: String
    get() = when (this) {
        TeamMachinePriority.Primary -> "Primary"
        TeamMachinePriority.Secondary -> "Secondary"
        TeamMachinePriority.Tertiary -> "Tertiary"
    }

@Preview(showBackground = true)
@Composable
private fun TeamMemberDetailScreenPreview() {
    val detail = TeamMemberDetailMockData.detailFor("tm-1")!!
    AppTheme {
        TeamMemberDetailContent(
            uiState = TeamMemberDetailUiState(
                displayName = detail.displayName,
                phone = detail.phone,
                kyc = detail.kyc,
                bank = detail.bank,
                skillAssignments = detail.skillAssignments,
                isLoading = false,
            ),
            onBackClick = {},
        )
    }
}
