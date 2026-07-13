package com.l2b.vendor.core.designsystem.components.input

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FileUpload
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes

object L2BDocumentUploadDefaults {
    const val FILE_HINT = "( upto 6mb jpeg, pdf )"
}

private object L2BDocumentUploadLayout {
    val iconSize = 22.dp
}

/**
 * Tappable bordered row for document upload flows (KYC, machine docs, DL, etc.).
 *
 * @param label Primary label when empty, or fallback when [uploaded] and [uploadedLabel] is null.
 * @param uploadedLabel Optional text when uploaded (e.g. file name or "document uploaded" copy).
 * @param hint Shown inline after [label] when not [uploaded]; pass `null` to hide.
 */
@Composable
fun L2BDocumentUploadField(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    uploaded: Boolean = false,
    uploadedLabel: String? = null,
    hint: String? = L2BDocumentUploadDefaults.FILE_HINT,
    contentDescription: String? = null,
) {
    val displayText = when {
        uploaded && !uploadedLabel.isNullOrBlank() -> uploadedLabel
        else -> label
    }
    val labelColor = when {
        uploaded -> L2BColors.Success1
        else -> L2BColors.Neutral4
    }
    val borderColor = if (uploaded) L2BColors.Success1 else L2BColors.Neutral5
    val iconTint = if (uploaded) L2BColors.Success1 else L2BColors.Neutral3
    val showHint = !uploaded && !hint.isNullOrBlank()
    val displayTextContent = remember(displayText, showHint, hint, labelColor) {
        buildAnnotatedString {
            withStyle(
                SpanStyle(
                    fontFamily = ExoFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = labelColor,
                ),
            ) {
                append(displayText)
            }
            if (showHint) {
                append(" ")
                withStyle(
                    SpanStyle(
                        fontFamily = ExoFontFamily,
                        fontWeight = FontWeight.Normal,
                        fontSize = 12.sp,
                        color = L2BColors.Neutral4,
                    ),
                ) {
                    append(hint)
                }
            }
        }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(L2BDimens.inputFieldHeight)
            .clip(L2BShapes.inputField)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = borderColor,
                shape = L2BShapes.inputField,
            )
            .background(L2BColors.White)
            .clickable(onClick = onClick)
            .padding(L2BDimens.inputFieldPadding),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = displayTextContent,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .weight(1f)
                .padding(end = L2BDimens.inputFieldGap),
        )
        Icon(
            imageVector = Icons.Outlined.FileUpload,
            contentDescription = contentDescription ?: label,
            tint = iconTint,
            modifier = Modifier.size(L2BDocumentUploadLayout.iconSize),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun L2BDocumentUploadFieldEmptyPreview() {
    AppTheme {
        L2BDocumentUploadField(
            label = "Upload PAN Card *",
            onClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun L2BDocumentUploadFieldUploadedPreview() {
    AppTheme {
        L2BDocumentUploadField(
            label = "Upload Aadhar Card *",
            uploaded = true,
            uploadedLabel = "aadhar_front.pdf",
            onClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
