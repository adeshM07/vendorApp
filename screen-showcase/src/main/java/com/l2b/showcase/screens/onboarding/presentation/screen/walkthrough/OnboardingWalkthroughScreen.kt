package com.l2b.showcase.screens.onboarding.presentation.screen.walkthrough

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.showcase.R
import com.l2b.showcase.foundation.components.button.L2BPrimaryButton
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.foundation.theme.ExoFontFamily
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.screens.onboarding.presentation.state.OnboardingWalkthroughForm

/**
 * 1× mockup spacing (Onboarding walkthrough pages 1–2). px → dp/sp unless noted.
 *
 * Vertical rhythm (≈812–891dp tall frame):
 * - Status bar + Skip row (handled via [statusBarsPadding] + skip bar)
 * - ~40dp below Skip → illustration top
 * - Illustration 319×205.5 (design px → dp)
 * - 36dp → title, 10dp → subtitle
 * - Flexible white space → bottom sheet (~65% from top)
 * - Sheet: progress → 18dp → Next → 20dp → customer card → 20dp bottom inset
 */
private object WalkthroughLayout {
    val screenPaddingHorizontal = 24.dp
    /** Space below Skip row before illustration. */
    val illustrationTop = 98.dp
    val gapIllustrationToTitle = 32.dp
    val gapTitleToSubtitle = 8.dp
    val bottomPanelTopRadius = 24.dp
    val bottomPanelPaddingHorizontal = 24.dp
    val bottomPanelPaddingTop = 24.dp
    val bottomPanelPaddingBottom = 20.dp
    val progressActiveWidth = 32.dp
    val progressActiveHeight = 8.dp
    val progressInactiveSize = 8.dp
    val progressGap = 8.dp
    val gapProgressToButton = 18.dp
    val gapButtonToCustomerCard = 20.dp
    val customerCardCorner = 12.dp
    val customerCardContentPadding = 12.dp
    val customerCardMinHeight = 96.dp
    val customerImageWidth = 120.dp
    val customerTextGap = 4.dp
    val customerArrowTop = 8.dp
    val skipPaddingVertical = 4.dp
}

private object WalkthroughTypography {
    /** Page title — 24px SemiBold (600), line height 100%, Neutral 1 */
    val title = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 24.sp,
    )
    /** Heading — 12px Medium (500), line height 100%, Neutral 2 */
    val subtitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 12.sp,
    )
    /** 12px Medium, line height 100%, Neutral 2 */
    val skip = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 12.sp,
    )
    val customerTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    )
    val customerSubtitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
}

@Composable
fun OnboardingWalkthroughScreen(
    onComplete: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    OnboardingWalkthroughContent(
        uiState = OnboardingWalkthroughForm(
                pages = listOf(
                    com.l2b.showcase.screens.onboarding.domain.model.WalkthroughPage(
                        illustrationRes = R.drawable.ic_onboarding_walkthrough_illustration,
                        title = "Grow Your Machine & Material Business With Us",
                        subtitle = "List your machines easily, get verified bookings, and receive fast secure payouts.",
                    ),
                ),
            ),
        onSkip = {},
        onNext = {},
    )
}


@Composable
private fun OnboardingWalkthroughContent(
    uiState: OnboardingWalkthroughForm,
    onSkip: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val page = uiState.currentPage ?: return
    val context = LocalContext.current

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(
                        horizontal = WalkthroughLayout.screenPaddingHorizontal,
                        vertical = WalkthroughLayout.skipPaddingVertical,
                    ),
                horizontalArrangement = Arrangement.End,
            ) {
                TextButton(
                    onClick = onSkip,
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = L2BColors.Neutral2,
                    ),
                ) {
                    Text(
                        text = "Skip",
                        style = WalkthroughTypography.skip,
                    )
                }
            }
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = WalkthroughLayout.screenPaddingHorizontal),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(
                        painter = painterResource(page.illustrationRes),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(top = WalkthroughLayout.illustrationTop)
                            .size(
                                width = page.illustrationWidthDp.dp,
                                height = page.illustrationHeightDp.dp,
                            ),
                        contentScale = ContentScale.Fit,
                    )

                    Text(
                        text = page.title,
                        style = WalkthroughTypography.title,
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = WalkthroughLayout.gapIllustrationToTitle),
                    )

                    Text(
                        text = page.subtitle,
                        style = WalkthroughTypography.subtitle,
                        color = L2BColors.Neutral2,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = WalkthroughLayout.gapTitleToSubtitle),
                    )
                }

                // Mockup: large gap between subtitle and bottom sheet (flex space)
                Spacer(modifier = Modifier.weight(1f))
            }

            WalkthroughBottomPanel(
                pageCount = uiState.pages.size,
                currentPageIndex = uiState.currentPageIndex,
                primaryButtonLabel = uiState.primaryButtonLabel,
                onNext = onNext,
                onCustomerCardClick = {
                    openCustomerAppPlayStore(context)
                },
            )
        }
    }
}

