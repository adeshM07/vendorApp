package com.l2b.vendor.feature.onboarding.presentation.screen.materials

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.feature.onboarding.domain.model.MaterialsProfileVerificationSection
import com.l2b.vendor.feature.onboarding.domain.model.MaterialsProfileVerificationSectionState
import com.l2b.vendor.feature.onboarding.domain.model.ProfileVerificationStatus
import com.l2b.vendor.feature.onboarding.presentation.state.MaterialsVendorProfileVerificationUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.MaterialsVendorProfileVerificationViewModel

private object MaterialsProfileVerificationLayout {
    val screenPaddingHorizontal = 24.dp
    val screenPaddingTop = 24.dp
    val gapTitleToInstruction = 8.dp
    val gapInstructionToCards = 24.dp
    val gapBetweenCards = 12.dp
    val cardCorner = L2BDimens.spacingMd
    val cardBorder = L2BDimens.inputFieldBorder
    val cardPadding = L2BDimens.cardPadding
    val iconSize = L2BDimens.iconSize
    val gapIconToText = 12.dp
    val gapTitleToDetail = 2.dp
    val scrollBottomPadding = 24.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
    val contactUsButtonCorner = 5.dp
    val contactUsButtonPaddingHorizontal = 8.dp
    val contactUsButtonPaddingVertical = 6.dp
}

private object MaterialsProfileVerificationTypography {
    val screenTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val instruction = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        textAlign = TextAlign.Center,
    )
    val sectionTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val sectionDetail = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val status = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val contactUs = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 10.sp,
        lineHeight = 12.sp,
        textAlign = TextAlign.Center,
    )
}

/** FR-MAT-005 — section-wise verification status; no Your Machine section. */
@Composable
fun MaterialsVendorProfileVerificationScreen(
    onExploreApp: () -> Unit,
    onImportCsv: () -> Unit,
    onContactUsToRegister: () -> Unit = {},
    onEdit: (List<MaterialsProfileVerificationSection>) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: MaterialsVendorProfileVerificationViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    MaterialsVendorProfileVerificationContent(
        uiState = uiState,
        onContinue = viewModel::onContinue,
        onContactUsToRegister = {
            onContactUsToRegister()
            openSupportContact(context)
        },
        onEdit = { viewModel.onEdit(onEdit) },
        onExploreApp = { viewModel.onExploreApp(onExploreApp) },
        onImportCsv = { viewModel.onImportCsv(onImportCsv) },
        modifier = modifier,
    )
}

@Composable
private fun MaterialsVendorProfileVerificationContent(
    uiState: MaterialsVendorProfileVerificationUiState,
    onContinue: () -> Unit,
    onContactUsToRegister: () -> Unit,
    onEdit: () -> Unit,
    onExploreApp: () -> Unit,
    onImportCsv: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()

    if (uiState.showGetStartedDialog) {
        MaterialsVendorGetStartedInstantlyDialog(
            onExploreApp = onExploreApp,
            onImportCsv = onImportCsv,
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        bottomBar = {
            when {
                uiState.showRejectionRecovery -> {
                    L2BPrimaryButton(
                        text = "Edit",
                        onClick = onEdit,
                        containerColor = L2BColors.Primary2,
                        contentColor = L2BColors.Neutral2,
                        modifier = Modifier
                            .navigationBarsPadding()
                            .padding(
                                start = MaterialsProfileVerificationLayout.bottomBarPaddingHorizontal,
                                end = MaterialsProfileVerificationLayout.bottomBarPaddingHorizontal,
                                top = MaterialsProfileVerificationLayout.bottomBarPaddingTop,
                                bottom = MaterialsProfileVerificationLayout.bottomBarPaddingBottom,
                            ),
                    )
                }
                uiState.showContinue -> {
                    L2BPrimaryButton(
                        text = "Continue",
                        onClick = onContinue,
                        containerColor = L2BColors.Primary2,
                        contentColor = L2BColors.Neutral2,
                        modifier = Modifier
                            .navigationBarsPadding()
                            .padding(
                                start = MaterialsProfileVerificationLayout.bottomBarPaddingHorizontal,
                                end = MaterialsProfileVerificationLayout.bottomBarPaddingHorizontal,
                                top = MaterialsProfileVerificationLayout.bottomBarPaddingTop,
                                bottom = MaterialsProfileVerificationLayout.bottomBarPaddingBottom,
                            ),
                    )
                }
            }
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding()
                .background(L2BColors.White)
                .verticalScroll(scrollState)
                .padding(horizontal = MaterialsProfileVerificationLayout.screenPaddingHorizontal)
                .padding(
                    top = MaterialsProfileVerificationLayout.screenPaddingTop,
                    bottom = MaterialsProfileVerificationLayout.scrollBottomPadding,
                ),
        ) {
            MaterialsProfileVerificationHeader(
                showContactUs = uiState.showRejectionRecovery,
                onContactUsToRegister = onContactUsToRegister,
            )

            Text(
                text = uiState.instruction,
                style = MaterialsProfileVerificationTypography.instruction,
                color = L2BColors.Neutral3,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = MaterialsProfileVerificationLayout.gapTitleToInstruction),
            )

            Column(
                modifier = Modifier.padding(top = MaterialsProfileVerificationLayout.gapInstructionToCards),
                verticalArrangement = Arrangement.spacedBy(MaterialsProfileVerificationLayout.gapBetweenCards),
            ) {
                uiState.sections.forEach { section ->
                    MaterialsProfileVerificationSectionCard(section = section)
                }
            }
        }
    }
}

