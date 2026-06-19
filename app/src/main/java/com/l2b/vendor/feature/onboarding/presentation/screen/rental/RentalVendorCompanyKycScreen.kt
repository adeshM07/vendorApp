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
import com.l2b.vendor.feature.onboarding.presentation.state.RentalKycDropdownField
import com.l2b.vendor.feature.onboarding.presentation.state.RentalVendorCompanyKycUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.RentalVendorCompanyKycViewModel

/**
 * Company rental vendor KYC — for vendors who selected "Yes, it's a company".
 */
@Composable
fun RentalVendorCompanyKycScreen(
    onBack: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RentalVendorCompanyKycViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorCompanyKycContent(
        uiState = uiState,
        onBack = onBack,
        onCompanyPanNumberChange = viewModel::onCompanyPanNumberChange,
        onPanCardUploaded = viewModel::onPanCardUploaded,
        onCompanyGstNumberChange = viewModel::onCompanyGstNumberChange,
        onDropdownExpandedChange = viewModel::onDropdownExpandedChange,
        onBankNameSelected = viewModel::onBankNameSelected,
        onBankBranchSelected = viewModel::onBankBranchSelected,
        onIfscCodeChange = viewModel::onIfscCodeChange,
        onBankLinkedMobileChange = viewModel::onBankLinkedMobileChange,
        onCancelledChequeUploaded = viewModel::onCancelledChequeUploaded,
        onUpiIdChange = viewModel::onUpiIdChange,
        onContinue = { viewModel.onContinue(onContinue) },
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorCompanyKycContent(
    uiState: RentalVendorCompanyKycUiState,
    onBack: () -> Unit,
    onCompanyPanNumberChange: (String) -> Unit,
    onPanCardUploaded: () -> Unit,
    onCompanyGstNumberChange: (String) -> Unit,
    onDropdownExpandedChange: (RentalKycDropdownField, Boolean) -> Unit,
    onBankNameSelected: (String) -> Unit,
    onBankBranchSelected: (String) -> Unit,
    onIfscCodeChange: (String) -> Unit,
    onBankLinkedMobileChange: (String) -> Unit,
    onCancelledChequeUploaded: () -> Unit,
    onUpiIdChange: (String) -> Unit,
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
                    value = uiState.companyPanNumber,
                    onValueChange = onCompanyPanNumberChange,
                    placeholder = "Company PAN number *",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
                )

                KycDocumentUploadField(
                    title = if (uiState.hasPanCard) "PAN card uploaded" else "Upload PAN Card *",
                    uploaded = uiState.hasPanCard,
                    onClick = onPanCardUploaded,
                    modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
                )

                L2BOutlinedTextField(
                    value = uiState.companyGstNumber,
                    onValueChange = onCompanyGstNumberChange,
                    placeholder = "Company GST number *",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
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
                    value = uiState.upiId,
                    onValueChange = onUpiIdChange,
                    placeholder = "UPI Id",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
                    modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
                )

                Spacer(modifier = Modifier.height(RentalKycLayout.gapFormToBottom))
            }
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorCompanyKycScreenPreview() {
    AppTheme {
        RentalVendorCompanyKycContent(
            uiState = RentalVendorCompanyKycUiState(
                companyPanNumber = "ABCDE1234F",
                hasPanCard = true,
                companyGstNumber = "29ABCDE1234F1Z5",
                bankName = "ICICI Bank",
            ),
            onBack = {},
            onCompanyPanNumberChange = {},
            onPanCardUploaded = {},
            onCompanyGstNumberChange = {},
            onDropdownExpandedChange = { _, _ -> },
            onBankNameSelected = {},
            onBankBranchSelected = {},
            onIfscCodeChange = {},
            onBankLinkedMobileChange = {},
            onCancelledChequeUploaded = {},
            onUpiIdChange = {},
            onContinue = {},
        )
    }
}
