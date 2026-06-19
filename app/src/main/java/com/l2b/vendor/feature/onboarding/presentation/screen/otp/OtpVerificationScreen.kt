package com.l2b.vendor.feature.onboarding.presentation.screen.otp

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BOtpField
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import androidx.compose.foundation.layout.width
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.feature.onboarding.presentation.state.OtpVerificationUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.OtpVerificationViewModel

/**
 * OTP verification — 1× mockup spacing. Figma px → dp/sp.
 *
 * Asset [ic_otp_top_illustration] is 728×717 px → 279×274.5 dp at 1× width lock.
 */
private object OtpVerificationLayout {
    val screenPaddingHorizontal = 24.dp
    val illustrationTop = 28.dp
    val illustrationWidth = 279.dp
    val illustrationHeight = 279.dp * 717f / 728f
    val gapIllustrationToTitle = 32.dp
    val gapTitleToSubtitle = 8.dp
    val gapSubtitleToOtpHeader = 32.dp
    val gapOtpHeaderToFields = 8.dp
    val gapFieldsToResend = 12.dp
    /** 12px gap × 3 + 48px boxes × 4 → 228px block width @ 1× */
    val otpDigitGap = 12.dp
    val otpBlockWidth = 228.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
}

private object OtpVerificationTypography {
    /** Page title — 24px SemiBold, Neutral 1 */
    val title = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 24.sp,
    )
    /** Heading — 12px Medium, Neutral 3 */
    val subtitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 12.sp,
    )
    /** Sub Heading — 12px Regular, Neutral 1 */
    val subHeading = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 12.sp,
    )
    /** Link — 12px Medium, Success 1 */
    val link = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 12.sp,
    )
}

@Composable
fun OtpVerificationScreen(
    onContinue: () -> Unit,
    onEditNumber: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: OtpVerificationViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    OtpVerificationContent(
        uiState = uiState,
        onDigitChange = viewModel::onDigitChange,
        onResendClick = viewModel::onResendClick,
        onContinue = { viewModel.onContinue(onContinue) },
        onEditNumber = onEditNumber,
        modifier = modifier,
    )
}

@Composable
private fun OtpVerificationContent(
    uiState: OtpVerificationUiState,
    onDigitChange: (Int, String) -> Unit,
    onResendClick: () -> Unit,
    onContinue: () -> Unit,
    onEditNumber: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        bottomBar = {
            L2BPrimaryButton(
                text = "Continue",
                onClick = onContinue,
                enabled = uiState.canContinue,
                loading = uiState.isLoading,
                contentColor = L2BColors.Neutral8,
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(
                        start = OtpVerificationLayout.bottomBarPaddingHorizontal,
                        end = OtpVerificationLayout.bottomBarPaddingHorizontal,
                        top = OtpVerificationLayout.bottomBarPaddingTop,
                        bottom = OtpVerificationLayout.bottomBarPaddingBottom,
                    ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding()
                .verticalScroll(rememberScrollState()),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = OtpVerificationLayout.illustrationTop),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_otp_top_illustration),
                    contentDescription = null,
                    modifier = Modifier.size(
                        width = OtpVerificationLayout.illustrationWidth,
                        height = OtpVerificationLayout.illustrationHeight,
                    ),
                    contentScale = ContentScale.Fit,
                )
            }

            Column(
                modifier = Modifier.padding(horizontal = OtpVerificationLayout.screenPaddingHorizontal),
            ) {
                Text(
                    text = "Verify your OTP",
                    style = OtpVerificationTypography.title,
                    color = L2BColors.Neutral1,
                    modifier = Modifier.padding(top = OtpVerificationLayout.gapIllustrationToTitle),
                )

                Text(
                    text = "Please enter the OTP sent to ${uiState.formattedMobile} to continue.",
                    style = OtpVerificationTypography.subtitle,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(top = OtpVerificationLayout.gapTitleToSubtitle),
                )
            }

            OtpInputSection(
                digits = uiState.otpDigits,
                resendLabel = uiState.resendLabel,
                resendSecondsRemaining = uiState.resendSecondsRemaining,
                onDigitChange = onDigitChange,
                onResendClick = onResendClick,
                onEditNumber = onEditNumber,
                modifier = Modifier.padding(top = OtpVerificationLayout.gapSubtitleToOtpHeader),
            )

            Spacer(modifier = Modifier.height(OtpVerificationLayout.bottomBarPaddingTop))
        }
    }
}

@Composable
private fun OtpInputSection(
    digits: List<String>,
    resendLabel: String,
    resendSecondsRemaining: Int,
    onDigitChange: (Int, String) -> Unit,
    onResendClick: () -> Unit,
    onEditNumber: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.width(OtpVerificationLayout.otpBlockWidth),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Enter your OTP",
                    style = OtpVerificationTypography.subHeading,
                    color = L2BColors.Neutral1,
                )
                Text(
                    text = "Edit number",
                    style = OtpVerificationTypography.link,
                    color = L2BColors.Success1,
                    modifier = Modifier.clickable(onClick = onEditNumber),
                )
            }

            L2BOtpField(
                digits = digits,
                onDigitChange = onDigitChange,
                digitSpacing = OtpVerificationLayout.otpDigitGap,
                modifier = Modifier.padding(top = OtpVerificationLayout.gapOtpHeaderToFields),
            )

            Text(
                text = resendLabel,
                style = OtpVerificationTypography.subtitle,
                color = L2BColors.Neutral3,
                textAlign = TextAlign.End,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = OtpVerificationLayout.gapFieldsToResend)
                    .then(
                        if (resendSecondsRemaining == 0) {
                            Modifier.clickable(onClick = onResendClick)
                        } else {
                            Modifier
                        },
                    ),
            )
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun OtpVerificationScreenPreview() {
    AppTheme {
        OtpVerificationContent(
            uiState = OtpVerificationUiState(mobileNumber = "9898989898"),
            onDigitChange = { _, _ -> },
            onResendClick = {},
            onContinue = {},
            onEditNumber = {},
        )
    }
}
