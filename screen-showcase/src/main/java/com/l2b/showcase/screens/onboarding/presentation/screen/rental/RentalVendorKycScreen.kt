package com.l2b.showcase.screens.onboarding.presentation.screen.rental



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



import com.l2b.showcase.foundation.components.button.L2BPrimaryButton

import com.l2b.showcase.foundation.components.input.L2BDocumentUploadField
import com.l2b.showcase.foundation.components.input.L2BOutlinedTextField

import com.l2b.showcase.foundation.theme.AppTheme

import com.l2b.showcase.foundation.theme.L2BColors

import com.l2b.showcase.screens.onboarding.domain.model.KycCatalog

import com.l2b.showcase.screens.onboarding.presentation.state.RentalKycDropdownField

import com.l2b.showcase.screens.onboarding.presentation.state.RentalVendorKycForm




/**

 * Individual rental vendor KYC — for vendors who selected "No, it is not a company".

 */

@Composable
fun RentalVendorKycScreen(
    onBack: () -> Unit = {},
    onContinue: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    RentalVendorKycContent(
        uiState = RentalVendorKycForm(

                aadharNumber = "123456789012",

                hasAadharCard = true,

                panNumber = "ABCDE1234F",

                bankName = "HDFC Bank",

            ),
        onBack = onBack,
        onAadharNumberChange = { _ -> },
        onAadharCardUploaded = {},
        onPanNumberChange = { _ -> },
        onPanCardUploaded = {},
        onDropdownExpandedChange = { _, _ -> },
        onBankNameSelected = { _ -> },
        onBankBranchSelected = { _ -> },
        onIfscCodeChange = { _ -> },
        onBankLinkedMobileChange = { _ -> },
        onCancelledChequeUploaded = {},
        onUpiMobileChange = { _ -> },
        onContinue = {},
    )
}




@Composable

private fun RentalVendorKycContent(

    uiState: RentalVendorKycForm,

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



                L2BDocumentUploadField(
                    label = "Upload Aadhar Card *",
                    uploaded = uiState.hasAadharCard,
                    uploadedLabel = if (uiState.hasAadharCard) "Aadhar card uploaded" else null,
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



                L2BDocumentUploadField(
                    label = "Upload PAN Card *",
                    uploaded = uiState.hasPanCard,
                    uploadedLabel = if (uiState.hasPanCard) "PAN card uploaded" else null,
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
    cancelledChequeFileName: String? = null,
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



    L2BDocumentUploadField(
        label = "Upload Cancelled Check *",
        uploaded = hasCancelledCheque,
        uploadedLabel = cancelledChequeFileName,
        onClick = onCancelledChequeUploaded,
        modifier = Modifier.padding(top = RentalKycLayout.gapBetweenFields),
    )
}



@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")

@Composable

private fun RentalVendorKycScreenPreview() {

    AppTheme {

        RentalVendorKycContent(

            uiState = RentalVendorKycForm(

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


