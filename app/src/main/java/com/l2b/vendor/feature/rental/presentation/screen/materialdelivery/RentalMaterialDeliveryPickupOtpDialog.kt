package com.l2b.vendor.feature.rental.presentation.screen.materialdelivery

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BOtpField
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.presentation.state.RentalMaterialDeliveryActiveOrderDetailUiState

@Composable
fun RentalMaterialDeliveryPickupOtpDialog(
    otpDigits: List<String>,
    onDigitChange: (index: Int, value: String) -> Unit,
    onConfirmPickupClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    confirmEnabled: Boolean = false,
    isLoading: Boolean = false,
    errorMessage: String? = null,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false,
        ),
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(L2BColors.Black.copy(alpha = 0.45f)),
            contentAlignment = Alignment.Center,
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = L2BDimens.screenPadding),
                shape = RoundedCornerShape(L2BDimens.spacingMd),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = L2BDimens.spacingXl,
                            vertical = L2BDimens.spacingXl,
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Enter Pickup OTP",
                        style = L2BTheme.typography.title.copy(fontSize = 20.sp),
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = "Enter the OTP provided by the vendor to confirm material pickup.",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral3,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = L2BDimens.spacingSm),
                    )
                    L2BOtpField(
                        digits = otpDigits,
                        onDigitChange = onDigitChange,
                        digitCount = RentalMaterialDeliveryActiveOrderDetailUiState.OTP_DIGIT_COUNT,
                        enabled = !isLoading,
                        modifier = Modifier.padding(top = L2BDimens.spacingLg),
                    )
                    errorMessage?.let { message ->
                        Text(
                            text = message,
                            style = L2BTheme.typography.subTitle,
                            color = L2BColors.Danger1,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = L2BDimens.spacingSm),
                        )
                    }
                    L2BPrimaryButton(
                        text = "Confirm Pickup",
                        onClick = onConfirmPickupClick,
                        enabled = confirmEnabled,
                        loading = isLoading,
                        containerColor = L2BColors.Primary2,
                        contentColor = L2BColors.Neutral2,
                        modifier = Modifier.padding(top = L2BDimens.spacingLg),
                    )
                }
            }
        }
    }
}
