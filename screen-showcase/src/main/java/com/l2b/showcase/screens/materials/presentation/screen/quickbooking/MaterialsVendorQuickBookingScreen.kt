package com.l2b.showcase.screens.materials.presentation.screen.quickbooking

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.l2b.showcase.foundation.components.button.L2BIconButton
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.foundation.theme.L2BDimens
import com.l2b.showcase.foundation.theme.L2BTheme
import com.l2b.showcase.ui.components.navigation.L2BTopBarLayout
import com.l2b.showcase.screens.materials.data.mock.MaterialsQuickOrderMockData
import com.l2b.showcase.screens.materials.presentation.screen.home.MaterialsOrderPlacedCard
import com.l2b.showcase.screens.materials.presentation.state.MaterialsHomeOrderPlaced
import com.l2b.showcase.screens.materials.presentation.state.MaterialsOrderCardDisplayMode

@Composable
fun MaterialsVendorQuickBookingScreen(
    orders: List<MaterialsHomeOrderPlaced> = emptyList(),
    onCloseClick: () -> Unit = {},
    onDecline: (String) -> Unit = { _ -> },
    onAccept: (String) -> Unit = { _ -> },
    modifier: Modifier = Modifier
) {
    val expandedOrderIds = remember { mutableStateMapOf<String, Boolean>() }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            MaterialsQuickBookingTopBar(onCloseClick = onCloseClick)
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                horizontal = L2BDimens.screenPadding,
                vertical = L2BDimens.spacingMd,
            ),
            verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
        ) {
            items(orders, key = { it.id }) { order ->
                val expanded = expandedOrderIds[order.id] == true
                MaterialsOrderPlacedCard(
                    order = order,
                    expanded = expanded,
                    onToggleDetails = {
                        expandedOrderIds[order.id] = !expanded
                    },
                    onDecline = { onDecline(order.id) },
                    onAccept = { onAccept(order.id) },
                    displayMode = MaterialsOrderCardDisplayMode.QuickBookingTakeover,
                )
            }
        }
    }
}

@Composable
private fun MaterialsQuickBookingTopBar(
    onCloseClick: () -> Unit,
) {
    L2BTopBarLayout(containerColor = L2BColors.White) {
        L2BIconButton(
            icon = Icons.Default.Close,
            onClick = onCloseClick,
            contentDescription = "Close",
        )
        Text(
            text = "Quick Booking",
            style = L2BTheme.typography.title.copy(fontSize = 20.sp),
            color = L2BColors.Neutral1,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f),
        )
        Box(modifier = Modifier.size(L2BDimens.topBarBackIconSize))
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorQuickBookingScreenPreview() {
    AppTheme {
        MaterialsVendorQuickBookingScreen(
            orders = MaterialsQuickOrderMockData.pendingOrders(),
            onCloseClick = {},
            onDecline = {},
            onAccept = {},
        )
    }
}
