package com.l2b.vendor.feature.materials.presentation.screen.earning

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.feature.materials.data.mock.MaterialsEarningMockData
import com.l2b.vendor.feature.materials.data.mock.MaterialsPenaltyHistoryMockData
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningTransactionFilter
import com.l2b.vendor.feature.materials.presentation.state.MaterialsPenaltyHistoryItem

private object EarningHistoryLayout {
    val screenPadding = 16.dp
    val cardGap = 12.dp
    val sectionGap = 16.dp
}

@Composable
fun MaterialsVendorEarningHistoryScreen(
    filter: MaterialsEarningTransactionFilter,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val transactions = remember(filter) {
        MaterialsEarningMockData.uiState().transactions.filter { filter.matches(it.type) }
    }
    val penaltyItems = remember { MaterialsPenaltyHistoryMockData.items() }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .navigationBarsPadding(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBar(
                title = filter.historyScreenTitle,
                onBackClick = onBackClick,
                onHelpClick = onHelpClick,
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = EarningHistoryLayout.screenPadding,
                end = EarningHistoryLayout.screenPadding,
                top = EarningHistoryLayout.sectionGap,
                bottom = L2BDimens.spacingXl,
            ),
            verticalArrangement = Arrangement.spacedBy(
                EarningHistoryLayout.cardGap,
            ),
        ) {
            item {
                Text(
                    text = filter.historySectionTitle,
                    style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                    modifier = Modifier.padding(bottom = L2BDimens.spacingSm),
                )
            }
            if (filter == MaterialsEarningTransactionFilter.Penalties) {
                items(penaltyItems, key = { it.id }) { item ->
                    MaterialsPenaltyHistoryCard(item = item)
                }
            } else {
                items(transactions, key = { it.id }) { transaction ->
                    MaterialsEarningTransactionRow(transaction = transaction)
                }
            }
        }
    }
}

@Composable
private fun MaterialsPenaltyHistoryCard(
    item: MaterialsPenaltyHistoryItem,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(L2BDimens.spacingMd),
        color = L2BColors.White,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
        shadowElevation = 0.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(L2BDimens.cardPadding),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = item.title,
                    style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = item.amount,
                    style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                )
            }
            HorizontalDivider(
                modifier = Modifier.padding(vertical = L2BDimens.spacingMd),
                thickness = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
            )
            L2BDetailRow(
                label = "Date",
                value = item.date,
            )
            L2BDetailRow(
                label = "Order ID",
                value = item.orderId,
                modifier = Modifier.padding(top = L2BDimens.spacingSm),
            )
            L2BDetailRow(
                label = "Reason / Topic of Concern",
                value = item.reason,
                modifier = Modifier.padding(top = L2BDimens.spacingSm),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MaterialsVendorPenaltyHistoryPreview() {
    AppTheme {
        MaterialsVendorEarningHistoryScreen(
            filter = MaterialsEarningTransactionFilter.Penalties,
            onBackClick = {},
        )
    }
}
