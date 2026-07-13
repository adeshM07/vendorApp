package com.l2b.vendor.feature.materials.presentation.screen

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.navigation.L2BBottomNavBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.dialog.LogoutConfirmationDialog
import com.l2b.vendor.core.ui.drawer.ProfileMenuDrawer
import com.l2b.vendor.core.ui.drawer.ProfileMenuHeaderCard
import com.l2b.vendor.core.ui.layout.SectionHeader
import com.l2b.vendor.feature.materials.data.mock.MaterialsHomeMockData
import com.l2b.vendor.feature.materials.data.mock.MaterialsProfileMenuMockData
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsHomeHeroPanel
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsHomeShellConfig
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsKpiGrid
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsOrderPlacedCard
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsUpcomingOrderCard
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningTransactionFilter
import com.l2b.vendor.feature.materials.presentation.state.MaterialsVendorHomeUiState
import com.l2b.vendor.feature.materials.presentation.viewmodel.MaterialsVendorHomeViewModel
import com.l2b.vendor.feature.materials.presentation.screen.earning.MaterialsVendorEarningScreen
import com.l2b.vendor.feature.materials.presentation.screen.lifecycle.MaterialsVendorOrderLifecycleScreen
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.overlapPrevious
import kotlinx.coroutines.launch

private object MaterialsHomeLayout {
    val screenPadding = 16.dp
    val sectionGap = 24.dp
    val kpiToUpcomingSectionGap = 8.dp
    val upcomingSectionGap = 16.dp
    val upcomingTitleToCardsGap = 4.dp
}

