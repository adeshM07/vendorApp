package com.l2b.vendor.feature.materials.presentation.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBarBackButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout
import com.l2b.vendor.core.ui.importcsv.L2BMaterialsImportCsvCard
import com.l2b.vendor.feature.materials.data.mock.MaterialsInventoryMockData
import com.l2b.vendor.feature.materials.presentation.screen.inventory.MaterialsInventoryAddProductButton
import com.l2b.vendor.feature.materials.presentation.screen.inventory.MaterialsInventoryCatalogHeader
import com.l2b.vendor.feature.materials.presentation.screen.inventory.MaterialsInventoryDeleteConfirmationDialog
import com.l2b.vendor.feature.materials.presentation.screen.inventory.MaterialsInventoryItemLayout
import com.l2b.vendor.feature.materials.presentation.screen.inventory.MaterialsInventorySearchRow
import com.l2b.vendor.feature.materials.presentation.screen.inventory.MaterialsInventorySwipeableItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsInventoryDeletePrompt
import com.l2b.vendor.feature.materials.presentation.state.MaterialsInventoryStockFilter
import com.l2b.vendor.feature.materials.presentation.state.MaterialsVendorInventoryUiState
import com.l2b.vendor.feature.materials.presentation.viewmodel.MaterialsVendorInventoryViewModel

private object MaterialsInventoryLayout {
    val screenPaddingHorizontal = 24.dp
    val screenPaddingTop = 8.dp
    val gapTopBarToCard = 16.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
    val scrollBottomPadding = 24.dp
}

private object MaterialsInventoryTypography {
    val screenTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
}

/** FR-MAT-008 — Materials Vendor Inventory (empty + loaded catalog states). */
@Composable
fun MaterialsVendorInventoryScreen(
    onBack: () -> Unit,
    onSaveChanges: () -> Unit,
    onAddProductClick: () -> Unit = {},
    onProductClick: (String) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: MaterialsVendorInventoryViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MaterialsVendorInventoryContent(
        uiState = uiState,
        onBack = onBack,
        onImportSectionExpandedChange = viewModel::onImportSectionExpandedChange,
        onImportCsvClick = viewModel::onImportCsvClick,
        onDownloadSampleCsvClick = viewModel::onDownloadSampleCsvClick,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onFilterSelected = viewModel::onStockFilterSelected,
        onRevealItemRequest = viewModel::onRevealItemRequest,
        onHideRevealedItemRequest = viewModel::onHideRevealedItemRequest,
        onItemDeleteClick = viewModel::onItemDeleteClick,
        onBottomActionClick = {
            if (uiState.isDeleteInteractionActive) {
                viewModel.onDeleteInventoryClick()
            } else {
                viewModel.onSaveChanges(onSaveChanges)
            }
        },
        onDismissDeletePrompt = viewModel::onDismissDeletePrompt,
        onConfirmDelete = viewModel::onConfirmDelete,
        onAddProductClick = onAddProductClick,
        onProductClick = onProductClick,
        modifier = modifier,
    )
}

