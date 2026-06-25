package com.l2b.vendor.feature.materials.presentation.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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

/** FR-MAT-008 — pre-import (empty catalog) inventory screen. */
@Composable
fun MaterialsVendorInventoryScreen(
    onBack: () -> Unit,
    onSaveChanges: () -> Unit,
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
        onSaveChanges = { viewModel.onSaveChanges(onSaveChanges) },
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
    onSaveChanges: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()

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
                text = "Save changes",
                onClick = onSaveChanges,
                enabled = uiState.canSaveChanges,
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
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorInventoryScreenPreview() {
    AppTheme {
        MaterialsVendorInventoryContent(
            uiState = MaterialsVendorInventoryUiState(
                importSectionExpanded = true,
                selectedFileName = "inventory_catalog.csv",
            ),
            onBack = {},
            onImportSectionExpandedChange = {},
            onImportCsvClick = {},
            onDownloadSampleCsvClick = {},
            onSaveChanges = {},
        )
    }
}
