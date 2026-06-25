package com.l2b.vendor.core.designsystem.components.input

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.domain.validation.UpiIdValidationState
import com.l2b.vendor.core.domain.validation.UpiIdValidator

private val upiFieldTextStyle = TextStyle(
    fontFamily = ExoFontFamily,
    fontWeight = FontWeight.Medium,
    fontSize = 16.sp,
    lineHeight = 22.sp,
    color = L2BColors.Neutral1,
)

private val upiFieldPlaceholderStyle = TextStyle(
    fontFamily = ExoFontFamily,
    fontWeight = FontWeight.Medium,
    fontSize = 16.sp,
    lineHeight = 22.sp,
    color = L2BColors.Neutral4,
)

/**
 * UPI ID (VPA) field with inline validation badge — shared across vendor, operator, and materials KYC.
 *
 * - Valid: green circular badge with checkmark (e.g. Samadhan@okicici)
 * - Invalid: red warning badge (e.g. numeric-only input)
 */
@Composable
fun L2BUpiIdTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "UPI Id",
    enabled: Boolean = true,
) {
    val validation = UpiIdValidator.validationState(value)
    val trailingPadding = if (validation == UpiIdValidationState.Empty) {
        L2BDimens.inputFieldPadding
    } else {
        L2BDimens.inputFieldPadding + 36.dp
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(L2BDimens.inputFieldHeight)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
                shape = L2BShapes.inputField,
            )
            .background(L2BColors.White, L2BShapes.inputField),
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            enabled = enabled,
            singleLine = true,
            textStyle = upiFieldTextStyle,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
            cursorBrush = SolidColor(L2BColors.Primary1),
            modifier = Modifier
                .fillMaxWidth()
                .height(L2BDimens.inputFieldHeight)
                .padding(
                    start = L2BDimens.inputFieldPadding,
                    end = trailingPadding,
                    top = L2BDimens.inputFieldPadding,
                    bottom = L2BDimens.inputFieldPadding,
                ),
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = upiFieldPlaceholderStyle,
                        )
                    }
                    innerTextField()
                }
            },
        )
        when (validation) {
            UpiIdValidationState.Valid -> {
                L2BUpiIdValidBadge(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = L2BDimens.inputFieldPadding),
                )
            }
            UpiIdValidationState.Invalid -> {
                L2BUpiIdInvalidBadge(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = L2BDimens.inputFieldPadding),
                )
            }
            UpiIdValidationState.Empty -> Unit
        }
    }
}

@Composable
private fun L2BUpiIdValidBadge(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(24.dp)
            .clip(CircleShape)
            .background(L2BColors.Success1),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Default.Check,
            contentDescription = "Valid UPI ID",
            tint = L2BColors.White,
            modifier = Modifier.size(14.dp),
        )
    }
}

@Composable
private fun L2BUpiIdInvalidBadge(modifier: Modifier = Modifier) {
    Icon(
        imageVector = Icons.Default.Warning,
        contentDescription = "Invalid UPI ID",
        tint = L2BColors.Danger1,
        modifier = modifier.size(24.dp),
    )
}
