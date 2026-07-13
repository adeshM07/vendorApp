package com.l2b.showcase.screens.rental.presentation.screen.earning

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.FilterList
import com.l2b.showcase.foundation.icons.EarningIncentiveGuideIcons
import androidx.compose.material.icons.outlined.PhoneAndroid
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.showcase.foundation.components.button.L2BIconButton
import com.l2b.showcase.foundation.components.navigation.L2BTopBarBackButton
import com.l2b.showcase.ui.components.button.L2BHelpButton
import com.l2b.showcase.ui.components.navigation.L2BTopBarLayout
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.foundation.theme.ExoFontFamily
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.foundation.theme.L2BDimens
import com.l2b.showcase.foundation.theme.L2BTheme
import com.l2b.showcase.foundation.theme.L2BShapes
import com.l2b.showcase.screens.rental.presentation.state.EarningIncentiveGuideIcon
import com.l2b.showcase.screens.rental.presentation.state.EarningIncentiveGuideStep
import com.l2b.showcase.screens.rental.presentation.state.EarningIncentiveProgress
import com.l2b.showcase.screens.rental.presentation.state.EarningPerformanceStat
import com.l2b.showcase.screens.rental.presentation.state.EarningWalletQuickActionsMode
import com.l2b.showcase.screens.rental.presentation.state.RentalVendorEarningIncentiveForm

private object EarningLayout {
    val screenPadding = 16.dp
    val cardRadius = 20.dp
    val quickActionRadius = 12.dp
    val quickActionBaseSize = 88.dp
    val quickActionMaxSize = 84.dp
    val quickActionMinSize = 72.dp
    val quickActionIconContainerSize = 34.dp
    val quickActionIconContainerRadius = 10.dp
    val quickActionGap = 40.dp
    /** Figma base 115×60 on ~328dp content width; scales with screen size. */
    val incentiveCardBaseWidth = 115.dp
    val incentiveCardBaseHeight = 60.dp
    val incentiveCardWidthFraction = 115f / 328f
    val incentiveCardMinWidth = 115.dp
    val incentiveCardMaxWidth = 148.dp
    val incentiveCardBaseRadius = 8.dp
    val incentiveCardBasePadding = 8.dp
    val incentiveCardBaseGap = 6.dp
    val incentiveCardBaseLabelSp = 12f
    val incentiveCardBaseAmountSp = 20f
    /** Figma gap between wallet label row and balance amount. */
    val walletLabelToAmountGap = 16.dp
    val walletBaseAmountSp = 24f
    val statCardHeight = 96.dp
    val statCardRadius = 8.dp
    /** Figma: 24×24, 0.8px Neutral2 stroke, center-aligned, no background. */
    val guideIconSize = 24.dp
    val grabProgressPanelRadius = 12.dp
    val grabProgressPanelPadding = 12.dp
}

private data class WalletBalanceMetrics(
    val labelToAmountGap: Dp,
    val amountFontSize: TextUnit,
    val amountLineHeight: TextUnit,
)

private fun uiScaleForRow(rowWidth: Dp): Float {
    val incentiveWidth = (rowWidth * EarningLayout.incentiveCardWidthFraction)
        .coerceIn(EarningLayout.incentiveCardMinWidth, EarningLayout.incentiveCardMaxWidth)
    return incentiveWidth.value / EarningLayout.incentiveCardBaseWidth.value
}

private fun walletBalanceMetrics(rowWidth: Dp): WalletBalanceMetrics {
    val scale = uiScaleForRow(rowWidth)
    return WalletBalanceMetrics(
        labelToAmountGap = EarningLayout.walletLabelToAmountGap * scale,
        amountFontSize = (EarningLayout.walletBaseAmountSp * scale).sp,
        amountLineHeight = (28f * scale).sp,
    )
}

private data class IncentiveCardMetrics(
    val width: Dp,
    val height: Dp,
    val radius: Dp,
    val padding: Dp,
    val contentGap: Dp,
    val labelFontSize: TextUnit,
    val labelLineHeight: TextUnit,
    val amountFontSize: TextUnit,
    val amountLineHeight: TextUnit,
)

