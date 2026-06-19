package com.l2b.vendor.feature.onboarding.presentation.screen.signup

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import com.l2b.vendor.core.designsystem.components.control.L2BCheckbox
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.feature.onboarding.presentation.state.SignUpUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.SignUpViewModel

/**
 * Sign up (mobile) — 1× mockup spacing. Figma px → dp/sp.
 *
 * Asset [ic_signup_top_illustration] is 852×827 px → 279×271 dp at 1× width lock.
 */
private object SignUpLayout {
    val screenPaddingHorizontal = 24.dp
    val illustrationTop = 28.dp
    val illustrationWidth = 279.dp
    val illustrationHeight = 279.dp * 827f / 852f
    val gapIllustrationToTitle = 32.dp
    val gapTitleToSubtitle = 8.dp
    val gapSubtitleToFieldLabel = 32.dp
    val gapFieldLabelToInput = 8.dp
    val gapInputToTerms = 16.dp
    val termsTextStartPadding = 12.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
}

private object SignUpTypography {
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
    /** Sub Heading — 12px Regular (400), line height 100%, Neutral 1 */
    val subHeading = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 12.sp,
    )
    /** Input — 16px Medium */
    val input = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    )
    /** Placeholder — 16px Medium, Neutral 4 */
    val placeholder = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    )
    /** Terms — Sub Heading, Neutral 3 */
    val terms = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 12.sp,
    )
}

@Composable
fun SignUpScreen(
    onGetOtp: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SignUpViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SignUpContent(
        uiState = uiState,
        onMobileNumberChange = viewModel::onMobileNumberChange,
        onTermsAcceptedChange = viewModel::onTermsAcceptedChange,
        onGetOtp = { viewModel.onGetOtp(onGetOtp) },
        modifier = modifier,
    )
}

@Composable
private fun SignUpContent(
    uiState: SignUpUiState,
    onMobileNumberChange: (String) -> Unit,
    onTermsAcceptedChange: (Boolean) -> Unit,
    onGetOtp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        bottomBar = {
            L2BPrimaryButton(
                text = "Get OTP",
                onClick = onGetOtp,
                enabled = uiState.canGetOtp,
                loading = uiState.isLoading,
                contentColor = L2BColors.Neutral8,
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(
                        start = SignUpLayout.bottomBarPaddingHorizontal,
                        end = SignUpLayout.bottomBarPaddingHorizontal,
                        top = SignUpLayout.bottomBarPaddingTop,
                        bottom = SignUpLayout.bottomBarPaddingBottom,
                    ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = SignUpLayout.screenPaddingHorizontal),
        ) {
            Image(
                painter = painterResource(R.drawable.ic_signup_top_illustration),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = SignUpLayout.illustrationTop)
                    .size(
                        width = SignUpLayout.illustrationWidth,
                        height = SignUpLayout.illustrationHeight,
                    ),
                contentScale = ContentScale.Fit,
            )

            Text(
                text = "Sign up",
                style = SignUpTypography.title,
                color = L2BColors.Neutral1,
                modifier = Modifier.padding(top = SignUpLayout.gapIllustrationToTitle),
            )

            Text(
                text = "Start your journey as a machine owner, material supplier, or operator.",
                style = SignUpTypography.subtitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = SignUpLayout.gapTitleToSubtitle),
            )

            Text(
                text = "Mobile Number",
                style = SignUpTypography.subHeading,
                color = L2BColors.Neutral1,
                modifier = Modifier.padding(top = SignUpLayout.gapSubtitleToFieldLabel),
            )

            L2BOutlinedTextField(
                value = uiState.mobileNumber,
                onValueChange = onMobileNumberChange,
                placeholder = "Enter mobile number",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.padding(top = SignUpLayout.gapFieldLabelToInput),
            )

            TermsCheckboxRow(
                checked = uiState.termsAccepted,
                onCheckedChange = onTermsAcceptedChange,
                modifier = Modifier.padding(top = SignUpLayout.gapInputToTerms),
            )

            Spacer(modifier = Modifier.height(SignUpLayout.bottomBarPaddingTop))
        }
    }
}

@Composable
private fun TermsCheckboxRow(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        L2BCheckbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
        )
        Text(
            text = "I agree to the terms of service and privacy policy",
            style = SignUpTypography.terms,
            color = L2BColors.Neutral3,
            textAlign = TextAlign.Start,
            modifier = Modifier
                .padding(start = SignUpLayout.termsTextStartPadding)
                .weight(1f),
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun SignUpScreenPreview() {
    AppTheme {
        SignUpContent(
            uiState = SignUpUiState(),
            onMobileNumberChange = {},
            onTermsAcceptedChange = {},
            onGetOtp = {},
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun SignUpScreenFilledPreview() {
    AppTheme {
        SignUpContent(
            uiState = SignUpUiState(
                mobileNumber = "9876543210",
                termsAccepted = true,
            ),
            onMobileNumberChange = {},
            onTermsAcceptedChange = {},
            onGetOtp = {},
        )
    }
}
