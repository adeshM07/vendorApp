package com.l2b.vendor.feature.onboarding.presentation.screen.materials

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.components.input.L2BUpiIdTextField
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBarBackButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout
import com.l2b.vendor.core.designsystem.components.input.L2BDocumentUploadField
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalKycBankFields
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalKycLayout
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalKycProgressBar
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.RentalKycTypography
import com.l2b.vendor.feature.onboarding.presentation.state.MaterialsVendorKycUiState
import com.l2b.vendor.feature.onboarding.presentation.state.RentalKycDropdownField
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.MaterialsVendorKycViewModel

/** Materials vendor KYC — FR-MAT-003 / FR-MAT-004. */
@Composable
fun MaterialsVendorKycScreen(
    onBack: () -> Unit,
    onContinue: () -> Unit,
    onSkipKyc: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: MaterialsVendorKycViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MaterialsVendorKycContent(
        uiState = uiState,
        onBack = onBack,
        onSkipKyc = { viewModel.onSkipKyc(onSkipKyc) },
        onAadharNumberChange = viewModel::onAadharNumberChange,
        onAadharCardUploaded = viewModel::onAadharCardUploaded,
        onPanNumberChange = viewModel::onPanNumberChange,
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
private fun MaterialsVendorKycContent(
    uiState: MaterialsVendorKycUiState,
    onBack: () -> Unit,
    onSkipKyc: () -> Unit,
    onAadharNumberChange: (String) -> Unit,
    onAadharCardUploaded: () -> Unit,
    onPanNumberChange: (String) -> Unit,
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
    val materialsProgress = 2f / 3f

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBarLayout(containerColor = L2BColors.White) {
                L2BTopBarBackButton(onClick = onBack)
                Text(
                    text = "Kyc",
                    style = RentalKycTypography.screenTitle,
                    color = L2BColors.Neutral1,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = L2BDimens.topBarBackTitleGap),
                )
                Text(
                    text = "Skip",
                    style = RentalKycTypography.screenTitle,
                    color = L2BColors.Neutral2,
                    modifier = Modifier
                        .clickable(onClick = onSkipKyc)
                        .padding(end = RentalKycLayout.screenPaddingHorizontal),
                )
            }
        },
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
                .background(L2BColors.White),
        ) {
            RentalKycProgressBar(
                progress = materialsProgress,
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
                Text(
                    text = "Kyc details",
                    style = RentalKycTypography.sectionTitle,
                    color = L2BColors.Neutral2,
                    modifier = Modifier.padding(bottom = RentalKycLayout.gapSectionTitleToFields),
                )

                L2BOutlinedTextField(
                    value = uiState.aadharNumber,
                    onValueChange = onAadharNumberChange,
                    placeholder = "Aadhar number *",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                )

                L2BDocumentUploadField(
                    label = "Upload Aadhar Card *",
                    uploaded = uiState.hasAadharCard,
                    uploadedLabel = uiState.aadharFileName,
                    onClick = onAadharCardUploaded,
                    modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
                )

                L2BOutlinedTextField(
                    value = uiState.panNumber,
                    onValueChange = onPanNumberChange,
                    placeholder = "PAN number *",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
                    modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
                )

                L2BDocumentUploadField(
                    label = "Upload PAN Card *",
                    uploaded = uiState.hasPanCard,
                    uploadedLabel = uiState.panFileName,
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
                    cancelledChequeFileName = uiState.cancelledChequeFileName,
                    onDropdownExpandedChange = onDropdownExpandedChange,
                    onBankNameSelected = onBankNameSelected,
                    onBankBranchSelected = onBankBranchSelected,
                    onIfscCodeChange = onIfscCodeChange,
                    onBankLinkedMobileChange = onBankLinkedMobileChange,
                    onCancelledChequeUploaded = onCancelledChequeUploaded,
                )

                L2BUpiIdTextField(
                    value = uiState.upiId,
                    onValueChange = onUpiIdChange,
                    placeholder = "UPI Id",
                    modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
                )

                Spacer(modifier = Modifier.height(RentalKycLayout.gapFormToBottom))
            }
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorKycScreenPreview() {
    AppTheme {
        MaterialsVendorKycContent(
            uiState = MaterialsVendorKycUiState(
                aadharNumber = "123456789012",
                aadharFileName = "File name .pdf",
                panNumber = "ABCDE1234F",
                panFileName = "File name .pdf",
                companyGstNumber = "29ABCDE1234F1Z5",
                bankName = "ICICI Bank",
                bankBranchName = "Sanjay Nagar, Bengaluru",
                ifscCode = "ICIC0001234",
                bankLinkedMobile = "9876543210",
                cancelledChequeFileName = "File name .pdf",
                upiId = "Samadhan@okicici",
            ),
            onBack = {},
            onAadharNumberChange = {},
            onAadharCardUploaded = {},
            onPanNumberChange = {},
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
            onSkipKyc = {},
        )
    }
}
