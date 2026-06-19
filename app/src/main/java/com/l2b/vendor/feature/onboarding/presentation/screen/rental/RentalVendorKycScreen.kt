package com.l2b.vendor.feature.onboarding.presentation.screen.rental

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.feature.onboarding.domain.model.KycCatalog
import com.l2b.vendor.feature.onboarding.presentation.state.RentalKycDropdownField
import com.l2b.vendor.feature.onboarding.presentation.state.RentalVendorKycUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.RentalVendorKycViewModel

/**
 * Individual rental vendor KYC — for vendors who selected "No, it is not a company".
 */
@Composable
fun RentalVendorKycScreen(
    onBack: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RentalVendorKycViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorKycContent(
        uiState = uiState,
        onBack = onBack,
        onAadharNumberChange = viewModel::onAadharNumberChange,
        onAadharCardUploaded = viewModel::onAadharCardUploaded,
        onPanNumberChange = viewModel::onPanNumberChange,
        onPanCardUploaded = viewModel::onPanCardUploaded,
        onDropdownExpandedChange = viewModel::onDropdownExpandedChange,
        onBankNameSelected = viewModel::onBankNameSelected,
        onBankBranchSelected = viewModel::onBankBranchSelected,
        onIfscCodeChange = viewModel::onIfscCodeChange,
        onBankLinkedMobileChange = viewModel::onBankLinkedMobileChange,
        onCancelledChequeUploaded = viewModel::onCancelledChequeUploaded,
        onUpiMobileChange = viewModel::onUpiMobileChange,
        onContinue = { viewModel.onContinue(onContinue) },
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorKycContent(
    uiState: RentalVendorKycUiState,
    onBack: () -> Unit,
    onAadharNumberChange: (String) -> Unit,
    onAadharCardUploaded: () -> Unit,
    onPanNumberChange: (String) -> Unit,
    onPanCardUploaded: () -> Unit,
    onDropdownExpandedChange: (RentalKycDropdownField, Boolean) -> Unit,
    onBankNameSelected: (String) -> Unit,
    onBankBranchSelected: (String) -> Unit,
    onIfscCodeChange: (String) -> Unit,
    onBankLinkedMobileChange: (String) -> Unit,
    onCancelledChequeUploaded: () -> Unit,
    onUpiMobileChange: (String) -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        bottomBar = {
            L2BPrimaryButton(
                text = "Continue",
                onClick = onContinue,
                enabled = uiState.canContinue,
                containerColor = L2BColors.Primary2,
                contentColor = L2BColors.Neutral2,
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(
                        start = RentalKycLayout.bottomBarPaddingHorizontal,
                        end = RentalKycLayout.bottomBarPaddingHorizontal,
                        top = RentalKycLayout.bottomBarPaddingTop,
                        bottom = RentalKycLayout.bottomBarPaddingBottom,
                    ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding()
                .background(L2BColors.White),
        ) {
            RentalKycTopBar(
                onBack = onBack,
                modifier = Modifier.padding(start = RentalKycLayout.headerPaddingStart),
            )

            RentalKycProgressBar(
                progress = RentalKycLayout.onboardingProgress,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = RentalKycLayout.gapHeaderToProgress),
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(horizontal = RentalKycLayout.screenPaddingHorizontal)
                    .padding(top = RentalKycLayout.gapProgressToContent),
            ) {
                L2BOutlinedTextField(
                    value = uiState.aadharNumber,
                    onValueChange = { onAadharNumberChange(it.filter(Char::isDigit).take(12)) },
                    placeholder = "Aadhar number *",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                )

                KycDocumentUploadField(
                    title = if (uiState.hasAadharCard) "Aadhar card uploaded" else "Upload Aadhar Card *",
                    uploaded = uiState.hasAadharCard,
                    onClick = onAadharCardUploaded,
                    modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
                )

                L2BOutlinedTextField(
                    value = uiState.panNumber,
                    onValueChange = { onPanNumberChange(it.uppercase().take(10)) },
                    placeholder = "PAN number *",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
                    modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
                )

                KycDocumentUploadField(
                    title = if (uiState.hasPanCard) "PAN card uploaded" else "Upload PAN Card *",
                    uploaded = uiState.hasPanCard,
                    onClick = onPanCardUploaded,
                    modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
                )

                RentalKycBankFields(
                    bankName = uiState.bankName,
                    bankBranchName = uiState.bankBranchName,
                    expandedDropdown = uiState.expandedDropdown,
                    ifscCode = uiState.ifscCode,
                    bankLinkedMobile = uiState.bankLinkedMobile,
                    hasCancelledCheque = uiState.hasCancelledCheque,
                    onDropdownExpandedChange = onDropdownExpandedChange,
                    onBankNameSelected = onBankNameSelected,
                    onBankBranchSelected = onBankBranchSelected,
                    onIfscCodeChange = onIfscCodeChange,
                    onBankLinkedMobileChange = onBankLinkedMobileChange,
                    onCancelledChequeUploaded = onCancelledChequeUploaded,
                )

                L2BOutlinedTextField(
                    value = uiState.upiMobile,
                    onValueChange = onUpiMobileChange,
                    placeholder = "Mobile no. to link UPI",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
                )

                Spacer(modifier = Modifier.height(RentalKycLayout.gapFormToBottom))
            }
        }
    }
}

@Composable
internal fun RentalKycBankFields(
    bankName: String?,
    bankBranchName: String?,
    expandedDropdown: RentalKycDropdownField?,
    ifscCode: String,
    bankLinkedMobile: String,
    hasCancelledCheque: Boolean,
    onDropdownExpandedChange: (RentalKycDropdownField, Boolean) -> Unit,
    onBankNameSelected: (String) -> Unit,
    onBankBranchSelected: (String) -> Unit,
    onIfscCodeChange: (String) -> Unit,
    onBankLinkedMobileChange: (String) -> Unit,
    onCancelledChequeUploaded: () -> Unit,
) {
    RentalKycBankSectionTitle()

    KycExposedDropdown(
        value = bankName,
        placeholder = "Bank name *",
        options = KycCatalog.bankNames,
        expanded = expandedDropdown == RentalKycDropdownField.BankName,
        onExpandedChange = { onDropdownExpandedChange(RentalKycDropdownField.BankName, it) },
        onOptionSelected = onBankNameSelected,
    )

    KycExposedDropdown(
        value = bankBranchName,
        placeholder = "Bank branch name *",
        options = KycCatalog.bankBranches,
        expanded = expandedDropdown == RentalKycDropdownField.BankBranchName,
        onExpandedChange = { onDropdownExpandedChange(RentalKycDropdownField.BankBranchName, it) },
        onOptionSelected = onBankBranchSelected,
        modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
    )

    L2BOutlinedTextField(
        value = ifscCode,
        onValueChange = onIfscCodeChange,
        placeholder = "IFSC code *",
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
        modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
    )

    L2BOutlinedTextField(
        value = bankLinkedMobile,
        onValueChange = onBankLinkedMobileChange,
        placeholder = "Mobile no. * (Linked to bank)",
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
    )

    KycDocumentUploadField(
        title = if (hasCancelledCheque) {
            "Cancelled cheque uploaded"
        } else {
            "Upload Cancelled Check *"
        },
        uploaded = hasCancelledCheque,
        onClick = onCancelledChequeUploaded,
        modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
    )
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorKycScreenPreview() {
    AppTheme {
        RentalVendorKycContent(
            uiState = RentalVendorKycUiState(
                aadharNumber = "123456789012",
                hasAadharCard = true,
                panNumber = "ABCDE1234F",
                bankName = "HDFC Bank",
            ),
            onBack = {},
            onAadharNumberChange = {},
            onAadharCardUploaded = {},
            onPanNumberChange = {},
            onPanCardUploaded = {},
            onDropdownExpandedChange = { _, _ -> },
            onBankNameSelected = {},
            onBankBranchSelected = {},
            onIfscCodeChange = {},
            onBankLinkedMobileChange = {},
            onCancelledChequeUploaded = {},
            onUpiMobileChange = {},
            onContinue = {},
        )
    }
}