private fun incentiveCardMetrics(rowWidth: Dp): IncentiveCardMetrics {
    val width = (rowWidth * EarningLayout.incentiveCardWidthFraction)
        .coerceIn(EarningLayout.incentiveCardMinWidth, EarningLayout.incentiveCardMaxWidth)
    val scale = uiScaleForRow(rowWidth)
    return IncentiveCardMetrics(
        width = width,
        height = EarningLayout.incentiveCardBaseHeight * scale,
        radius = EarningLayout.incentiveCardBaseRadius * scale,
        padding = EarningLayout.incentiveCardBasePadding * scale,
        contentGap = EarningLayout.incentiveCardBaseGap * scale,
        labelFontSize = (EarningLayout.incentiveCardBaseLabelSp * scale).sp,
        labelLineHeight = (14f * scale).sp,
        amountFontSize = (EarningLayout.incentiveCardBaseAmountSp * scale).sp,
        amountLineHeight = (EarningLayout.incentiveCardBaseAmountSp * 1.2f * scale).sp,
    )
}

private data class QuickActionMetrics(
    val size: Dp,
    val iconContainerSize: Dp,
    val iconContainerRadius: Dp,
    val iconSize: Dp,
    val labelTopPadding: Dp,
)

private fun quickActionMetrics(rowWidth: Dp): QuickActionMetrics {
    val gapTotal = EarningLayout.quickActionGap * 2
    val size = ((rowWidth - gapTotal) / 3f).coerceIn(
        EarningLayout.quickActionMinSize,
        EarningLayout.quickActionMaxSize,
    )
    val scale = size.value / EarningLayout.quickActionBaseSize.value
    return QuickActionMetrics(
        size = size,
        iconContainerSize = EarningLayout.quickActionIconContainerSize * scale,
        iconContainerRadius = EarningLayout.quickActionIconContainerRadius * scale,
        iconSize = L2BDimens.iconSizeSmall * scale,
        labelTopPadding = L2BDimens.spacingSm * scale,
    )
}

private object EarningTypography {
    val screenTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val walletAmount = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 28.sp,
    )
    val incentiveAmount = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 20.sp,
    )
    val progressTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val statValue = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val guideTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 20.sp,
    )
}

@Composable
fun RentalVendorEarningIncentiveScreen(
    modifier: Modifier = Modifier,
    onBackClick: (() -> Unit)? = null,
    onHelpClick: () -> Unit = {},
    onFilterClick: () -> Unit = {},
    onWithdrawClick: () -> Unit = {},
    onTransferClick: () -> Unit = {},
    onAddMoneyClick: () -> Unit = {},
    walletQuickActionsMode: EarningWalletQuickActionsMode = EarningWalletQuickActionsMode.RentalVendorFull
) {
    RentalVendorEarningIncentiveContent(
        uiState = RentalVendorEarningIncentiveForm(
                walletBalance = "₹ 6,00,000",
                incentiveAmount = "₹ 1,000",
                incentiveProgress = EarningIncentiveProgress(
                    title = "Grab ₹100 extra! Just finish 10 orders.",
                    subtitle = "Don't just earn—earn extra. Grab a ₹100 bonus today!",
                    currentCount = 9,
                    targetCount = 10,
                    progressFraction = 0.48f,
                    progressPercentLabel = "48%",
                ),
                orderStat = EarningPerformanceStat(
                    label = "Order",
                    value = "1223",
                    trendLabel = "+14% Last Months",
                    trendPositive = true,
                ),
                saleStat = EarningPerformanceStat(
                    label = "Sale",
                    value = "₹ 1,00,000",
                    trendLabel = "-12% Last Months",
                    trendPositive = false,
                ),
                incentiveGuideSteps = listOf(
                    EarningIncentiveGuideStep("Share your team invite code.", EarningIncentiveGuideIcon.Share),
                    EarningIncentiveGuideStep("They'll use this code to pair your profile.", EarningIncentiveGuideIcon.Link),
                    EarningIncentiveGuideStep("Then you both can use L2B as a team.", EarningIncentiveGuideIcon.Team),
                ),
            ),
        onBackClick = onBackClick ?: {},
        onHelpClick = onHelpClick,
        onFilterClick = onFilterClick,
        onWithdrawClick = onWithdrawClick,
        onTransferClick = onTransferClick,
        onAddMoneyClick = onAddMoneyClick,
        walletQuickActionsMode = walletQuickActionsMode,
    )
}


