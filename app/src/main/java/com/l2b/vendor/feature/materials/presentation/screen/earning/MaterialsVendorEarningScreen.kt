package com.l2b.vendor.feature.materials.presentation.screen.earning

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.FileDownload
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBarBackButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.designsystem.theme.L2BSemantic
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout
import com.l2b.vendor.core.ui.layout.SectionHeader
import com.l2b.vendor.core.ui.sheet.DateRangeBottomSheet
import com.l2b.vendor.feature.materials.data.mock.MaterialsEarningMockData
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningMetricCard
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningWithdrawalItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsHealthVendorProgress
import com.l2b.vendor.feature.materials.presentation.state.MaterialsVendorEarningUiState
import com.l2b.vendor.feature.materials.presentation.viewmodel.MaterialsVendorEarningViewModel
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.SharedHomeTypography
import java.time.LocalDate

private object MaterialsEarningLayout {
    val screenPadding = 16.dp
    val kpiCardHeight = 78.dp
    val quickActionSize = 84.dp
    val quickActionRadius = 12.dp
    val quickActionIconContainerSize = 34.dp
    val quickActionIconContainerRadius = 10.dp
    val netRevenueCardBaseWidth = 115.dp
    val netRevenueCardBaseHeight = 60.dp
    val netRevenueCardWidthFraction = 115f / 328f
    val netRevenueCardMinWidth = 115.dp
    val netRevenueCardMaxWidth = 148.dp
    val netRevenueCardBaseRadius = 8.dp
    val netRevenueCardBasePadding = 8.dp
    val netRevenueCardBaseGap = 6.dp
    val netRevenueCardBaseLabelSp = 12f
    val netRevenueCardBaseAmountSp = 20f
    val walletLabelToAmountGap = 16.dp
    val walletBaseAmountSp = 24f
    val grabProgressPanelRadius = 12.dp
    val grabProgressPanelPadding = 12.dp
    val withdrawalIconSize = 36.dp
}

private object MaterialsEarningTypography {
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
    val netRevenueAmount = TextStyle(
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
}

private data class NetRevenueCardMetrics(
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

private data class WalletBalanceMetrics(
    val labelToAmountGap: Dp,
    val amountFontSize: TextUnit,
    val amountLineHeight: TextUnit,
)

private fun uiScaleForRow(rowWidth: Dp): Float {
    val cardWidth = (rowWidth * MaterialsEarningLayout.netRevenueCardWidthFraction)
        .coerceIn(
            MaterialsEarningLayout.netRevenueCardMinWidth,
            MaterialsEarningLayout.netRevenueCardMaxWidth,
        )
    return cardWidth.value / MaterialsEarningLayout.netRevenueCardBaseWidth.value
}

private fun walletBalanceMetrics(rowWidth: Dp): WalletBalanceMetrics {
    val scale = uiScaleForRow(rowWidth)
    return WalletBalanceMetrics(
        labelToAmountGap = MaterialsEarningLayout.walletLabelToAmountGap * scale,
        amountFontSize = (MaterialsEarningLayout.walletBaseAmountSp * scale).sp,
        amountLineHeight = (28f * scale).sp,
    )
}

private fun netRevenueCardMetrics(rowWidth: Dp): NetRevenueCardMetrics {
    val width = (rowWidth * MaterialsEarningLayout.netRevenueCardWidthFraction)
        .coerceIn(
            MaterialsEarningLayout.netRevenueCardMinWidth,
            MaterialsEarningLayout.netRevenueCardMaxWidth,
        )
    val scale = uiScaleForRow(rowWidth)
    return NetRevenueCardMetrics(
        width = width,
        height = MaterialsEarningLayout.netRevenueCardBaseHeight * scale,
        radius = MaterialsEarningLayout.netRevenueCardBaseRadius * scale,
        padding = MaterialsEarningLayout.netRevenueCardBasePadding * scale,
        contentGap = MaterialsEarningLayout.netRevenueCardBaseGap * scale,
        labelFontSize = (MaterialsEarningLayout.netRevenueCardBaseLabelSp * scale).sp,
        labelLineHeight = (14f * scale).sp,
        amountFontSize = (MaterialsEarningLayout.netRevenueCardBaseAmountSp * scale).sp,
        amountLineHeight = (MaterialsEarningLayout.netRevenueCardBaseAmountSp * 1.2f * scale).sp,
    )
}

@Composable
fun MaterialsVendorEarningScreen(
    modifier: Modifier = Modifier,
    onBackClick: (() -> Unit)? = null,
    onDownloadReport: (startDate: LocalDate, endDate: LocalDate) -> Unit = { _, _ -> },
    onWithdrawClick: () -> Unit = {},
    onSeeAllWithdrawalsClick: () -> Unit = {},
    viewModel: MaterialsVendorEarningViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MaterialsVendorEarningContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onDownloadReport = onDownloadReport,
        onWithdrawClick = onWithdrawClick,
        onSeeAllWithdrawalsClick = onSeeAllWithdrawalsClick,
        modifier = modifier,
    )
}

@Composable
private fun MaterialsVendorEarningContent(
    uiState: MaterialsVendorEarningUiState,
    onBackClick: (() -> Unit)?,
    onDownloadReport: (startDate: LocalDate, endDate: LocalDate) -> Unit,
    onWithdrawClick: () -> Unit,
    onSeeAllWithdrawalsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showDownloadReportSheet by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(L2BColors.White),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            MaterialsEarningTopBar(
                onBackClick = onBackClick,
                onDownloadReportClick = { showDownloadReportSheet = true },
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = L2BDimens.spacingXl),
            ) {
            item {
                MaterialsEarningHeroAndMetricsSection(
                    walletBalance = uiState.walletBalance,
                    netRevenue = uiState.netRevenue,
                    metricCards = uiState.metricCards,
                )
            }
            item {
                MaterialsHealthVendorStatusCard(
                    progress = uiState.healthVendorProgress,
                    modifier = Modifier.padding(
                        horizontal = MaterialsEarningLayout.screenPadding,
                        vertical = L2BDimens.spacingMd,
                    ),
                )
            }
            item {
                MaterialsEarningWithdrawButton(
                    onClick = onWithdrawClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = MaterialsEarningLayout.screenPadding),
                )
            }
            item {
                SectionHeader(
                    title = "Recent Withdrawals",
                    actionLabel = "See all",
                    onActionClick = onSeeAllWithdrawalsClick,
                    modifier = Modifier.padding(
                        start = MaterialsEarningLayout.screenPadding,
                        end = MaterialsEarningLayout.screenPadding,
                        top = L2BDimens.spacingLg,
                        bottom = L2BDimens.spacingSm,
                    ),
                )
            }
            items(
                items = uiState.recentWithdrawals,
                key = { it.id },
            ) { withdrawal ->
                MaterialsEarningWithdrawalRow(
                    item = withdrawal,
                    modifier = Modifier.padding(
                        horizontal = MaterialsEarningLayout.screenPadding,
                        vertical = L2BDimens.spacingXs,
                    ),
                )
            }
        }
        }
        DateRangeBottomSheet(
            visible = showDownloadReportSheet,
            onDismiss = { showDownloadReportSheet = false },
            onDownload = { startDate, endDate ->
                showDownloadReportSheet = false
                onDownloadReport(startDate, endDate)
            },
        )
    }
}

