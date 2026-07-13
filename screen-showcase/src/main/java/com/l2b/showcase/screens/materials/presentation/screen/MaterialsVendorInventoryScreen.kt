package com.l2b.showcase.screens.materials.presentation.screen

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
import com.l2b.showcase.foundation.components.button.L2BPrimaryButton
import com.l2b.showcase.foundation.components.navigation.L2BTopBarBackButton
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.foundation.theme.ExoFontFamily
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.ui.components.navigation.L2BTopBarLayout
import com.l2b.showcase.ui.importcsv.L2BMaterialsImportCsvCard
import com.l2b.showcase.screens.materials.data.mock.MaterialsInventoryMockData
import com.l2b.showcase.screens.materials.presentation.screen.inventory.MaterialsInventoryDeleteConfirmationDialog
import com.l2b.showcase.screens.materials.presentation.screen.inventory.MaterialsInventoryItemLayout
import com.l2b.showcase.screens.materials.presentation.screen.inventory.MaterialsInventorySearchRow
import com.l2b.showcase.screens.materials.presentation.screen.inventory.MaterialsInventorySwipeableItem
import com.l2b.showcase.screens.materials.presentation.state.MaterialsInventoryDeletePrompt
import com.l2b.showcase.screens.materials.presentation.state.MaterialsVendorInventoryForm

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
    onBack: () -> Unit = {},
    onSaveChanges: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    MaterialsVendorInventoryContent(
        uiState = MaterialsVendorInventoryForm(
                importSectionExpanded = true,
                selectedFileName = null,
            ),
        onBack = onBack,
        onImportSectionExpandedChange = { _ -> },
        onImportCsvClick = {},
        onDownloadSampleCsvClick = {},
        onSearchQueryChange = { _ -> },
        onFilterClick = {},
        onRevealItemRequest = { _ -> },
        onHideRevealedItemRequest = {},
        onItemDeleteClick = { _ -> },
        onIncrementQuantity = { _ -> },
        onDecrementQuantity = { _ -> },
        onBottomActionClick = {},
        onDismissDeletePrompt = {},
        onConfirmDelete = {},
    )
}


@Composable
private fun MaterialsVendorInventoryContent(
    uiState: MaterialsVendorInventoryForm,
    onBack: () -> Unit,
    onImportSectionExpandedChange: (Boolean) -> Unit,
    onImportCsvClick: () -> Unit,
    onDownloadSampleCsvClick: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onFilterClick: () -> Unit,
    onRevealItemRequest: (String) -> Unit,
    onHideRevealedItemRequest: () -> Unit,
    onItemDeleteClick: (String) -> Unit,
    onIncrementQuantity: (String) -> Unit,
    onDecrementQuantity: (String) -> Unit,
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
                    onFilterClick = onFilterClick,
                    modifier = Modifier.padding(top = MaterialsInventoryItemLayout.searchToListGap),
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
                            onIncrementQuantity = { onIncrementQuantity(item.id) },
                            onDecrementQuantity = { onDecrementQuantity(item.id) },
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
            uiState = MaterialsVendorInventoryForm(
                importSectionExpanded = true,
                selectedFileName = null,
            ),
            onBack = {},
            onImportSectionExpandedChange = {},
            onImportCsvClick = {},
            onDownloadSampleCsvClick = {},
            onSearchQueryChange = {},
            onFilterClick = {},
            onRevealItemRequest = {},
            onHideRevealedItemRequest = {},
            onItemDeleteClick = {},
            onIncrementQuantity = {},
            onDecrementQuantity = {},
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
            uiState = MaterialsVendorInventoryForm(
                importSectionExpanded = false,
                selectedFileName = "inventory_catalog.csv",
                items = MaterialsInventoryMockData.catalogItems(),
            ),
            onBack = {},
            onImportSectionExpandedChange = {},
            onImportCsvClick = {},
            onDownloadSampleCsvClick = {},
            onSearchQueryChange = {},
            onFilterClick = {},
            onRevealItemRequest = {},
            onHideRevealedItemRequest = {},
            onItemDeleteClick = {},
            onIncrementQuantity = {},
            onDecrementQuantity = {},
            onBottomActionClick = {},
            onDismissDeletePrompt = {},
            onConfirmDelete = {},
        )
    }
}