@Composable
private fun RentalVendorEarningIncentiveContent(
    uiState: RentalVendorEarningIncentiveForm,
    onBackClick: (() -> Unit)?,
    onHelpClick: () -> Unit,
    onFilterClick: () -> Unit,
    onWithdrawClick: () -> Unit,
    onTransferClick: () -> Unit,
    onAddMoneyClick: () -> Unit,
    walletQuickActionsMode: EarningWalletQuickActionsMode,
    modifier: Modifier = Modifier,
) {
    val showFilter = walletQuickActionsMode == EarningWalletQuickActionsMode.RentalVendorFull
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(L2BColors.White),
    ) {
        EarningIncentiveTopBar(
            onBackClick = onBackClick,
            onFilterClick = onFilterClick,
            onHelpClick = onHelpClick,
            showFilter = showFilter,
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = L2BDimens.spacingXl),
        ) {
            item {
                EarningWalletAndProgressSection(
                    walletBalance = uiState.walletBalance,
                    incentiveAmount = uiState.incentiveAmount,
                    progress = uiState.incentiveProgress,
                )
            }
            item {
                EarningQuickActionsRow(
                    mode = walletQuickActionsMode,
                    onWithdrawClick = onWithdrawClick,
                    onTransferClick = onTransferClick,
                    onAddMoneyClick = onAddMoneyClick,
                    modifier = Modifier.padding(horizontal = EarningLayout.screenPadding),
                )
            }
            item {
                EarningPerformanceStatsRow(
                    orderStat = uiState.orderStat,
                    saleStat = uiState.saleStat,
                    modifier = Modifier.padding(
                        horizontal = EarningLayout.screenPadding,
                        vertical = L2BDimens.spacingMd,
                    ),
                )
            }
            item {
                EarningIncentiveGuideCard(
                    steps = uiState.incentiveGuideSteps,
                    modifier = Modifier.padding(horizontal = EarningLayout.screenPadding),
                )
            }
        }
    }
}

@Composable
private fun EarningIncentiveTopBar(
    onBackClick: (() -> Unit)?,
    onFilterClick: () -> Unit,
    onHelpClick: () -> Unit,
    showFilter: Boolean = true,
) {
    L2BTopBarLayout(containerColor = L2BColors.White) {
        if (onBackClick != null) {
            L2BTopBarBackButton(onClick = onBackClick)
        } else {
            Spacer(modifier = Modifier.width(L2BDimens.topBarBackIconSize))
        }
        Text(
            text = "Earning & Incentive",
            style = EarningTypography.screenTitle,
            color = L2BColors.Neutral1,
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.topBarBackTitleGap),
        )
        if (showFilter) {
            L2BIconButton(
                icon = Icons.Outlined.FilterList,
                onClick = onFilterClick,
                contentDescription = "Filter",
            )
        }
        L2BHelpButton(
            onClick = onHelpClick,
            compact = true,
            modifier = Modifier.padding(start = L2BDimens.spacingXs),
        )
    }
}

@Composable
private fun EarningWalletAndProgressSection(
    walletBalance: String,
    incentiveAmount: String,
    progress: EarningIncentiveProgress,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    var walletSectionHeightPx by remember { mutableIntStateOf(0) }
    var grabCardHeightPx by remember { mutableIntStateOf(0) }
    val grabCardTopPaddingPx = with(density) { L2BDimens.spacingMd.roundToPx() }
    val gradientHeightPx = walletSectionHeightPx + grabCardTopPaddingPx + (grabCardHeightPx / 2)

    Box(modifier = modifier.fillMaxWidth()) {
        if (gradientHeightPx > 0) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(with(density) { gradientHeightPx.toDp() })
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(L2BColors.Primary2, L2BColors.White),
                        ),
                    ),
            )
        }
        Column(modifier = Modifier.fillMaxWidth()) {
            EarningWalletHeroSection(
                walletBalance = walletBalance,
                incentiveAmount = incentiveAmount,
                modifier = Modifier.onSizeChanged { walletSectionHeightPx = it.height },
            )
            EarningIncentiveProgressCard(
                progress = progress,
                modifier = Modifier
                    .padding(
                        start = EarningLayout.screenPadding,
                        end = EarningLayout.screenPadding,
                        top = L2BDimens.spacingMd,
                        bottom = L2BDimens.spacingMd,
                    )
                    .onSizeChanged { grabCardHeightPx = it.height },
            )
        }
    }
}