@Composable
private fun MaterialsEarningTopBar(
    onBackClick: (() -> Unit)?,
    onDownloadReportClick: () -> Unit,
) {
    L2BTopBarLayout(containerColor = L2BColors.White) {
        if (onBackClick != null) {
            L2BTopBarBackButton(onClick = onBackClick)
        } else {
            Spacer(modifier = Modifier.width(L2BDimens.topBarBackIconSize))
        }
        Text(
            text = "Earning",
            style = MaterialsEarningTypography.screenTitle,
            color = L2BColors.Neutral1,
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.topBarBackTitleGap),
        )
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onDownloadReportClick)
                .padding(horizontal = L2BDimens.spacingXs, vertical = L2BDimens.spacingXs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Download Report",
                style = L2BTheme.typography.subHeading,
                color = L2BSemantic.success,
            )
            Icon(
                imageVector = Icons.Outlined.FileDownload,
                contentDescription = null,
                tint = L2BSemantic.success,
                modifier = Modifier
                    .padding(start = 4.dp)
                    .size(18.dp),
            )
        }
    }
}

@Composable
private fun MaterialsEarningHeroAndMetricsSection(
    walletBalance: String,
    netRevenue: String,
    metricCards: List<MaterialsEarningMetricCard>,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    var heroHeightPx by remember { mutableIntStateOf(0) }
    val metricsTopPaddingPx = with(density) { L2BDimens.spacingMd.roundToPx() }
    val firstMetricsRowHeightPx = with(density) { MaterialsEarningLayout.kpiCardHeight.roundToPx() }
    val gradientHeightPx = heroHeightPx + metricsTopPaddingPx + firstMetricsRowHeightPx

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
            MaterialsEarningWalletHero(
                walletBalance = walletBalance,
                netRevenue = netRevenue,
                modifier = Modifier.onSizeChanged { heroHeightPx = it.height },
            )
            MaterialsEarningMetricsGrid(
                cards = metricCards,
                modifier = Modifier
                    .padding(
                        start = MaterialsEarningLayout.screenPadding,
                        end = MaterialsEarningLayout.screenPadding,
                        top = L2BDimens.spacingMd,
                        bottom = L2BDimens.spacingMd,
                    ),
            )
        }
    }
}

