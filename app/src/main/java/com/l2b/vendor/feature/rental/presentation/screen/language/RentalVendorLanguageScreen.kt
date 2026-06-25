package com.l2b.vendor.feature.rental.presentation.screen.language

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.control.L2BCheckbox
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.onboarding.domain.model.AppLanguage
import com.l2b.vendor.feature.onboarding.presentation.state.LanguageSelectionUiState
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalVendorLanguageViewModel

private object LanguageLayout {
    val screenPadding = 16.dp
    val languageRowVertical = 14.dp
    val defaultLabelGap = 6.dp
}

@Composable
fun RentalVendorLanguageScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RentalVendorLanguageViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorLanguageContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onLanguageSelected = viewModel::onLanguageSelected,
        onSaveClick = { viewModel.onSave(onBackClick) },
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorLanguageContent(
    uiState: LanguageSelectionUiState,
    onBackClick: () -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBar(
                title = "Choose the language",
                onBackClick = onBackClick,
                containerColor = L2BColors.White,
            )
        },
        bottomBar = {
            L2BPrimaryButton(
                text = "Save",
                onClick = onSaveClick,
                enabled = uiState.canContinue,
                loading = uiState.isSaving,
                contentColor = L2BColors.Neutral8,
                modifier = Modifier
                    .padding(
                        horizontal = LanguageLayout.screenPadding,
                        vertical = L2BDimens.spacingMd,
                    )
                    .navigationBarsPadding(),
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = LanguageLayout.screenPadding,
                end = LanguageLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingMd,
            ),
        ) {
            item {
                L2BElevatedListCard {
                    Text(
                        text = "All language",
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                        modifier = Modifier.padding(bottom = L2BDimens.spacingMd),
                    )
                    uiState.languages.forEach { language ->
                        LanguageOptionRow(
                            language = language,
                            selected = uiState.selectedLanguage == language,
                            onSelect = { onLanguageSelected(language) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LanguageOptionRow(
    language: AppLanguage,
    selected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onSelect)
            .padding(vertical = LanguageLayout.languageRowVertical),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = language.displayName,
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.Normal),
                color = L2BColors.Neutral1,
            )
            if (language.isDefault) {
                Spacer(modifier = Modifier.width(LanguageLayout.defaultLabelGap))
                Text(
                    text = "Default",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral4,
                )
            }
        }
        L2BCheckbox(
            checked = selected,
            onCheckedChange = { if (it) onSelect() },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RentalVendorLanguageScreenPreview() {
    AppTheme {
        RentalVendorLanguageContent(
            uiState = LanguageSelectionUiState(),
            onBackClick = {},
            onLanguageSelected = {},
            onSaveClick = {},
        )
    }
}