/** FR-MAT-007 / FR-MAT-009 — Materials Vendor Home Dashboard with 4-tab shell. */
@Composable
fun MaterialsVendorHomeScreen(
    onSeeAllUpcomingOrders: () -> Unit = {},
    onCompletedOrderClick: (String) -> Unit = {},
    onActiveOrderClick: (String) -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onAccountClick: () -> Unit = {},
    onKycClick: () -> Unit = {},
    onTaxationClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    onLanguageClick: () -> Unit = {},
    onReferClick: () -> Unit = {},
    onFaqClick: () -> Unit = {},
    onTermsClick: () -> Unit = {},
    onPoliciesClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    onWithdrawClick: () -> Unit = {},
    onSeeAllEarningTransactionsClick: (MaterialsEarningTransactionFilter) -> Unit = {},
    onAddProductClick: () -> Unit = {},
    onProductClick: (String) -> Unit = {},
    onLogoutClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: MaterialsVendorHomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.syncCatalogState()
    }

    MaterialsVendorHomeContent(
        uiState = uiState,
        onBottomNavSelected = viewModel::onBottomNavSelected,
        onPeriodFilterSelected = viewModel::onPeriodFilterSelected,
        onToggleOrderDetails = viewModel::onToggleOrderDetails,
        onAcceptOrder = viewModel::onAcceptOrder,
        onDeclineOrder = viewModel::onDeclineOrder,
        onSeeAllUpcomingOrders = onSeeAllUpcomingOrders,
        onCompletedOrderClick = onCompletedOrderClick,
        onActiveOrderClick = onActiveOrderClick,
        onNotificationClick = onNotificationClick,
        onAccountClick = onAccountClick,
        onKycClick = onKycClick,
        onTaxationClick = onTaxationClick,
        onHelpClick = onHelpClick,
        onLanguageClick = onLanguageClick,
        onReferClick = onReferClick,
        onFaqClick = onFaqClick,
        onTermsClick = onTermsClick,
        onPoliciesClick = onPoliciesClick,
        onSettingsClick = onSettingsClick,
        onWithdrawClick = onWithdrawClick,
        onSeeAllEarningTransactionsClick = onSeeAllEarningTransactionsClick,
        onAddProductClick = onAddProductClick,
        onProductClick = onProductClick,
        onLogoutClick = onLogoutClick,
        modifier = modifier,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MaterialsVendorHomeContent(
    uiState: MaterialsVendorHomeUiState,
    onBottomNavSelected: (Int) -> Unit,
    onPeriodFilterSelected: (com.l2b.vendor.feature.rental.presentation.state.RentalHomePeriodFilter) -> Unit,
    onToggleOrderDetails: (String) -> Unit,
    onAcceptOrder: (String) -> Unit,
    onDeclineOrder: (String) -> Unit,
    onSeeAllUpcomingOrders: () -> Unit,
    onCompletedOrderClick: (String) -> Unit,
    onActiveOrderClick: (String) -> Unit,
    onNotificationClick: () -> Unit,
    onAccountClick: () -> Unit,
    onKycClick: () -> Unit,
    onTaxationClick: () -> Unit,
    onHelpClick: () -> Unit,
    onLanguageClick: () -> Unit,
    onReferClick: () -> Unit,
    onFaqClick: () -> Unit,
    onTermsClick: () -> Unit,
    onPoliciesClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onWithdrawClick: () -> Unit,
    onSeeAllEarningTransactionsClick: (MaterialsEarningTransactionFilter) -> Unit,
    onAddProductClick: () -> Unit,
    onProductClick: (String) -> Unit,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val layoutDirection = LocalLayoutDirection.current
    val view = LocalView.current
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showLogoutDialog by remember { mutableStateOf(false) }
    val closeDrawer: () -> Unit = { scope.launch { drawerState.close() } }

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = uiState.selectedBottomNavIndex != 1
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        ProfileMenuDrawer(
            drawerState = drawerState,
            menuItems = MaterialsProfileMenuMockData.menuItems(
                onAccountClick = {
                    closeDrawer()
                    onAccountClick()
                },
                onKycClick = {
                    closeDrawer()
                    onKycClick()
                },
                onInventoryClick = {
                    closeDrawer()
                    onBottomNavSelected(3)
                },
                onTaxationClick = {
                    closeDrawer()
                    onTaxationClick()
                },
                onHelpClick = {
                    closeDrawer()
                    onHelpClick()
                },
                onLanguageClick = {
                    closeDrawer()
                    onLanguageClick()
                },
                onReferClick = {
                    closeDrawer()
                    onReferClick()
                },
                onFaqClick = {
                    closeDrawer()
                    onFaqClick()
                },
                onTermsClick = {
                    closeDrawer()
                    onTermsClick()
                },
                onPoliciesClick = {
                    closeDrawer()
                    onPoliciesClick()
                },
                onSettingsClick = {
                    closeDrawer()
                    onSettingsClick()
                },
            ),
            onLogout = { showLogoutDialog = true },
            header = {
                ProfileMenuHeaderCard(
                    name = uiState.vendorName,
                    companyId = uiState.companyId,
                    photoRes = R.drawable.ic_vendor_profile_photo,
                    idLabel = "Vendor Id",
                )
            },
        ) {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = L2BColors.White,
                bottomBar = {
                    Column(modifier = Modifier.navigationBarsPadding()) {
                        L2BBottomNavBar(
                            items = MaterialsHomeShellConfig.bottomNavItems,
                            selectedIndex = uiState.selectedBottomNavIndex,
                            onItemClick = onBottomNavSelected,
                        )
                    }
                },
            ) { innerPadding ->
                when (uiState.selectedBottomNavIndex) {
                    0 -> MaterialsVendorOrderLifecycleScreen(
                        onBackClick = {},
                        onHelpClick = onHelpClick,
                        onCompletedOrderClick = onCompletedOrderClick,
                        onActiveOrderClick = onActiveOrderClick,
                        showBackButton = false,
                        modifier = Modifier.padding(
                            start = innerPadding.calculateLeftPadding(layoutDirection),
                            end = innerPadding.calculateRightPadding(layoutDirection),
                            bottom = innerPadding.calculateBottomPadding(),
                        ),
                    )
                    1 -> MaterialsHomeDashboard(
                        uiState = uiState,
                        onPeriodFilterSelected = onPeriodFilterSelected,
                        onSeeAllUpcomingOrders = onSeeAllUpcomingOrders,
                        onNotificationClick = onNotificationClick,
                        onProfileClick = { scope.launch { drawerState.open() } },
                        onToggleOrderDetails = onToggleOrderDetails,
                        onAcceptOrder = onAcceptOrder,
                        onDeclineOrder = onDeclineOrder,
                        modifier = Modifier.padding(
                            start = innerPadding.calculateLeftPadding(layoutDirection),
                            end = innerPadding.calculateRightPadding(layoutDirection),
                            bottom = innerPadding.calculateBottomPadding(),
                        ),
                    )
                    2 -> MaterialsVendorEarningScreen(
                        onBackClick = { onBottomNavSelected(1) },
                        onWithdrawClick = onWithdrawClick,
                        onSeeAllTransactionsClick = onSeeAllEarningTransactionsClick,
                        modifier = Modifier.padding(
                            start = innerPadding.calculateLeftPadding(layoutDirection),
                            end = innerPadding.calculateRightPadding(layoutDirection),
                            bottom = innerPadding.calculateBottomPadding(),
                        ),
                    )
                    3 -> MaterialsVendorInventoryScreen(
                        onBack = { onBottomNavSelected(1) },
                        onSaveChanges = { onBottomNavSelected(1) },
                        onAddProductClick = onAddProductClick,
                        onProductClick = onProductClick,
                        modifier = Modifier.padding(
                            start = innerPadding.calculateLeftPadding(layoutDirection),
                            end = innerPadding.calculateRightPadding(layoutDirection),
                            bottom = innerPadding.calculateBottomPadding(),
                        ),
                    )
                }
            }
        }

        if (showLogoutDialog) {
            LogoutConfirmationDialog(
                onDismiss = { showLogoutDialog = false },
                onConfirm = {
                    showLogoutDialog = false
                    closeDrawer()
                    onLogoutClick()
                },
            )
        }
    }
}