@Composable
private fun MaterialsProfileVerificationHeader(
    showContactUs: Boolean,
    onContactUsToRegister: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "Profile Verification",
            style = MaterialsProfileVerificationTypography.screenTitle,
            color = L2BColors.Neutral1,
            modifier = Modifier.weight(1f),
        )
        if (showContactUs) {
            OutlinedButton(
                onClick = onContactUsToRegister,
                shape = RoundedCornerShape(MaterialsProfileVerificationLayout.contactUsButtonCorner),
                border = BorderStroke(1.dp, L2BColors.Primary1),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(
                    horizontal = MaterialsProfileVerificationLayout.contactUsButtonPaddingHorizontal,
                    vertical = MaterialsProfileVerificationLayout.contactUsButtonPaddingVertical,
                ),
            ) {
                Text(
                    text = "Contact us to Register",
                    style = MaterialsProfileVerificationTypography.contactUs,
                    color = L2BColors.Neutral2,
                )
            }
        }
    }
}

@Composable
private fun MaterialsProfileVerificationSectionCard(
    section: MaterialsProfileVerificationSectionState,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(MaterialsProfileVerificationLayout.cardCorner)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(L2BColors.White)
            .border(
                width = MaterialsProfileVerificationLayout.cardBorder,
                color = L2BColors.Neutral6,
                shape = shape,
            )
            .padding(MaterialsProfileVerificationLayout.cardPadding),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = section.section.icon(),
            contentDescription = null,
            tint = L2BColors.Neutral2,
            modifier = Modifier.size(MaterialsProfileVerificationLayout.iconSize),
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = MaterialsProfileVerificationLayout.gapIconToText),
        ) {
            Text(
                text = section.section.title(),
                style = MaterialsProfileVerificationTypography.sectionTitle,
                color = L2BColors.Neutral1,
            )
            section.detailNote?.let { note ->
                Text(
                    text = note,
                    style = MaterialsProfileVerificationTypography.sectionDetail,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(top = MaterialsProfileVerificationLayout.gapTitleToDetail),
                )
            }
        }

        Text(
            text = section.status.label(),
            style = MaterialsProfileVerificationTypography.status,
            color = section.status.color(),
        )
    }
}

private fun MaterialsProfileVerificationSection.title(): String = when (this) {
    MaterialsProfileVerificationSection.ProfileDetails -> "Profile Details"
    MaterialsProfileVerificationSection.KycPaymentDetails -> "KYC & Payment Details"
}

private fun MaterialsProfileVerificationSection.icon(): ImageVector = when (this) {
    MaterialsProfileVerificationSection.ProfileDetails -> Icons.Outlined.Person
    MaterialsProfileVerificationSection.KycPaymentDetails -> Icons.Outlined.Badge
}

private fun ProfileVerificationStatus.label(): String = when (this) {
    ProfileVerificationStatus.Approved -> "Approved"
    ProfileVerificationStatus.Pending -> "Pending"
    ProfileVerificationStatus.Rejected -> "Rejected"
}

private fun ProfileVerificationStatus.color(): Color = when (this) {
    ProfileVerificationStatus.Approved -> L2BColors.Success1
    ProfileVerificationStatus.Pending -> L2BColors.Primary1
    ProfileVerificationStatus.Rejected -> L2BColors.Danger1
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorProfileVerificationScreenPreview() {
    AppTheme {
        MaterialsVendorProfileVerificationContent(
            uiState = MaterialsVendorProfileVerificationUiState.preview(),
            onContinue = {},
            onContactUsToRegister = {},
            onEdit = {},
            onExploreApp = {},
            onImportCsv = {},
        )
    }
}

private fun openSupportContact(context: android.content.Context) {
    val supportUri = Uri.parse("tel:+911800000000")
    context.startActivity(Intent(Intent.ACTION_DIAL, supportUri))
}
