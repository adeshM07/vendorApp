package com.l2b.vendor.core.designsystem.components.input

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun L2BOtpField(
    digits: List<String>,
    onDigitChange: (index: Int, value: String) -> Unit,
    modifier: Modifier = Modifier,
    digitCount: Int = 4,
    enabled: Boolean = true,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
    ) {
        repeat(digitCount) { index ->
            val value = digits.getOrElse(index) { "" }
            OutlinedTextField(
                value = value.take(1),
                onValueChange = { new ->
                    if (new.length <= 1 && (new.isEmpty() || new.all { it.isDigit() })) {
                        onDigitChange(index, new)
                    }
                },
                modifier = Modifier.size(L2BDimens.touchMin),
                enabled = enabled,
                singleLine = true,
                shape = L2BShapes.chip,
                textStyle = L2BTheme.typography.title.copy(textAlign = TextAlign.Center),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                ),
            )
        }
    }
}
