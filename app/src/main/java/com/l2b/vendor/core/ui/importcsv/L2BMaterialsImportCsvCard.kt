package com.l2b.vendor.core.ui.importcsv

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors

private object MaterialsImportCsvCardLayout {
    val cardCorner = 12.dp
    val cardPadding = 16.dp
    val gapHeaderToBody = 12.dp
    val gapBodyToButton = 16.dp
    val gapButtonToHint = 8.dp
    val gapHintToLink = 8.dp
    val buttonCorner = 5.dp
}

private object MaterialsImportCsvCardTypography {
    val sectionTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val instruction = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val fileName = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val formatHint = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        lineHeight = 14.sp,
        textAlign = TextAlign.Center,
    )
    val sampleLink = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        textDecoration = TextDecoration.Underline,
    )
    val importButton = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
}

/** Collapsible Import CSV card for Materials Vendor Inventory (FR-MAT-008). */
@Composable
fun L2BMaterialsImportCsvCard(
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onImportClick: () -> Unit,
    onDownloadSampleClick: () -> Unit,
    modifier: Modifier = Modifier,
    selectedFileName: String? = null,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(MaterialsImportCsvCardLayout.cardCorner),
        color = L2BColors.Neutral7,
    ) {
        Column(modifier = Modifier.padding(MaterialsImportCsvCardLayout.cardPadding)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onExpandedChange(!expanded) },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Import CSV",
                    style = MaterialsImportCsvCardTypography.sectionTitle,
                    color = L2BColors.Neutral1,
                    modifier = Modifier.weight(1f),
                )
                Icon(
                    imageVector = if (expanded) {
                        Icons.Default.KeyboardArrowUp
                    } else {
                        Icons.Default.KeyboardArrowDown
                    },
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = L2BColors.Neutral2,
                )
            }

            if (expanded) {
                Text(
                    text = "Please Import your Inventory CSV. You can download a sample template " +
                        "below to ensure your data is formatted correctly.",
                    style = MaterialsImportCsvCardTypography.instruction,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(top = MaterialsImportCsvCardLayout.gapHeaderToBody),
                )

                selectedFileName?.let { fileName ->
                    Text(
                        text = fileName,
                        style = MaterialsImportCsvCardTypography.fileName,
                        color = L2BColors.Neutral1,
                        modifier = Modifier.padding(top = MaterialsImportCsvCardLayout.gapBodyToButton),
                    )
                }

                OutlinedButton(
                    onClick = onImportClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = MaterialsImportCsvCardLayout.gapBodyToButton),
                    shape = RoundedCornerShape(MaterialsImportCsvCardLayout.buttonCorner),
                    border = BorderStroke(1.dp, L2BColors.Primary1),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = L2BColors.White,
                        contentColor = L2BColors.Primary1,
                    ),
                ) {
                    Text(
                        text = "Import CSV",
                        style = MaterialsImportCsvCardTypography.importButton,
                        color = L2BColors.Primary1,
                    )
                }

                Text(
                    text = "Accepts .csv, .txt, and .xls",
                    style = MaterialsImportCsvCardTypography.formatHint,
                    color = L2BColors.Neutral3,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = MaterialsImportCsvCardLayout.gapButtonToHint),
                )

                Text(
                    text = "Download a sample CSV",
                    style = MaterialsImportCsvCardTypography.sampleLink,
                    color = L2BColors.Success1,
                    modifier = Modifier
                        .padding(top = MaterialsImportCsvCardLayout.gapHintToLink)
                        .clickable(onClick = onDownloadSampleClick),
                )
            }
        }
    }
}