@Composable
private fun EarningWalletHeroSection(
    walletBalance: String,
    incentiveAmount: String,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = EarningLayout.screenPadding,
                vertical = L2BDimens.spacingLg,
            ),
    ) {
        val incentiveMetrics = incentiveCardMetrics(maxWidth)
        val walletMetrics = walletBalanceMetrics(maxWidth)

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.AccountBalanceWallet,
                        contentDescription = null,
                        tint = L2BColors.Neutral1,
                        modifier = Modifier.size(L2BDimens.iconSize),
                    )
                    Text(
                        text = "Wallet Balance",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral2,
                        modifier = Modifier.padding(start = L2BDimens.spacingSm),
                    )
                }
                Text(
                    text = walletBalance,
                    style = EarningTypography.walletAmount.copy(
                        fontSize = walletMetrics.amountFontSize,
                        lineHeight = walletMetrics.amountLineHeight,
                    ),
                    color = L2BColors.Neutral1,
                    modifier = Modifier.padding(top = walletMetrics.labelToAmountGap),
                )
            }
            EarningIncentiveSummaryCard(
                incentiveAmount = incentiveAmount,
                metrics = incentiveMetrics,
                modifier = Modifier.padding(start = L2BDimens.spacingMd),
            )
        }
    }
}

@Composable
private fun EarningIncentiveSummaryCard(
    incentiveAmount: String,
    metrics: IncentiveCardMetrics,
    modifier: Modifier = Modifier,
) {
    val compactTextStyle = TextStyle(
        platformStyle = PlatformTextStyle(includeFontPadding = false),
    )

    Box(
        modifier = modifier
            .width(metrics.width)
            .heightIn(min = metrics.height)
            .wrapContentHeight(),
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(RoundedCornerShape(metrics.radius))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            L2BColors.Primary5,
                            L2BColors.White.copy(alpha = 0.2f),
                        ),
                    ),
                ),
        )
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(metrics.padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(metrics.contentGap),
        ) {
            Text(
                text = "Incentive",
                style = L2BTheme.typography.subTitle.merge(compactTextStyle).copy(
                    fontSize = metrics.labelFontSize,
                    lineHeight = metrics.labelLineHeight,
                ),
                color = L2BColors.Neutral2,
                textAlign = TextAlign.Center,
                maxLines = 1,
            )
            Text(
                text = incentiveAmount,
                style = EarningTypography.incentiveAmount.merge(compactTextStyle).copy(
                    fontSize = metrics.amountFontSize,
                    lineHeight = metrics.amountLineHeight,
                ),
                color = L2BColors.Neutral1,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun EarningIncentiveProgressCard(
    progress: EarningIncentiveProgress,
    modifier: Modifier = Modifier,
) {
    val cardShape = L2BShapes.card
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(L2BDimens.inputFieldBorder, L2BColors.Neutral8, cardShape),
        shape = cardShape,
        color = L2BColors.White,
        shadowElevation = 0.dp,
    ) {
        Column(modifier = Modifier.padding(L2BDimens.cardPadding)) {
        Text(
            text = progress.title,
            style = EarningTypography.progressTitle,
            color = L2BColors.Neutral1,
        )
        Text(
            text = progress.subtitle,
            style = L2BTheme.typography.subHeading,
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(top = L2BDimens.spacingXs),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd)
                .clip(RoundedCornerShape(EarningLayout.grabProgressPanelRadius))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            L2BColors.Primary5,
                            L2BColors.White.copy(alpha = 0.2f),
                        ),
                    ),
                )
                .padding(EarningLayout.grabProgressPanelPadding),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "${progress.currentCount}/${progress.targetCount}",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral2,
                )
                Text(
                    text = progress.progressPercentLabel,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral2,
                )
            }
            LinearProgressIndicator(
                progress = { progress.progressFraction.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingSm)
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = L2BColors.Primary1,
                trackColor = L2BColors.Neutral5,
                strokeCap = StrokeCap.Round,
                gapSize = 0.dp,
                drawStopIndicator = {},
            )
        }
        }
    }
}

