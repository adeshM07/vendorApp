package com.l2b.vendor.core.designsystem.components.input

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes

/**
 * OTP digit inputs — 48×48 dp boxes, 8 dp corner radius, [digitSpacing] between boxes (default 12 dp / 12 px @ 1×).
 * Uses one hidden field so the cursor advances naturally as digits are entered.
 */
@Composable
fun L2BOtpField(
    digits: List<String>,
    onDigitChange: (index: Int, value: String) -> Unit,
    modifier: Modifier = Modifier,
    digitCount: Int = 4,
    enabled: Boolean = true,
    digitSpacing: Dp = L2BDimens.otpDigitSpacing,
    requestInitialFocus: Boolean = true,
) {
    val digitStyle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        textAlign = TextAlign.Center,
        color = L2BColors.Neutral1,
    )
    val focusRequester = remember { FocusRequester() }
    var isFieldFocused by remember { mutableStateOf(false) }

    val otpText = buildString {
        for (index in 0 until digitCount) {
            append(digits.getOrElse(index) { "" }.take(1))
        }
    }
    val activeBoxIndex = otpText.length.coerceIn(0, digitCount - 1)
    val rowWidth = L2BDimens.otpDigitSize * digitCount + digitSpacing * (digitCount - 1)

    if (requestInitialFocus) {
        LaunchedEffect(Unit) {
            focusRequester.requestFocus()
        }
    }

    fun applyOtpText(text: String) {
        val filtered = text.filter(Char::isDigit).take(digitCount)
        for (index in 0 until digitCount) {
            val char = filtered.getOrNull(index)?.toString() ?: ""
            if (digits.getOrElse(index) { "" } != char) {
                onDigitChange(index, char)
            }
        }
    }

    Box(
        modifier = modifier
            .width(rowWidth)
            .height(L2BDimens.otpDigitSize),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(digitSpacing),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            repeat(digitCount) { index ->
                val digit = digits.getOrElse(index) { "" }.take(1)
                val isActive = isFieldFocused && index == activeBoxIndex
                val borderColor = if (isActive) L2BColors.Primary1 else L2BColors.Neutral5

                Box(
                    modifier = Modifier
                        .size(L2BDimens.otpDigitSize)
                        .background(L2BColors.White, L2BShapes.otpDigit)
                        .border(
                            width = 1.dp,
                            color = borderColor,
                            shape = L2BShapes.otpDigit,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    if (digit.isNotEmpty()) {
                        Text(
                            text = digit,
                            style = digitStyle,
                        )
                    }
                }
            }
        }

        BasicTextField(
            value = TextFieldValue(
                text = otpText,
                selection = TextRange(otpText.length),
            ),
            onValueChange = { newValue ->
                applyOtpText(newValue.text)
            },
            enabled = enabled,
            singleLine = true,
            textStyle = digitStyle.copy(color = Color.Transparent),
            cursorBrush = SolidColor(Color.Transparent),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            modifier = Modifier
                .matchParentSize()
                .alpha(0f)
                .focusRequester(focusRequester)
                .onFocusChanged { isFieldFocused = it.isFocused },
        )
    }
}