@Composable
private fun MaterialsEarningWalletHero(
    walletBalance: String,
    netRevenue: String,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = MaterialsEarningLayout.screenPadding,
                vertical = L2BDimens.spacingLg,
            ),
    ) {
        val netRevenueMetrics = netRevenueCardMetrics(maxWidth)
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
                    style = MaterialsEarningTypography.walletAmount.copy(
                        fontSize = walletMetrics.amountFontSize,
                        lineHeight = walletMetrics.amountLineHeight,
                    ),
                    color = L2BColors.Neutral1,
                    modifier = Modifier.padding(top = walletMetrics.labelToAmountGap),
                )
            }
            MaterialsNetRevenueCard(
                netRevenue = netRevenue,
                metrics = netRevenueMetrics,
                modifier = Modifier.padding(start = L2BDimens.spacingMd),
            )
        }
    }
}

@Composable
private fun MaterialsNetRevenueCard(
    netRevenue: String,
    metrics: NetRevenueCardMetrics,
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
                text = "Net Revenue",
                style = L2BTheme.typography.subTitle.merge(compactTextStyle).copy(
                    fontSize = metrics.labelFontSize,
                    lineHeight = metrics.labelLineHeight,
                ),
                color = L2BColors.Neutral2,
                textAlign = TextAlign.Center,
                maxLines = 1,
            )
            Text(
                text = netRevenue,
                style = MaterialsEarningTypography.netRevenueAmount.merge(compactTextStyle).copy(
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
private fun MaterialsEarningMetricsGrid(
    cards: List<MaterialsEarningMetricCard>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        cards.chunked(2).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                row.forEach { card ->
                    MaterialsEarningMetricCardItem(
                        card = card,
                        modifier = Modifier
                            .weight(1f)
                            .height(MaterialsEarningLayout.kpiCardHeight),
                    )
                }
                if (row.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun MaterialsEarningMetricCardItem(
    card: MaterialsEarningMetricCard,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(L2BDimens.spacingMd),
        color = L2BColors.White,
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = card.label,
                style = SharedHomeTypography.kpiLabel,
                color = L2BColors.Neutral1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Column {
                Text(
                    text = card.value,
                    style = SharedHomeTypography.kpiValue,
                    color = L2BColors.Neutral1,
                )
                Text(
                    text = card.trendLabel,
                    style = SharedHomeTypography.kpiTrend,
                    color = if (card.trendPositive) L2BColors.Success1 else L2BColors.Danger1,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }
        }
    }
}

@Composable
private fun MaterialsHealthVendorStatusCard(
    progress: MaterialsHealthVendorProgress,
    modifier: Modifier = Modifier,
) {
    val cardShape = L2BShapes.card
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = cardShape,
        color = L2BColors.White,
        shadowElevation = 2.dp,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(modifier = Modifier.padding(L2BDimens.cardPadding)) {
            Text(
                text = progress.title,
                style = MaterialsEarningTypography.progressTitle,
                color = L2BColors.Neutral1,
            )
            Text(
                text = progress.subtitle,
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = L2BDimens.spacingXs),
            )
            val progressPanelShape = RoundedCornerShape(MaterialsEarningLayout.grabProgressPanelRadius)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingMd),
                shape = progressPanelShape,
                color = L2BColors.Primary5,
                border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Primary4),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    L2BColors.Primary5,
                                    L2BColors.White.copy(alpha = 0.2f),
                                ),
                            ),
                        )
                        .padding(MaterialsEarningLayout.grabProgressPanelPadding),
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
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
    }
}

@Composable
private fun MaterialsEarningWithdrawButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            onClick = onClick,
            modifier = Modifier.size(MaterialsEarningLayout.quickActionSize),
            shape = RoundedCornerShape(MaterialsEarningLayout.quickActionRadius),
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
                            .size(MaterialsEarningLayout.quickActionIconContainerSize)
                            .clip(RoundedCornerShape(MaterialsEarningLayout.quickActionIconContainerRadius))
                            .background(L2BColors.White),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.Logout,
                            contentDescription = null,
                            tint = L2BColors.Neutral1,
                            modifier = Modifier.size(L2BDimens.iconSizeSmall),
                        )
                    }
                    Text(
                        text = "Withdraw",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = L2BDimens.spacingSm),
                    )
                }
            }
        }
    }
}

@Composable
private fun MaterialsEarningWithdrawalRow(
    item: MaterialsEarningWithdrawalItem,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(MaterialsEarningLayout.withdrawalIconSize)
                .clip(CircleShape)
                .background(
                    if (item.isCredit) L2BColors.Success4 else L2BColors.Primary5,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = if (item.isCredit) Icons.Filled.Add else Icons.Outlined.Remove,
                contentDescription = null,
                tint = if (item.isCredit) L2BColors.Success1 else L2BColors.Primary1,
                modifier = Modifier.size(20.dp),
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = L2BDimens.spacingMd),
        ) {
            Text(
                text = item.bankName,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral1,
            )
            Text(
                text = item.timestamp,
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
        Text(
            text = item.amount,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral1,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MaterialsVendorEarningScreenPreview() {
    AppTheme {
        MaterialsVendorEarningContent(
            uiState = MaterialsEarningMockData.uiState(),
            onBackClick = {},
            onDownloadReport = { _, _ -> },
            onWithdrawClick = {},
            onSeeAllWithdrawalsClick = {},
        )
    }
}