@Composable
private fun EarningQuickActionsRow(
    mode: EarningWalletQuickActionsMode,
    onWithdrawClick: () -> Unit,
    onTransferClick: () -> Unit,
    onAddMoneyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val metrics = quickActionMetrics(maxWidth)
        when (mode) {
            EarningWalletQuickActionsMode.OperatorWithdrawOnly -> {
                val singleButtonMetrics = quickActionMetrics(
                    EarningLayout.quickActionMaxSize * 3 + EarningLayout.quickActionGap * 2,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                ) {
                    EarningQuickActionButton(
                        label = "Withdraw",
                        icon = Icons.Outlined.PhoneAndroid,
                        onClick = onWithdrawClick,
                        metrics = singleButtonMetrics,
                    )
                }
            }
            EarningWalletQuickActionsMode.RentalVendorFull -> {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(
                        EarningLayout.quickActionGap,
                        Alignment.CenterHorizontally,
                    ),
                ) {
                    EarningQuickActionButton(
                        label = "Withdraw",
                        icon = Icons.Outlined.PhoneAndroid,
                        onClick = onWithdrawClick,
                        metrics = metrics,
                    )
                    EarningQuickActionButton(
                        label = "Transfer",
                        icon = Icons.Outlined.SwapHoriz,
                        onClick = onTransferClick,
                        metrics = metrics,
                    )
                    EarningQuickActionButton(
                        label = "Add Money",
                        icon = Icons.Filled.Add,
                        onClick = onAddMoneyClick,
                        metrics = metrics,
                    )
                }
            }
        }
    }
}

@Composable
private fun EarningQuickActionButton(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    metrics: QuickActionMetrics,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.size(metrics.size),
        shape = RoundedCornerShape(EarningLayout.quickActionRadius),
        color = L2BColors.White.copy(alpha = 0f),
        shadowElevation = 0.dp,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Primary4),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            L2BColors.Primary5,
                            L2BColors.White.copy(alpha = 0.2f),
                        ),
                    ),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(metrics.iconContainerSize)
                        .clip(RoundedCornerShape(metrics.iconContainerRadius))
                        .background(L2BColors.White),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = L2BColors.Neutral1,
                        modifier = Modifier.size(metrics.iconSize),
                    )
                }
                Text(
                    text = label,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral1,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = metrics.labelTopPadding),
                )
            }
        }
    }
}

@Composable
private fun EarningPerformanceStatsRow(
    orderStat: EarningPerformanceStat,
    saleStat: EarningPerformanceStat,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
    ) {
        EarningPerformanceStatCard(
            stat = orderStat,
            modifier = Modifier
                .weight(1f)
                .height(EarningLayout.statCardHeight),
        )
        EarningPerformanceStatCard(
            stat = saleStat,
            modifier = Modifier
                .weight(1f)
                .height(EarningLayout.statCardHeight),
        )
    }
}

@Composable
private fun EarningPerformanceStatCard(
    stat: EarningPerformanceStat,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(EarningLayout.statCardRadius),
        color = L2BColors.White,
        shadowElevation = 0.dp,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(L2BDimens.cardPadding),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = stat.label,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral1,
            )
            Column {
                Text(
                    text = stat.value,
                    style = EarningTypography.statValue,
                    color = L2BColors.Neutral1,
                )
                Text(
                    text = stat.trendLabel,
                    style = L2BTheme.typography.subHeading,
                    color = if (stat.trendPositive) L2BColors.Success1 else L2BColors.Danger1,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }
        }
    }
}

@Composable
private fun EarningIncentiveGuideCard(
    steps: List<EarningIncentiveGuideStep>,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(EarningLayout.cardRadius),
        color = L2BColors.White,
        shadowElevation = 0.dp,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(
            modifier = Modifier.padding(L2BDimens.cardPadding),
        ) {
            Text(
                text = "How to Earn Incentive?",
                style = EarningTypography.guideTitle,
                color = L2BColors.Neutral1,
            )
            steps.forEach { step ->
                EarningIncentiveGuideRow(
                    step = step,
                    modifier = Modifier.padding(top = L2BDimens.spacingMd),
                )
            }
        }
    }
}

