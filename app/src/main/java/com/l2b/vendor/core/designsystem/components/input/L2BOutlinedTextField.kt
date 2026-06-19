package com.l2b.vendor.core.designsystem.components.input

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val L2BInputTextStyle = TextStyle(
    fontFamily = ExoFontFamily,
    fontWeight = FontWeight.Medium,
    fontSize = 16.sp,
    lineHeight = 22.sp,
    color = L2BColors.Neutral1,
)

private val L2BInputPlaceholderStyle = TextStyle(
    fontFamily = ExoFontFamily,
    fontWeight = FontWeight.Medium,
    fontSize = 16.sp,
    lineHeight = 22.sp,
    color = L2BColors.Neutral4,
)

/**
 * Standard outlined input — Figma: Fill width, 44dp height, 8dp radius,
 * 0.5dp border, 10dp padding. Uses [L2BColors] only.
 */
@Composable
fun L2BOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    singleLine: Boolean = true,
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        enabled = enabled,
        singleLine = singleLine,
        textStyle = L2BInputTextStyle,
        keyboardOptions = keyboardOptions,
        cursorBrush = SolidColor(L2BColors.Primary1),
        modifier = modifier
            .fillMaxWidth()
            .height(L2BDimens.inputFieldHeight)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
                shape = L2BShapes.inputField,
            )
            .background(L2BColors.White, L2BShapes.inputField)
            .padding(L2BDimens.inputFieldPadding),
        decorationBox = { innerTextField ->
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.CenterStart,
            ) {
                if (value.isEmpty()) {
                    Text(
                        text = placeholder,
                        style = L2BInputPlaceholderStyle,
                    )
                }
                innerTextField()
            }
        },
    )
}

/** Spacer/gap between stacked form fields — Figma gap 10px */
val L2BInputFieldGap = L2BDimens.inputFieldGap
