package com.l2b.vendor.feature.materials.presentation.screen.taxation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BSemantic
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.sheet.DateRangeBottomSheet
import com.l2b.vendor.feature.materials.data.mock.MaterialsTaxationMockData
import com.l2b.vendor.feature.materials.presentation.state.MaterialsTaxationHistoryItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsTaxationHistoryStatus
import com.l2b.vendor.feature.materials.presentation.state.MaterialsTaxationInfoCard
import com.l2b.vendor.feature.materials.presentation.state.MaterialsTaxationReportAction
import com.l2b.vendor.feature.materials.presentation.state.MaterialsVendorTaxationUiState
import com.l2b.vendor.feature.materials.presentation.viewmodel.MaterialsVendorTaxationViewModel
import java.time.LocalDate

private object TaxationLayout {
    val screenPadding = 16.dp
    val sectionGap = 16.dp
    val documentColumnWeight = 1.7f
    val reportsColumnWeight = 1f
    val rowDividerVerticalInset = 12.dp
}

private data class TaxationDateSheetState(
    val action: MaterialsTaxationReportAction,
    val primaryActionLabel: String,
)

@Composable
fun MaterialsVendorTaxationScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MaterialsVendorTaxationViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MaterialsVendorTaxationContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onReportActionConfirmed = viewModel::onReportActionConfirmed,
        modifier = modifier,
    )
}

@Composable
private fun MaterialsVendorTaxationContent(
    uiState: MaterialsVendorTaxationUiState,
    onBackClick: () -> Unit,
    onReportActionConfirmed: (MaterialsTaxationReportAction, LocalDate, LocalDate) -> Unit,
    modifier: Modifier = Modifier,
) {
    var dateSheetState by remember { mutableStateOf<TaxationDateSheetState?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(L2BColors.White)
            .navigationBarsPadding(),
    ) {
        L2BTopBar(
            title = "Taxation",
            onBackClick = onBackClick,
            containerColor = L2BColors.White,
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = TaxationLayout.screenPadding,
                end = TaxationLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingXl,
            ),
            verticalArrangement = Arrangement.spacedBy(TaxationLayout.sectionGap),
        ) {
            items(
                items = uiState.infoCards,
                key = { it.id },
            ) { card ->
                MaterialsTaxationInfoCardBlock(
                    card = card,
                    onActionClick = {
                        dateSheetState = TaxationDateSheetState(
                            action = card.action,
                            primaryActionLabel = card.actionLabel,
                        )
                    },
                )
            }
            item {
                MaterialsTaxationHistoryTable(
                    items = uiState.historyItems,
                    onDownloadClick = { _ ->
                        dateSheetState = TaxationDateSheetState(
                            action = MaterialsTaxationReportAction.DownloadReport,
                            primaryActionLabel = "Download Report",
                        )
                    },
                )
            }
        }
    }

    val sheetState = dateSheetState
    DateRangeBottomSheet(
        visible = sheetState != null,
        onDismiss = { dateSheetState = null },
        primaryActionLabel = sheetState?.primaryActionLabel ?: "Download Report",
        onDownload = { startDate, endDate ->
            sheetState?.let { state ->
                onReportActionConfirmed(state.action, startDate, endDate)
            }
            dateSheetState = null
        },
    )
}

@Composable
private fun MaterialsTaxationInfoCardBlock(
    card: MaterialsTaxationInfoCard,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        Text(
            text = card.title,
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        Text(
            text = card.description,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral2,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        Text(
            text = card.actionLabel,
            style = L2BTheme.typography.subTitle.copy(
                fontWeight = FontWeight.Medium,
                textDecoration = TextDecoration.Underline,
            ),
            color = L2BSemantic.success,
            modifier = Modifier
                .padding(top = L2BDimens.spacingMd)
                .clickable(onClick = onActionClick),
        )
    }
}

@Composable
private fun MaterialsTaxationHistoryTable(
    items: List<MaterialsTaxationHistoryItem>,
    onDownloadClick: (MaterialsTaxationHistoryItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(
        modifier = modifier,
        contentPadding = PaddingValues(0.dp),
    ) {
        MaterialsTaxationHistoryTableHeader()
        HorizontalDivider(
            thickness = L2BDimens.inputFieldBorder,
            color = L2BColors.Neutral5,
        )
        items.forEachIndexed { index, item ->
            MaterialsTaxationHistoryRow(
                item = item,
                onDownloadClick = { onDownloadClick(item) },
            )
            if (index < items.lastIndex) {
                HorizontalDivider(
                    thickness = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                )
            }
        }
    }
}

@Composable
private fun MaterialsTaxationHistoryTableHeader() {
    MaterialsTaxationTableRow(
        documentContent = {
            Text(
                text = "Document Name",
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                textAlign = TextAlign.Center,
            )
        },
        reportsContent = {
            Text(
                text = "Reports",
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                textAlign = TextAlign.Center,
            )
        },
    )
}

@Composable
private fun MaterialsTaxationHistoryRow(
    item: MaterialsTaxationHistoryItem,
    onDownloadClick: () -> Unit,
) {
    MaterialsTaxationTableRow(
        documentContent = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = item.documentName,
                    style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
                    color = L2BColors.Neutral1,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = item.dateRangeLabel,
                    style = L2BTheme.typography.subHeading,
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = L2BDimens.spacingXs),
                )
            }
        },
        reportsContent = {
            when (item.status) {
                MaterialsTaxationHistoryStatus.DownloadAvailable -> {
                    Text(
                        text = "Download Report",
                        style = L2BTheme.typography.subTitle.copy(
                            fontWeight = FontWeight.Medium,
                            textDecoration = TextDecoration.Underline,
                        ),
                        color = L2BSemantic.success,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.clickable(onClick = onDownloadClick),
                    )
                }
                MaterialsTaxationHistoryStatus.RequestPending -> {
                    Text(
                        text = "Request Pending",
                        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
                        color = L2BSemantic.warning,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        },
    )
}

@Composable
private fun MaterialsTaxationTableRow(
    documentContent: @Composable () -> Unit,
    reportsContent: @Composable () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .weight(TaxationLayout.documentColumnWeight)
                .fillMaxHeight()
                .padding(
                    horizontal = L2BDimens.cardPadding,
                    vertical = L2BDimens.spacingMd,
                ),
            contentAlignment = Alignment.Center,
        ) {
            documentContent()
        }
        VerticalDivider(
            modifier = Modifier
                .fillMaxHeight()
                .padding(vertical = TaxationLayout.rowDividerVerticalInset),
            thickness = L2BDimens.inputFieldBorder,
            color = L2BColors.Neutral5,
        )
        Box(
            modifier = Modifier
                .weight(TaxationLayout.reportsColumnWeight)
                .fillMaxHeight()
                .padding(
                    horizontal = L2BDimens.cardPadding,
                    vertical = L2BDimens.spacingMd,
                ),
            contentAlignment = Alignment.Center,
        ) {
            reportsContent()
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorTaxationScreenPreview() {
    AppTheme {
        MaterialsVendorTaxationContent(
            uiState = MaterialsTaxationMockData.uiState(),
            onBackClick = {},
            onReportActionConfirmed = { _, _, _ -> },
        )
    }
}