@Composable
private fun MaterialsVendorInventoryContent(
    uiState: MaterialsVendorInventoryUiState,
    onBack: () -> Unit,
    onImportSectionExpandedChange: (Boolean) -> Unit,
    onImportCsvClick: () -> Unit,
    onDownloadSampleCsvClick: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onFilterSelected: (MaterialsInventoryStockFilter) -> Unit,
    onRevealItemRequest: (String) -> Unit,
    onHideRevealedItemRequest: () -> Unit,
    onItemDeleteClick: (String) -> Unit,
    onSeeAllInventoryClick: () -> Unit = {},
    onAddProductClick: () -> Unit = {},
    onProductClick: (String) -> Unit = {},
    onBottomActionClick: () -> Unit,
    onDismissDeletePrompt: () -> Unit,
    onConfirmDelete: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()
    val bottomEnabled = when {
        uiState.isDeleteInteractionActive -> true
        else -> uiState.canSaveChanges
    }

    if (uiState.deletePrompt != null) {
        MaterialsInventoryDeleteConfirmationDialog(
            onDismiss = onDismissDeletePrompt,
            onConfirm = onConfirmDelete,
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBarLayout(containerColor = L2BColors.White) {
                L2BTopBarBackButton(onClick = onBack)
                Text(
                    text = "Inventory",
                    style = MaterialsInventoryTypography.screenTitle,
                    color = L2BColors.Neutral1,
                    modifier = Modifier.weight(1f),
                )
                MaterialsInventoryAddProductButton(onClick = onAddProductClick)
            }
        },
        bottomBar = {
            L2BPrimaryButton(
                text = uiState.bottomActionLabel,
                onClick = onBottomActionClick,
                enabled = bottomEnabled,
                loading = uiState.isSaving,
                containerColor = L2BColors.Primary2,
                contentColor = L2BColors.Neutral2,
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(
                        start = MaterialsInventoryLayout.bottomBarPaddingHorizontal,
                        end = MaterialsInventoryLayout.bottomBarPaddingHorizontal,
                        top = MaterialsInventoryLayout.bottomBarPaddingTop,
                        bottom = MaterialsInventoryLayout.bottomBarPaddingBottom,
                    ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(horizontal = MaterialsInventoryLayout.screenPaddingHorizontal)
                .padding(
                    top = MaterialsInventoryLayout.screenPaddingTop,
                    bottom = MaterialsInventoryLayout.scrollBottomPadding,
                ),
        ) {
            L2BMaterialsImportCsvCard(
                expanded = uiState.importSectionExpanded,
                onExpandedChange = onImportSectionExpandedChange,
                onImportClick = onImportCsvClick,
                onDownloadSampleClick = onDownloadSampleCsvClick,
                selectedFileName = uiState.selectedFileName,
                modifier = Modifier.padding(top = MaterialsInventoryLayout.gapTopBarToCard),
            )

            if (uiState.hasCatalogLoaded) {
                MaterialsInventorySearchRow(
                    searchQuery = uiState.searchQuery,
                    onSearchQueryChange = onSearchQueryChange,
                    selectedFilter = uiState.stockFilter,
                    onFilterSelected = onFilterSelected,
                    modifier = Modifier.padding(top = MaterialsInventoryItemLayout.searchToListGap),
                )

                MaterialsInventoryCatalogHeader(
                    onSeeAllClick = onSeeAllInventoryClick,
                    modifier = Modifier.padding(top = MaterialsInventoryItemLayout.sectionHeaderTopGap),
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = MaterialsInventoryItemLayout.searchToListGap),
                    verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(
                        MaterialsInventoryItemLayout.listGap,
                    ),
                ) {
                    uiState.visibleItems.forEach { item ->
                        MaterialsInventorySwipeableItem(
                            item = item,
                            revealed = uiState.revealedItemId == item.id,
                            onRevealRequest = { onRevealItemRequest(item.id) },
                            onHideRequest = onHideRevealedItemRequest,
                            onDeleteClick = { onItemDeleteClick(item.id) },
                            onItemClick = { onProductClick(item.id) },
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorInventoryEmptyPreview() {
    AppTheme {
        MaterialsVendorInventoryContent(
            uiState = MaterialsVendorInventoryUiState(
                importSectionExpanded = true,
                selectedFileName = null,
            ),
            onBack = {},
            onImportSectionExpandedChange = {},
            onImportCsvClick = {},
            onDownloadSampleCsvClick = {},
            onSearchQueryChange = {},
            onFilterSelected = {},
            onRevealItemRequest = {},
            onHideRevealedItemRequest = {},
            onItemDeleteClick = {},
            onBottomActionClick = {},
            onDismissDeletePrompt = {},
            onConfirmDelete = {},
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorInventoryLoadedPreview() {
    AppTheme {
        MaterialsVendorInventoryContent(
            uiState = MaterialsVendorInventoryUiState(
                importSectionExpanded = false,
                selectedFileName = "inventory_catalog.csv",
                items = MaterialsInventoryMockData.catalogItems(),
            ),
            onBack = {},
            onImportSectionExpandedChange = {},
            onImportCsvClick = {},
            onDownloadSampleCsvClick = {},
            onSearchQueryChange = {},
            onFilterSelected = {},
            onRevealItemRequest = {},
            onHideRevealedItemRequest = {},
            onItemDeleteClick = {},
            onBottomActionClick = {},
            onDismissDeletePrompt = {},
            onConfirmDelete = {},
        )
    }
}
