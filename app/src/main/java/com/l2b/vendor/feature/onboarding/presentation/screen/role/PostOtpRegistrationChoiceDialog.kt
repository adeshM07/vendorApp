package com.l2b.vendor.feature.onboarding.presentation.screen.role

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors

private object PostOtpDialogLayout {
    val cardPaddingHorizontal = 32.dp
    val cardPaddingVertical = 32.dp
    val cardCorner = 16.dp
    val gapTitleToMessage = 8.dp
    val gapMessageToButtons = 24.dp
    val buttonGap = 12.dp
    val buttonCorner = 5.dp
    val buttonMinHeight = 48.dp
    val buttonPaddingHorizontal = 8.dp
    val buttonPaddingVertical = 10.dp
}

private object PostOtpDialogTypography {
    val title = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 26.sp,
    )
    val message = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    /** 9px SemiBold (600) */
    val button = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.sp,
        lineHeight = 9.sp,
        textAlign = TextAlign.Center,
    )
}

@Composable
fun PostOtpRegistrationChoiceDialog(
    onRegisterYourself: () -> Unit,
    onContactUsToRegister: () -> Unit,
) {
    val buttonShape = RoundedCornerShape(PostOtpDialogLayout.buttonCorner)
    val buttonContentPadding = PaddingValues(
        horizontal = PostOtpDialogLayout.buttonPaddingHorizontal,
        vertical = PostOtpDialogLayout.buttonPaddingVertical,
    )

    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false,
        ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(L2BColors.Black.copy(alpha = 0.45f)),
            contentAlignment = Alignment.Center,
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(PostOtpDialogLayout.cardCorner),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier.padding(
                        horizontal = PostOtpDialogLayout.cardPaddingHorizontal,
                        vertical = PostOtpDialogLayout.cardPaddingVertical,
                    ),
                ) {
                    Text(
                        text = "Sign Up Completed",
                        style = PostOtpDialogTypography.title,
                        color = L2BColors.Neutral1,
                    )
                    Text(
                        text = "Register easily yourself, or contact us for assistance.",
                        style = PostOtpDialogTypography.message,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = PostOtpDialogLayout.gapTitleToMessage),
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = PostOtpDialogLayout.gapMessageToButtons),
                    ) {
                        OutlinedButton(
                            onClick = onContactUsToRegister,
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = PostOtpDialogLayout.buttonMinHeight)
                                .padding(end = PostOtpDialogLayout.buttonGap / 2),
                            shape = buttonShape,
                            border = BorderStroke(1.dp, L2BColors.Primary1),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = L2BColors.White,
                                contentColor = L2BColors.Neutral2,
                            ),
                            contentPadding = buttonContentPadding,
                        ) {
                            Text(
                                text = "Contact us to Register",
                                style = PostOtpDialogTypography.button,
                                color = L2BColors.Neutral2,
                                maxLines = 2,
                            )
                        }
                        Button(
                            onClick = onRegisterYourself,
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = PostOtpDialogLayout.buttonMinHeight)
                                .padding(start = PostOtpDialogLayout.buttonGap / 2),
                            shape = buttonShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = L2BColors.Primary2,
                                contentColor = L2BColors.Neutral2,
                            ),
                            contentPadding = buttonContentPadding,
                        ) {
                            Text(
                                text = "Register Yourself",
                                style = PostOtpDialogTypography.button,
                                color = L2BColors.Neutral2,
                                maxLines = 2,
                            )
                        }
                    }
                }
            }
        }
    }
}
