package com.l2b.vendor.feature.onboarding.presentation.screen.rental

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors

object OnboardingSuccessDialogTitles {
    const val MACHINE = "Congrats! Machine successfully added"
    const val SKILLS = "Congrats! Skills successfully added"
    const val MATERIALS_PROFILE = "Profile details saved"
}

private object MachineSuccessDialogLayout {
    val cardPaddingHorizontal = 32.dp
    val cardPaddingVertical = 32.dp
    val cardCorner = 16.dp
    val successIconSize = 90.dp
    val gapIconToTitle = 16.dp
    val gapTitleToMessage = 8.dp
    val gapMessageToButtons = 24.dp
    val buttonGap = 12.dp
    val buttonCorner = 5.dp
    val buttonMinHeight = 48.dp
    val buttonPaddingHorizontal = 8.dp
    val buttonPaddingVertical = 10.dp
}

private object MachineSuccessDialogTypography {
    val title = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.sp,
        textAlign = TextAlign.Center,
    )
    val message = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        textAlign = TextAlign.Center,
    )
    val button = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        textAlign = TextAlign.Center,
    )
}

@Composable
fun MachineSuccessfullyAddedDialog(
    onSkip: () -> Unit,
    onCompleteKyc: () -> Unit,
    title: String = OnboardingSuccessDialogTitles.MACHINE,
) {
    val buttonShape = RoundedCornerShape(MachineSuccessDialogLayout.buttonCorner)
    val buttonContentPadding = PaddingValues(
        horizontal = MachineSuccessDialogLayout.buttonPaddingHorizontal,
        vertical = MachineSuccessDialogLayout.buttonPaddingVertical,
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
                shape = RoundedCornerShape(MachineSuccessDialogLayout.cardCorner),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = MachineSuccessDialogLayout.cardPaddingHorizontal,
                            vertical = MachineSuccessDialogLayout.cardPaddingVertical,
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_machine_success_check),
                        contentDescription = null,
                        modifier = Modifier.size(MachineSuccessDialogLayout.successIconSize),
                        contentScale = ContentScale.Fit,
                    )
                    Text(
                        text = title,
                        style = MachineSuccessDialogTypography.title,
                        color = L2BColors.Neutral1,
                        modifier = Modifier.padding(top = MachineSuccessDialogLayout.gapIconToTitle),
                    )
                    Text(
                        text = "For seamless payments and withdrawals, please complete your KYC.",
                        style = MachineSuccessDialogTypography.message,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = MachineSuccessDialogLayout.gapTitleToMessage),
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = MachineSuccessDialogLayout.gapMessageToButtons),
                    ) {
                        OutlinedButton(
                            onClick = onSkip,
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = MachineSuccessDialogLayout.buttonMinHeight)
                                .padding(end = MachineSuccessDialogLayout.buttonGap / 2),
                            shape = buttonShape,
                            border = BorderStroke(1.dp, L2BColors.Primary1),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = L2BColors.White,
                                contentColor = L2BColors.Neutral2,
                            ),
                            contentPadding = buttonContentPadding,
                        ) {
                            Text(
                                text = "Skip",
                                style = MachineSuccessDialogTypography.button,
                                color = L2BColors.Neutral2,
                            )
                        }
                        Button(
                            onClick = onCompleteKyc,
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = MachineSuccessDialogLayout.buttonMinHeight)
                                .padding(start = MachineSuccessDialogLayout.buttonGap / 2),
                            shape = buttonShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = L2BColors.Primary2,
                                contentColor = L2BColors.Neutral2,
                            ),
                            contentPadding = buttonContentPadding,
                        ) {
                            Text(
                                text = "Complete KYC",
                                style = MachineSuccessDialogTypography.button,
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

@Preview
@Composable
private fun MachineSuccessfullyAddedDialogPreview() {
    AppTheme {
        MachineSuccessfullyAddedDialog(
            title = OnboardingSuccessDialogTitles.SKILLS,
            onSkip = {},
            onCompleteKyc = {},
        )
    }
}