@Composable
private fun MaterialsHomeDashboard(
    uiState: MaterialsVendorHomeUiState,
    onPeriodFilterSelected: (com.l2b.vendor.feature.rental.presentation.state.RentalHomePeriodFilter) -> Unit,
    onSeeAllUpcomingOrders: () -> Unit,
    onNotificationClick: () -> Unit,
    onProfileClick: () -> Unit,
    onToggleOrderDetails: (String) -> Unit,
    onAcceptOrder: (String) -> Unit,
    onDeclineOrder: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = MaterialsHomeLayout.sectionGap),
    ) {
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                MaterialsHomeHeroPanel(
                    greeting = uiState.greeting,
                    periodFilter = uiState.periodFilter,
                    onPeriodFilterSelected = onPeriodFilterSelected,
                    notificationCount = uiState.notificationCount,
                    currentEarning = uiState.currentEarning,
                    earningTrendPoints = uiState.earningTrendPoints,
                    slaLabel = uiState.slaLabel,
                    periodChangeLabel = uiState.periodChangeLabel,
                    periodChangePositive = uiState.periodChangePositive,
                    earningBreakdown = uiState.earningBreakdown,
                    onNotificationClick = onNotificationClick,
                    onProfileClick = onProfileClick,
                    horizontalPadding = MaterialsHomeLayout.screenPadding,
                )
                MaterialsKpiGrid(
                    cards = uiState.kpiCards,
                    modifier = Modifier
                        .overlapPrevious(MaterialsHomeShellConfig.kpiHeaderOverlap)
                        .padding(horizontal = MaterialsHomeLayout.screenPadding),
                )
                Spacer(modifier = Modifier.height(MaterialsHomeLayout.kpiToUpcomingSectionGap))
            }
        }

        if (uiState.upcomingOrders.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "Upcoming Orders",
                    actionLabel = "See all",
                    onActionClick = onSeeAllUpcomingOrders,
                    modifier = Modifier.padding(horizontal = MaterialsHomeLayout.screenPadding),
                )
            }
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = MaterialsHomeLayout.upcomingTitleToCardsGap),
                    contentPadding = PaddingValues(horizontal = MaterialsHomeLayout.screenPadding),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(uiState.upcomingOrders, key = { it.id }) { order ->
                        MaterialsUpcomingOrderCard(order = order)
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.height(MaterialsHomeLayout.upcomingSectionGap))
            }
        }

        item {
            SectionHeader(
                title = "Orders",
                modifier = Modifier
                    .padding(horizontal = MaterialsHomeLayout.screenPadding)
                    .padding(
                        top = if (uiState.upcomingOrders.isEmpty()) {
                            MaterialsHomeLayout.sectionGap
                        } else {
                            0.dp
                        },
                    ),
            )
        }

        if (uiState.orderPlacedQueue.isEmpty()) {
            item {
                MaterialsEmptyOrdersMessage(
                    hasCatalog = uiState.hasCatalog,
                    modifier = Modifier.padding(horizontal = MaterialsHomeLayout.screenPadding),
                )
            }
        } else {
            items(uiState.orderPlacedQueue, key = { it.id }) { order ->
                MaterialsOrderPlacedCard(
                    order = order,
                    expanded = order.id in uiState.expandedOrderIds,
                    onToggleDetails = { onToggleOrderDetails(order.id) },
                    onDecline = { onDeclineOrder(order.id) },
                    onAccept = { onAcceptOrder(order.id) },
                    modifier = Modifier.padding(
                        horizontal = MaterialsHomeLayout.screenPadding,
                        vertical = 6.dp,
                    ),
                )
            }
        }
    }
}

@Composable
private fun MaterialsEmptyOrdersMessage(
    hasCatalog: Boolean,
    modifier: Modifier = Modifier,
) {
    val message = if (hasCatalog) {
        "No new order requests right now."
    } else {
        "Import your inventory CSV to start receiving material orders."
    }
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = message,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            textAlign = TextAlign.Center,
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorHomeScreenPreview() {
    AppTheme {
        MaterialsVendorHomeContent(
            uiState = MaterialsHomeMockData.homeUiState(),
            onBottomNavSelected = {},
            onPeriodFilterSelected = {},
            onToggleOrderDetails = {},
            onAcceptOrder = {},
            onDeclineOrder = {},
            onSeeAllUpcomingOrders = {},
            onCompletedOrderClick = {},
            onActiveOrderClick = {},
            onNotificationClick = {},
            onAccountClick = {},
            onKycClick = {},
            onTaxationClick = {},
            onHelpClick = {},
            onLanguageClick = {},
            onReferClick = {},
            onFaqClick = {},
            onTermsClick = {},
            onPoliciesClick = {},
            onSettingsClick = {},
            onWithdrawClick = {},
            onSeeAllEarningTransactionsClick = {},
            onAddProductClick = {},
            onProductClick = {},
            onLogoutClick = {},
        )
    }
}
