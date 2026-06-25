package com.l2b.vendor.feature.rental.presentation.screen.notification

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.icons.NotificationIcons
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.layout.SectionHeader
import com.l2b.vendor.feature.rental.data.mock.NotificationMockData
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorNotificationUiState
import com.l2b.vendor.feature.rental.presentation.state.VendorNotificationAction
import com.l2b.vendor.feature.rental.presentation.state.VendorNotificationBackground
import com.l2b.vendor.feature.rental.presentation.state.VendorNotificationIcon
import com.l2b.vendor.feature.rental.presentation.state.VendorNotificationItem
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalVendorNotificationViewModel

private object NotificationLayout {
    val screenPadding = 16.dp
    val sectionGap = 20.dp
    val rowPaddingVertical = 14.dp
    val iconSize = 22.dp
}

@Composable
fun RentalVendorNotificationScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RentalVendorNotificationViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorNotificationContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onNotificationClick = viewModel::onNotificationClick,
        onSectionSeeAllClick = viewModel::onSectionSeeAllClick,
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorNotificationContent(
    uiState: RentalVendorNotificationUiState,
    onBackClick: () -> Unit,
    onNotificationClick: (String) -> Unit,
    onSectionSeeAllClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(L2BColors.White),
    ) {
        L2BTopBar(
            title = "Notification",
            onBackClick = onBackClick,
            containerColor = L2BColors.White,
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingXl,
            ),
        ) {
            uiState.sections.forEach { section ->
                item(key = "header-${section.id}") {
                    SectionHeader(
                        title = section.title,
                        actionLabel = "See all",
                        onActionClick = { onSectionSeeAllClick(section.id) },
                        modifier = Modifier.padding(horizontal = NotificationLayout.screenPadding),
                    )
                }
                section.items.forEachIndexed { index, item ->
                    item(key = item.id) {
                        VendorNotificationRow(
                            item = item,
                            onClick = { onNotificationClick(item.id) },
                        )
                        if (index < section.items.lastIndex) {
                            HorizontalDivider(
                                thickness = L2BDimens.inputFieldBorder,
                                color = L2BColors.Neutral5,
                            )
                        }
                    }
                }
                item(key = "spacer-${section.id}") {
                    Spacer(modifier = Modifier.height(NotificationLayout.sectionGap))
                }
            }
        }
    }
}

@Composable
private fun VendorNotificationRow(
    item: VendorNotificationItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val rowBackground = when (item.background) {
        VendorNotificationBackground.WarningPink -> L2BColors.Danger4
        VendorNotificationBackground.WarningYellow -> L2BColors.Primary5
        VendorNotificationBackground.Default -> L2BColors.White
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(rowBackground)
            .clickable(onClick = onClick)
            .padding(
                horizontal = NotificationLayout.screenPadding,
                vertical = NotificationLayout.rowPaddingVertical,
            ),
        verticalAlignment = Alignment.Top,
    ) {
        VendorNotificationIconBadge(icon = item.icon)
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            Text(
                text = item.title,
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = item.message,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = L2BDimens.spacingXs),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Column(
            modifier = Modifier
                .width(96.dp)
                .padding(start = L2BDimens.spacingSm),
            horizontalAlignment = Alignment.End,
        ) {
            Text(
                text = item.timeAgo,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
            )
            when (item.action) {
                VendorNotificationAction.ViewDetails -> {
                    Row(
                        modifier = Modifier.padding(top = L2BDimens.spacingXs),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        Text(
                            text = "View Details",
                            style = L2BTheme.typography.subTitle.copy(
                                fontWeight = FontWeight.Normal,
                            ),
                            color = L2BColors.Success1,
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = L2BColors.Success1,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
                VendorNotificationAction.Chevron -> {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = L2BColors.Neutral3,
                        modifier = Modifier
                            .padding(top = L2BDimens.spacingXs)
                            .size(20.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun VendorNotificationIconBadge(icon: VendorNotificationIcon) {
    val (imageVector, tint) = when (icon) {
        VendorNotificationIcon.Alert -> NotificationIcons.Alert to L2BColors.Danger1
        VendorNotificationIcon.Locked -> NotificationIcons.LockKey to L2BColors.Primary2
    }

    Icon(
        imageVector = imageVector,
        contentDescription = null,
        tint = tint,
        modifier = Modifier.size(NotificationLayout.iconSize),
    )
}

@Preview(showBackground = true)
@Composable
private fun RentalVendorNotificationScreenPreview() {
    AppTheme {
        RentalVendorNotificationContent(
            uiState = NotificationMockData.notificationHubState(),
            onBackClick = {},
            onNotificationClick = {},
            onSectionSeeAllClick = {},
            modifier = Modifier.background(L2BColors.White),
        )
    }
}
