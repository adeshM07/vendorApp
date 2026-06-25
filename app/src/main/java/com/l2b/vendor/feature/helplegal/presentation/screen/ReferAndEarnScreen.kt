package com.l2b.vendor.feature.helplegal.presentation.screen

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import androidx.compose.ui.text.TextStyle
import com.l2b.vendor.feature.helplegal.data.mock.ReferAndEarnMockData
import com.l2b.vendor.feature.helplegal.presentation.state.ReferAndEarnStep
import com.l2b.vendor.feature.helplegal.presentation.state.ReferAndEarnUiState
import com.l2b.vendor.feature.helplegal.presentation.viewmodel.ReferAndEarnViewModel

private object ReferAndEarnLayout {
    val screenPadding = 16.dp
    val headlineHorizontalPadding = 8.dp
    val illustrationHeight = 150.dp
    val referralBoxCorner = 12.dp
    val referralBoxPadding = 16.dp
    val referralBoxHorizontalInset = 24.dp
    val referralBoxBorderWidth = 1.5.dp
    val referralBoxDashLength = 10.dp
    val referralBoxDashGap = 8.dp
    val stepCircleSize = 28.dp
    val stepRowPaddingVertical = 14.dp
}

private object ReferAndEarnTypography {
    /** Figma Title — Exo 16 SemiBold, line height 100%, center aligned. */
    val headline = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.sp,
    )
}

@Composable
fun ReferAndEarnScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ReferAndEarnViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.copiedMessage) {
        uiState.copiedMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    ReferAndEarnContent(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onBackClick = onBackClick,
        onCopyCodeClick = {
            clipboardManager.setText(AnnotatedString(uiState.referralCode))
            viewModel.onReferralCodeCopied()
        },
        onReferNowClick = {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, viewModel.shareMessage)
            }
            context.startActivity(Intent.createChooser(shareIntent, "Refer now"))
        },
        modifier = modifier,
    )
}

@Composable
private fun ReferAndEarnContent(
    uiState: ReferAndEarnUiState,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onCopyCodeClick: () -> Unit,
    onReferNowClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            L2BTopBar(
                title = "Refer & Earn",
                onBackClick = onBackClick,
                containerColor = L2BColors.White,
            )
        },
        bottomBar = {
            L2BPrimaryButton(
                text = "Refer now",
                onClick = onReferNowClick,
                contentColor = L2BColors.Neutral1,
                containerColor = L2BColors.Primary2,
                modifier = Modifier
                    .padding(
                        horizontal = ReferAndEarnLayout.screenPadding,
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
                start = ReferAndEarnLayout.screenPadding,
                end = ReferAndEarnLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingMd,
            ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = ReferAndEarnLayout.headlineHorizontalPadding),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = uiState.headline,
                        style = ReferAndEarnTypography.headline,
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
            item {
                Image(
                    painter = painterResource(R.drawable.ic_refer_earn_coins),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(top = L2BDimens.spacingMd)
                        .height(ReferAndEarnLayout.illustrationHeight)
                        .fillMaxWidth(),
                    contentScale = ContentScale.Fit,
                )
            }
            item {
                ReferralCodeBox(
                    referralCode = uiState.referralCode,
                    onCopyClick = onCopyCodeClick,
                    modifier = Modifier
                        .padding(top = L2BDimens.spacingMd)
                        .padding(horizontal = ReferAndEarnLayout.referralBoxHorizontalInset),
                )
            }
            item {
                HowItWorksCard(
                    steps = uiState.steps,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = L2BDimens.spacingLg),
                )
            }
        }
    }
}

@Composable
private fun ReferralCodeBox(
    referralCode: String,
    onCopyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    val shape = RoundedCornerShape(ReferAndEarnLayout.referralBoxCorner)
    val cornerRadiusPx = with(density) { ReferAndEarnLayout.referralBoxCorner.toPx() }
    val strokeWidthPx = with(density) { ReferAndEarnLayout.referralBoxBorderWidth.toPx() }
    val dashLengthPx = with(density) { ReferAndEarnLayout.referralBoxDashLength.toPx() }
    val dashGapPx = with(density) { ReferAndEarnLayout.referralBoxDashGap.toPx() }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(L2BColors.Neutral7, shape)
            .drawWithContent {
                drawContent()
                val inset = strokeWidthPx / 2f
                drawRoundRect(
                    color = L2BColors.Neutral3,
                    topLeft = Offset(inset, inset),
                    size = Size(
                        width = size.width - strokeWidthPx,
                        height = size.height - strokeWidthPx,
                    ),
                    cornerRadius = CornerRadius(
                        x = (cornerRadiusPx - inset).coerceAtLeast(0f),
                        y = (cornerRadiusPx - inset).coerceAtLeast(0f),
                    ),
                    style = Stroke(
                        width = strokeWidthPx,
                        pathEffect = PathEffect.dashPathEffect(
                            floatArrayOf(dashLengthPx, dashGapPx),
                            0f,
                        ),
                    ),
                )
            },
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(ReferAndEarnLayout.referralBoxPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Your referral code",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
            Row(
                modifier = Modifier
                    .padding(top = L2BDimens.spacingXs)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = referralCode,
                    style = L2BTheme.typography.title.copy(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.SemiBold,
                    ),
                    color = L2BColors.Neutral1,
                )
                Icon(
                    imageVector = Icons.Outlined.ContentCopy,
                    contentDescription = "Copy referral code",
                    tint = L2BColors.Neutral2,
                    modifier = Modifier
                        .padding(start = L2BDimens.spacingSm)
                        .size(L2BDimens.iconSizeSmall)
                        .clickable(onClick = onCopyClick),
                )
            }
        }
    }
}

@Composable
private fun HowItWorksCard(
    steps: List<ReferAndEarnStep>,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        Text(
            text = "How to Refer & Earn reward?",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        Text(
            text = "Get your reward in just three easy steps.",
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(top = L2BDimens.spacingXs),
        )
        steps.forEachIndexed { index, step ->
            if (index > 0) {
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = L2BDimens.spacingSm),
                    thickness = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                )
            } else {
                HorizontalDivider(
                    modifier = Modifier.padding(top = L2BDimens.spacingMd, bottom = L2BDimens.spacingSm),
                    thickness = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                )
            }
            ReferAndEarnStepRow(step = step)
        }
    }
}

@Composable
private fun ReferAndEarnStepRow(
    step: ReferAndEarnStep,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = ReferAndEarnLayout.stepRowPaddingVertical),
        verticalAlignment = Alignment.Top,
    ) {
        Box(
            modifier = Modifier
                .size(ReferAndEarnLayout.stepCircleSize)
                .border(
                    width = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                    shape = CircleShape,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = step.stepNumber.toString(),
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            Text(
                text = step.title,
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
            )
            Text(
                text = step.description,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = L2BDimens.spacingXs),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ReferAndEarnScreenPreview() {
    AppTheme {
        ReferAndEarnContent(
            uiState = ReferAndEarnUiState(
                headline = ReferAndEarnMockData.HEADLINE,
                referralCode = "4JYFFQ",
                steps = ReferAndEarnMockData.steps(),
            ),
            snackbarHostState = remember { SnackbarHostState() },
            onBackClick = {},
            onCopyCodeClick = {},
            onReferNowClick = {},
        )
    }
}
