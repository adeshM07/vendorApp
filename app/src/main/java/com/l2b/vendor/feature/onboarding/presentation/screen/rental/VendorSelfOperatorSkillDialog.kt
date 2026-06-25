package com.l2b.vendor.feature.onboarding.presentation.screen.rental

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors

private object SelfOperatorSkillDialogLayout {
    val cardPaddingHorizontal = 24.dp
    val cardPaddingVertical = 24.dp
    val cardCorner = 16.dp
    val gapTitleToMessage = 8.dp
    val gapMessageToButtons = 24.dp
    val buttonGap = 12.dp
    val buttonCorner = 5.dp
    val buttonMinHeight = 48.dp
    val buttonPaddingHorizontal = 8.dp
    val buttonPaddingVertical = 10.dp
}

private object SelfOperatorSkillDialogTypography {
    val title = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
    )
    val message = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val button = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.sp,
        lineHeight = 14.sp,
    )
}

@Composable
fun VendorSelfOperatorSkillDialog(
    onNoSkill: () -> Unit,
    onHasSkill: () -> Unit,
) {
    val buttonShape = RoundedCornerShape(SelfOperatorSkillDialogLayout.buttonCorner)
    val buttonContentPadding = PaddingValues(
        horizontal = SelfOperatorSkillDialogLayout.buttonPaddingHorizontal,
        vertical = SelfOperatorSkillDialogLayout.buttonPaddingVertical,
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
                shape = RoundedCornerShape(SelfOperatorSkillDialogLayout.cardCorner),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier.padding(
                        horizontal = SelfOperatorSkillDialogLayout.cardPaddingHorizontal,
                        vertical = SelfOperatorSkillDialogLayout.cardPaddingVertical,
                    ),
                ) {
                    Text(
                        text = "Will you be the operator / driver?",
                        style = SelfOperatorSkillDialogTypography.title,
                        color = L2BColors.Neutral1,
                    )
                    Text(
                        text = "Add your skills to assign yourself as the operator.",
                        style = SelfOperatorSkillDialogTypography.message,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = SelfOperatorSkillDialogLayout.gapTitleToMessage),
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = SelfOperatorSkillDialogLayout.gapMessageToButtons),
                    ) {
                        OutlinedButton(
                            onClick = onNoSkill,
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = SelfOperatorSkillDialogLayout.buttonMinHeight)
                                .padding(end = SelfOperatorSkillDialogLayout.buttonGap / 2),
                            shape = buttonShape,
                            border = BorderStroke(1.dp, L2BColors.Primary1),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = L2BColors.White,
                                contentColor = L2BColors.Neutral2,
                            ),
                            contentPadding = buttonContentPadding,
                        ) {
                            Text(
                                text = "No, I don't have the skill",
                                style = SelfOperatorSkillDialogTypography.button,
                                color = L2BColors.Neutral2,
                                maxLines = 2,
                            )
                        }
                        Button(
                            onClick = onHasSkill,
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = SelfOperatorSkillDialogLayout.buttonMinHeight)
                                .padding(start = SelfOperatorSkillDialogLayout.buttonGap / 2),
                            shape = buttonShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = L2BColors.Primary2,
                                contentColor = L2BColors.Neutral2,
                            ),
                            contentPadding = buttonContentPadding,
                        ) {
                            Text(
                                text = "Yes, I have the skill",
                                style = SelfOperatorSkillDialogTypography.button,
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
private fun VendorSelfOperatorSkillDialogPreview() {
    AppTheme {
        VendorSelfOperatorSkillDialog(
            onNoSkill = {},
            onHasSkill = {},
        )
    }
}