@Composable
private fun WalkthroughBottomPanel(
    pageCount: Int,
    currentPageIndex: Int,
    primaryButtonLabel: String,
    onNext: () -> Unit,
    onCustomerCardClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val sheetShape = RoundedCornerShape(
        topStart = WalkthroughLayout.bottomPanelTopRadius,
        topEnd = WalkthroughLayout.bottomPanelTopRadius,
    )
    Column(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = sheetShape,
                clip = false,
            )
            .clip(sheetShape)
            .background(L2BColors.White)
            .navigationBarsPadding()
            .padding(
                start = WalkthroughLayout.bottomPanelPaddingHorizontal,
                end = WalkthroughLayout.bottomPanelPaddingHorizontal,
                top = WalkthroughLayout.bottomPanelPaddingTop,
                bottom = WalkthroughLayout.bottomPanelPaddingBottom,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        WalkthroughProgressIndicator(
            pageCount = pageCount,
            currentPageIndex = currentPageIndex,
        )

        L2BPrimaryButton(
            text = primaryButtonLabel,
            onClick = onNext,
            contentColor = L2BColors.Neutral8,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = WalkthroughLayout.gapProgressToButton),
        )

        CustomerCtaCard(
            onClick = onCustomerCardClick,
            modifier = Modifier.padding(top = WalkthroughLayout.gapButtonToCustomerCard),
        )
    }
}

@Composable
private fun WalkthroughProgressIndicator(
    pageCount: Int,
    currentPageIndex: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(WalkthroughLayout.progressGap),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(pageCount) { index ->
            val selected = index == currentPageIndex
            if (selected) {
                Box(
                    modifier = Modifier
                        .width(WalkthroughLayout.progressActiveWidth)
                        .height(WalkthroughLayout.progressActiveHeight)
                        .clip(RoundedCornerShape(50))
                        .background(L2BColors.Primary1),
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(WalkthroughLayout.progressInactiveSize)
                        .clip(CircleShape)
                        .background(L2BColors.Neutral5),
                )
            }
        }
    }
}

@Composable
private fun CustomerCtaCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(WalkthroughLayout.customerCardCorner),
        colors = CardDefaults.cardColors(containerColor = L2BColors.White),
        border = BorderStroke(1.dp, L2BColors.Neutral6),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(WalkthroughLayout.customerCardMinHeight),
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(WalkthroughLayout.customerCardContentPadding),
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = "Are you Customer?",
                    style = WalkthroughTypography.customerTitle,
                    color = L2BColors.Neutral1,
                )
                Text(
                    text = "Book Machines or order material",
                    style = WalkthroughTypography.customerSubtitle,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(top = WalkthroughLayout.customerTextGap),
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = L2BColors.Success1,
                    modifier = Modifier
                        .padding(top = WalkthroughLayout.customerArrowTop)
                        .size(20.dp),
                )
            }

            Image(
                painter = painterResource(R.drawable.ic_onboarding_customer_cta),
                contentDescription = "Customer app",
                modifier = Modifier
                    .width(WalkthroughLayout.customerImageWidth)
                    .fillMaxHeight(),
                contentScale = ContentScale.Crop,
            )
        }
    }
}

private fun openCustomerAppPlayStore(context: android.content.Context) {
    val playStoreUri = Uri.parse("https://play.google.com/store/search?q=L2B%20customer&c=apps")
    context.startActivity(Intent(Intent.ACTION_VIEW, playStoreUri))
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun OnboardingWalkthroughPage1Preview() {
    AppTheme {
        OnboardingWalkthroughContent(
            uiState = OnboardingWalkthroughForm(
                pages = listOf(
                    com.l2b.showcase.screens.onboarding.domain.model.WalkthroughPage(
                        illustrationRes = R.drawable.ic_onboarding_walkthrough_illustration,
                        title = "Grow Your Machine & Material Business With Us",
                        subtitle = "List your machines easily, get verified bookings, and receive fast secure payouts.",
                    ),
                ),
            ),
            onSkip = {},
            onNext = {},
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun OnboardingWalkthroughPage2Preview() {
    AppTheme {
        OnboardingWalkthroughContent(
            uiState = OnboardingWalkthroughForm(
                pages = listOf(
                    com.l2b.showcase.screens.onboarding.domain.model.WalkthroughPage(
                        illustrationRes = R.drawable.ic_onboarding_walkthrough_illustration,
                        title = "Grow Your Machine & Material Business With Us",
                        subtitle = "List your machines easily, get verified bookings, and receive fast secure payouts.",
                    ),
                    com.l2b.showcase.screens.onboarding.domain.model.WalkthroughPage(
                        illustrationRes = R.drawable.ic_onboarding_walkthrough_illustration_page2,
                        title = "Manage Everything In One Place",
                        subtitle = "Track orders, inventory, deliveries, and customers from a single dashboard.",
                        illustrationHeightDp = 319f * 824f / 1304f,
                    ),
                ),
                currentPageIndex = 1,
            ),
            onSkip = {},
            onNext = {},
        )
    }
}