@Composable
private fun EarningIncentiveGuideRow(
    step: EarningIncentiveGuideStep,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier.size(EarningLayout.guideIconSize),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = step.icon.toImageVector(),
                contentDescription = null,
                tint = L2BColors.Neutral2,
                modifier = Modifier.size(EarningLayout.guideIconSize),
            )
        }
        Text(
            text = step.text,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        )
    }
}

private fun EarningIncentiveGuideIcon.toImageVector(): ImageVector = when (this) {
    EarningIncentiveGuideIcon.Share -> EarningIncentiveGuideIcons.Share
    EarningIncentiveGuideIcon.Link -> EarningIncentiveGuideIcons.Link
    EarningIncentiveGuideIcon.Team -> EarningIncentiveGuideIcons.Team
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorEarningIncentiveScreenPreview() {
    AppTheme {
        RentalVendorEarningIncentiveContent(
            uiState = RentalVendorEarningIncentiveForm(
                walletBalance = "₹ 6,00,000",
                incentiveAmount = "₹ 1,000",
                incentiveProgress = EarningIncentiveProgress(
                    title = "Grab ₹100 extra! Just finish 10 orders.",
                    subtitle = "Don't just earn—earn extra. Grab a ₹100 bonus today!",
                    currentCount = 9,
                    targetCount = 10,
                    progressFraction = 0.48f,
                    progressPercentLabel = "48%",
                ),
                orderStat = EarningPerformanceStat(
                    label = "Order",
                    value = "1223",
                    trendLabel = "+14% Last Months",
                    trendPositive = true,
                ),
                saleStat = EarningPerformanceStat(
                    label = "Sale",
                    value = "₹ 1,00,000",
                    trendLabel = "-12% Last Months",
                    trendPositive = false,
                ),
                incentiveGuideSteps = listOf(
                    EarningIncentiveGuideStep("Share your team invite code.", EarningIncentiveGuideIcon.Share),
                    EarningIncentiveGuideStep("They'll use this code to pair your profile.", EarningIncentiveGuideIcon.Link),
                    EarningIncentiveGuideStep("Then you both can use L2B as a team.", EarningIncentiveGuideIcon.Team),
                ),
            ),
            onBackClick = {},
            onHelpClick = {},
            onFilterClick = {},
            onWithdrawClick = {},
            onTransferClick = {},
            onAddMoneyClick = {},
            walletQuickActionsMode = EarningWalletQuickActionsMode.RentalVendorFull,
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun OperatorEarningIncentiveScreenPreview() {
    AppTheme {
        RentalVendorEarningIncentiveContent(
            uiState = RentalVendorEarningIncentiveForm(
                walletBalance = "₹ 6,00,000",
                incentiveAmount = "₹ 1,000",
                incentiveProgress = EarningIncentiveProgress(
                    title = "Grab ₹100 extra! Just finish 10 orders.",
                    subtitle = "Don't just earn—earn extra. Grab a ₹100 bonus today!",
                    currentCount = 9,
                    targetCount = 10,
                    progressFraction = 0.48f,
                    progressPercentLabel = "48%",
                ),
                orderStat = EarningPerformanceStat(
                    label = "Order",
                    value = "1223",
                    trendLabel = "+14% Last Months",
                    trendPositive = true,
                ),
                saleStat = EarningPerformanceStat(
                    label = "Sale",
                    value = "₹ 1,00,000",
                    trendLabel = "-12% Last Months",
                    trendPositive = false,
                ),
                incentiveGuideSteps = listOf(
                    EarningIncentiveGuideStep("Share your team invite code.", EarningIncentiveGuideIcon.Share),
                    EarningIncentiveGuideStep("They'll use this code to pair your profile.", EarningIncentiveGuideIcon.Link),
                    EarningIncentiveGuideStep("Then you both can use L2B as a team.", EarningIncentiveGuideIcon.Team),
                ),
            ),
            onBackClick = {},
            onHelpClick = {},
            onFilterClick = {},
            onWithdrawClick = {},
            onTransferClick = {},
            onAddMoneyClick = {},
            walletQuickActionsMode = EarningWalletQuickActionsMode.OperatorWithdrawOnly,
        )
    }
}
