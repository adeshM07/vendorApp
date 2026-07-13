package com.l2b.showcase.screens.rental.presentation.screen.kyc

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.showcase.foundation.components.card.L2BElevatedListCard
import com.l2b.showcase.foundation.components.navigation.L2BTopBar
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.foundation.theme.L2BDimens
import com.l2b.showcase.foundation.theme.L2BTheme
import com.l2b.showcase.ui.details.L2BDetailRow
import com.l2b.showcase.screens.rental.presentation.state.RentalVendorKycForm

private object KycLayout {
    val screenPadding = 16.dp
    val sectionGap = 16.dp
}

@Composable
fun RentalVendorKycViewScreen(
    onBackClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    RentalVendorKycViewContent(
        uiState = RentalVendorKycForm(
                documentType = "Company PAN card",
                documentNumber = "KPA57GP38",
                gstNumber = "#PMNMPB121212",
                bankName = "ICICI",
                accountNumber = "**********9294",
                ifscCode = "BKID0000618",
                branchAddress = "Bel road, Sanjay Nagar",
                mobileLinkedToBank = "********09",
                upiId = "Samadhan@okicici",
            ),
        onBackClick = onBackClick,
    )
}


@Composable
private fun RentalVendorKycViewContent(
    uiState: RentalVendorKycForm,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(L2BColors.White)
            .navigationBarsPadding(),
    ) {
        L2BTopBar(
            title = "KYC",
            onBackClick = onBackClick,
            containerColor = L2BColors.White,
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = KycLayout.screenPadding,
                end = KycLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingXl,
            ),
            verticalArrangement = Arrangement.spacedBy(KycLayout.sectionGap),
        ) {
            item {
                KycDetailsCard(uiState = uiState)
            }
            item {
                KycBankDetailsCard(uiState = uiState)
            }
        }
    }
}

@Composable
private fun KycDetailsCard(uiState: RentalVendorKycForm) {
    L2BElevatedListCard {
        Text(
            text = "Kyc details",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        L2BDetailRow(
            label = "Document type",
            value = uiState.documentType,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
        L2BDetailRow(
            label = "Document number",
            value = uiState.documentNumber,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "GST number",
            value = uiState.gstNumber,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
    }
}

@Composable
private fun KycBankDetailsCard(uiState: RentalVendorKycForm) {
    L2BElevatedListCard {
        Text(
            text = "Bank details",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        L2BDetailRow(
            label = "Bank Name",
            value = uiState.bankName,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
        L2BDetailRow(
            label = "Account no.",
            value = uiState.accountNumber,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "IFSC Code",
            value = uiState.ifscCode,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "Branch Address",
            value = uiState.branchAddress,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "Mobile Linked to Bank",
            value = uiState.mobileLinkedToBank,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        L2BDetailRow(
            label = "UPI Id",
            value = uiState.upiId,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RentalVendorKycViewScreenPreview() {
    AppTheme {
        RentalVendorKycViewContent(
            uiState = RentalVendorKycForm(
                documentType = "Company PAN card",
                documentNumber = "KPA57GP38",
                gstNumber = "#PMNMPB121212",
                bankName = "ICICI",
                accountNumber = "**********9294",
                ifscCode = "BKID0000618",
                branchAddress = "Bel road, Sanjay Nagar",
                mobileLinkedToBank = "********09",
                upiId = "Samadhan@okicici",
            ),
            onBackClick = {},
            modifier = Modifier.background(L2BColors.White),
        )
    }
}
