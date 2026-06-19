package com.l2b.vendor.feature.onboarding.presentation.screen.language

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import com.l2b.vendor.core.designsystem.components.control.L2BCheckbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.feature.onboarding.domain.model.AppLanguage
import com.l2b.vendor.feature.onboarding.presentation.state.LanguageSelectionUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.LanguageSelectionViewModel

/**
 * Design handoff at 1× (Figma px → Android dp/sp).
 * Illustration: 279×279 px → 279×279 dp; text px → sp.
 */
private object LanguageSelectionLayout {
    val screenPaddingHorizontal = 24.dp
    val illustrationTop = 28.dp
    val illustrationSize = 279.dp
    val gapIllustrationToTitle = 20.dp
    val gapTitleToSubtitle = 8.dp
    val gapSubtitleToCard = 28.dp
    val cardCorner = 15.dp
    val cardPadding = 20.dp
    val cardElevation = 1.dp
    val cardTitleBottom = 16.dp
    val languageRowVertical = 14.dp
    val gapBeforeButton = 24.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
}

private object LanguageSelectionTypography {
    /** 24px → 24sp, SemiBold (600), Exo */
    val welcomeTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 32.sp,
    )
    /** 12px → 12sp, Medium (500), Exo */
    val welcomeSubtitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    /** 20px → 20sp, SemiBold (600), Exo */
    val cardTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
    )
    /** 16px → 16sp, Medium (500), Exo */
    val languageName = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    )
    val defaultLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
}

@Composable
fun LanguageSelectionScreen(
    onGetStarted: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LanguageSelectionViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LanguageSelectionContent(
        uiState = uiState,
        onLanguageSelected = viewModel::onLanguageSelected,
        onGetStarted = { viewModel.onGetStarted(onGetStarted) },
        modifier = modifier,
    )
}

@Composable
private fun LanguageSelectionContent(
    uiState: LanguageSelectionUiState,
    onLanguageSelected: (AppLanguage) -> Unit,
    onGetStarted: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        bottomBar = {
            L2BPrimaryButton(
                text = "Get started",
                onClick = onGetStarted,
                enabled = uiState.canContinue,
                loading = uiState.isSaving,
                contentColor = L2BColors.Neutral8,
                modifier = Modifier
                    .padding(
                        start = LanguageSelectionLayout.bottomBarPaddingHorizontal,
                        end = LanguageSelectionLayout.bottomBarPaddingHorizontal,
                        top = LanguageSelectionLayout.bottomBarPaddingTop,
                        bottom = LanguageSelectionLayout.bottomBarPaddingBottom,
                    ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = LanguageSelectionLayout.screenPaddingHorizontal),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painter = painterResource(R.drawable.ic_language_top_illustration),
                contentDescription = null,
                modifier = Modifier
                    .padding(top = LanguageSelectionLayout.illustrationTop)
                    .size(LanguageSelectionLayout.illustrationSize),
                contentScale = ContentScale.Fit,
            )

            Text(
                text = "Welcome to L2B",
                style = LanguageSelectionTypography.welcomeTitle,
                color = L2BColors.Neutral2,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = LanguageSelectionLayout.gapIllustrationToTitle),
            )

            Text(
                text = "A smart platform to manage machines, jobs, and earnings.",
                style = LanguageSelectionTypography.welcomeSubtitle,
                color = L2BColors.Neutral3,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(
                    top = LanguageSelectionLayout.gapTitleToSubtitle,
                    bottom = LanguageSelectionLayout.gapSubtitleToCard,
                ),
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(LanguageSelectionLayout.cardCorner),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = LanguageSelectionLayout.cardElevation,
                ),
                border = BorderStroke(1.dp, L2BColors.Neutral6),
            ) {
                Column(
                    modifier = Modifier.padding(LanguageSelectionLayout.cardPadding),
                ) {
                    Text(
                        text = "Choose your language",
                        style = LanguageSelectionTypography.cardTitle,
                        color = L2BColors.Neutral1,
                        modifier = Modifier.padding(bottom = LanguageSelectionLayout.cardTitleBottom),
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

            Spacer(modifier = Modifier.height(LanguageSelectionLayout.gapBeforeButton))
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
            .padding(vertical = LanguageSelectionLayout.languageRowVertical),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = language.displayName,
                style = LanguageSelectionTypography.languageName,
                color = L2BColors.Neutral1,
            )
            if (language.isDefault) {
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Default",
                    style = LanguageSelectionTypography.defaultLabel,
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

@Preview(
    showBackground = true,
    device = "spec:width=411dp,height=891dp",
)
@Composable
private fun LanguageSelectionScreenPreview() {
    AppTheme {
        LanguageSelectionContent(
            uiState = LanguageSelectionUiState(),
            onLanguageSelected = {},
            onGetStarted = {},
        )
    }
}
