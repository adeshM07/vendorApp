package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.components.sheet.L2BBottomSheetHeader
import com.l2b.vendor.core.designsystem.components.sheet.L2BModalBottomSheet
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderOtpMode
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderOtpSheetState
import com.l2b.vendor.feature.materials.presentation.state.sheetTitle

/** FR-MAT-013 — customer start / end OTP entry bottom sheet. */
@Composable
fun MaterialsOrderOtpBottomSheet(
    sheetState: MaterialsOrderOtpSheetState?,
    onDismiss: () -> Unit,
    onOtpChange: (String) -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state = sheetState ?: return

    L2BModalBottomSheet(
        visible = true,
        onDismiss = onDismiss,
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(bottom = L2BDimens.spacingXl),
        ) {
            L2BBottomSheetHeader(title = state.mode.sheetTitle())
            Column(modifier = Modifier.padding(horizontal = L2BDimens.screenPadding)) {
                L2BOutlinedTextField(
                    value = state.otp,
                    onValueChange = onOtpChange,
                    placeholder = "Enter OTP",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    modifier = Modifier.fillMaxWidth(),
                )
                state.errorMessage?.let { message ->
                    Text(
                        text = message,
                        style = L2BTheme.typography.subHeading,
                        color = L2BColors.Danger1,
                        modifier = Modifier.padding(top = L2BDimens.spacingSm),
                    )
                }
                L2BPrimaryButton(
                    text = "Continue",
                    onClick = onContinue,
                    enabled = state.canContinue,
                    containerColor = L2BColors.Primary2,
                    contentColor = L2BColors.Neutral1,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = L2BDimens.spacingLg),
                )
            }
        }
    }
}

@Preview
@Composable
private fun MaterialsOrderOtpBottomSheetPreview() {
    AppTheme {
        MaterialsOrderOtpBottomSheet(
            sheetState = MaterialsOrderOtpSheetState(
                orderId = "act-1",
                mode = MaterialsOrderOtpMode.Completion,
            ),
            onDismiss = {},
            onOtpChange = {},
            onContinue = {},
        )
    }
}
