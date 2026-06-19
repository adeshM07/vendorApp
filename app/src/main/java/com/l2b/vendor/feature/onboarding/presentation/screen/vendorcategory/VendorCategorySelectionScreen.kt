package com.l2b.vendor.feature.onboarding.presentation.screen.vendorcategory

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.l2b.vendor.feature.onboarding.domain.model.VendorCategory
import com.l2b.vendor.feature.onboarding.presentation.state.VendorCategorySelectionUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.VendorCategorySelectionViewModel

/**
 * Vendor category selection — 1× mockup spacing. Figma px → dp/sp.
 */
private object VendorCategoryLayout {
    val illustrationTop = 16.dp
    val illustrationWidth = 279.dp
    val illustrationHeight = 284.dp
    val contentCardMarginHorizontal = 16.dp
    val contentCardCorner = 16.dp
    val contentCardPaddingHorizontal = 16.dp
    val contentCardPaddingTop = 24.dp
    val contentCardPaddingBottom = 16.dp
    val gapTitleToCards = 20.dp
    val gapBetweenCards = 12.dp
    val gapCardsToDescription = 16.dp
    val categoryCardPadding = 8.dp
    val categoryCardCorner = 12.dp
    val categoryCardBorder = 1.dp
    val categoryIconSize = 72.dp
    val gapIconToLabel = 8.dp
    val bottomBarPaddingHorizontal = 16.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
}

private object VendorCategoryTypography {
    val contentTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val categoryLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
        textAlign = TextAlign.Center,
    )
    /** Body under cards — regular, centered, light grey (Neutral4). */
    val categoryDescription = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        textAlign = TextAlign.Center,
    )
}

@Composable
fun VendorCategorySelectionScreen(
    onContinue: (VendorCategory) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: VendorCategorySelectionViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    VendorCategorySelectionContent(
        uiState = uiState,
        onCategorySelected = viewModel::onCategorySelected,
        onContinue = { viewModel.onContinue(onContinue) },
        modifier = modifier,
    )
}

@Composable
private fun VendorCategorySelectionContent(
    uiState: VendorCategorySelectionUiState,
    onCategorySelected: (VendorCategory) -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val contentCardShape = RoundedCornerShape(VendorCategoryLayout.contentCardCorner)

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.Neutral7,
        bottomBar = {
            L2BPrimaryButton(
                text = "Continue",
                onClick = onContinue,
                enabled = uiState.canContinue,
                containerColor = L2BColors.Primary2,
                contentColor = L2BColors.Neutral2,
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(
                        start = VendorCategoryLayout.bottomBarPaddingHorizontal,
                        end = VendorCategoryLayout.bottomBarPaddingHorizontal,
                        top = VendorCategoryLayout.bottomBarPaddingTop,
                        bottom = VendorCategoryLayout.bottomBarPaddingBottom,
                    ),
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding(),
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = VendorCategoryLayout.illustrationTop),
                    contentAlignment = Alignment.Center,
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_role_selection_top_illustration),
                        contentDescription = null,
                        modifier = Modifier.size(
                            width = VendorCategoryLayout.illustrationWidth,
                            height = VendorCategoryLayout.illustrationHeight,
                        ),
                        contentScale = ContentScale.Fit,
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .background(L2BColors.Neutral7)
                        .padding(horizontal = VendorCategoryLayout.contentCardMarginHorizontal),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(contentCardShape)
                            .background(L2BColors.White)
                            .padding(
                                start = VendorCategoryLayout.contentCardPaddingHorizontal,
                                end = VendorCategoryLayout.contentCardPaddingHorizontal,
                                top = VendorCategoryLayout.contentCardPaddingTop,
                                bottom = VendorCategoryLayout.contentCardPaddingBottom,
                            ),
                    ) {
                        Text(
                            text = "Please select the category",
                            style = VendorCategoryTypography.contentTitle,
                            color = L2BColors.Neutral2,
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = VendorCategoryLayout.gapTitleToCards),
                            horizontalArrangement = Arrangement.spacedBy(
                                VendorCategoryLayout.gapBetweenCards,
                            ),
                        ) {
                            CategoryOptionCard(
                                label = "Materials Vendor",
                                iconRes = R.drawable.ic_vendor_category_materials,
                                selected = uiState.selectedCategory == VendorCategory.Materials,
                                onClick = { onCategorySelected(VendorCategory.Materials) },
                                modifier = Modifier.weight(1f),
                            )
                            CategoryOptionCard(
                                label = "Rental Vendor",
                                iconRes = R.drawable.ic_vendor_category_rental,
                                selected = uiState.selectedCategory == VendorCategory.Rental,
                                onClick = { onCategorySelected(VendorCategory.Rental) },
                                modifier = Modifier.weight(1f),
                            )
                        }

                        Text(
                            text = uiState.categoryDescription,
                            style = VendorCategoryTypography.categoryDescription,
                            color = L2BColors.Neutral4,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = VendorCategoryLayout.gapCardsToDescription),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryOptionCard(
    label: String,
    iconRes: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(VendorCategoryLayout.categoryCardCorner)
    val borderColor = if (selected) L2BColors.Primary2 else L2BColors.Neutral6

    Column(
        modifier = modifier
            .clip(cardShape)
            .border(
                width = VendorCategoryLayout.categoryCardBorder,
                color = borderColor,
                shape = cardShape,
            )
            .background(L2BColors.White)
            .clickable(onClick = onClick)
            .padding(VendorCategoryLayout.categoryCardPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(iconRes),
            contentDescription = null,
            modifier = Modifier.size(VendorCategoryLayout.categoryIconSize),
            contentScale = ContentScale.Fit,
        )
        Text(
            text = label,
            style = VendorCategoryTypography.categoryLabel,
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(top = VendorCategoryLayout.gapIconToLabel),
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun VendorCategorySelectionScreenPreview() {
    AppTheme {
        VendorCategorySelectionContent(
            uiState = VendorCategorySelectionUiState(selectedCategory = VendorCategory.Rental),
            onCategorySelected = {},
            onContinue = {},
        )
    }
}
