package com.l2b.vendor.core.ui.sheet

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.l2b.vendor.core.designsystem.components.sheet.L2BBottomSheetHeader
import com.l2b.vendor.core.designsystem.components.sheet.L2BModalBottomSheet
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun OdometerLogsBottomSheet(
    visible: Boolean,
    logGroups: List<OdometerLogDateGroup>,
    onDismiss: () -> Unit,
    onDownloadLogsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BModalBottomSheet(
        visible = visible,
        onDismiss = onDismiss,
        modifier = modifier,
        skipPartiallyExpanded = false,
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            L2BBottomSheetHeader(
                title = "Odometer Logs",
                actionLabel = "Download Logs",
                onActionClick = onDownloadLogsClick,
            )
            LazyColumn(
                contentPadding = PaddingValues(
                    start = L2BDimens.screenPadding,
                    end = L2BDimens.screenPadding,
                    bottom = L2BDimens.spacingXl,
                ),
            ) {
                logGroups.forEach { group ->
                    item(key = "date-${group.dateLabel}") {
                        Text(
                            text = group.dateLabel,
                            style = L2BTheme.typography.subHeading,
                            color = L2BColors.Neutral1,
                            modifier = Modifier.padding(
                                top = L2BDimens.spacingMd,
                                bottom = L2BDimens.spacingSm,
                            ),
                        )
                    }
                    items(
                        items = group.entries,
                        key = { it.id },
                    ) { entry ->
                        OdometerLogEntryRow(entry = entry)
                    }
                }
            }
        }
    }
}

@Composable
private fun OdometerLogEntryRow(
    entry: OdometerLogEntry,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = L2BDimens.spacingSm),
        verticalAlignment = Alignment.Top,
    ) {
        Image(
            painter = painterResource(entry.thumbnailRes),
            contentDescription = null,
            modifier = Modifier
                .size(L2BDimens.detailPhotoThumbnailSize)
                .clip(RoundedCornerShape(L2BDimens.spacingSm)),
            contentScale = ContentScale.Crop,
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = L2BDimens.spacingMd),
        ) {
            Text(
                text = entry.eventLabel,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
            )
            Text(
                text = entry.readingValue,
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral1,
                modifier = Modifier.padding(top = L2BDimens.spacingXs),
            )
        }
        if (entry.reason != null) {
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier.padding(start = L2BDimens.spacingSm),
            ) {
                Text(
                    text = "Reason",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.End,
                )
                Text(
                    text = entry.reason,
                    style = L2BTheme.typography.subHeading,
                    color = L2BColors.Neutral1,
                    textAlign = TextAlign.End,
                    modifier = Modifier.padding(top = L2BDimens.spacingXs),
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun OdometerLogsBottomSheetPreview() {
    AppTheme {
        OdometerLogsBottomSheet(
            visible = true,
            logGroups = OdometerLogSamples.defaultLogGroups(),
            onDismiss = {},
            onDownloadLogsClick = {},
        )
    }
}
