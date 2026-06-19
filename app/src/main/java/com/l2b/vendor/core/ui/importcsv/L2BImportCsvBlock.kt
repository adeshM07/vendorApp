package com.l2b.vendor.core.ui.importcsv

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.button.L2BTextButton
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun L2BImportCsvBlock(
    onBrowseClick: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Import CSV",
    hint: String = "Drag and drop or browse your file",
    sampleLinkLabel: String? = "Download sample CSV",
    onSampleLinkClick: (() -> Unit)? = null,
) {
    val outlineColor = MaterialTheme.colorScheme.outline
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .drawBehind {
                val stroke = Stroke(
                    width = 2.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f)),
                )
                drawRoundRect(
                    color = outlineColor,
                    style = stroke,
                    cornerRadius = CornerRadius(16.dp.toPx()),
                )
            },
        shape = L2BShapes.card,
        color = MaterialTheme.colorScheme.surface,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(L2BDimens.spacingXl),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(
                imageVector = Icons.Default.UploadFile,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = title,
                style = L2BTheme.typography.title,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = L2BDimens.spacingMd),
            )
            Text(
                text = hint,
                style = L2BTheme.typography.subTitle,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = L2BDimens.spacingXs),
            )
            L2BOutlinedButton(
                text = "Browse",
                onClick = onBrowseClick,
                modifier = Modifier.padding(top = L2BDimens.spacingLg),
            )
            if (sampleLinkLabel != null && onSampleLinkClick != null) {
                L2BTextButton(
                    text = sampleLinkLabel,
                    onClick = onSampleLinkClick,
                    modifier = Modifier.padding(top = L2BDimens.spacingSm),
                )
            }
        }
    }
}
