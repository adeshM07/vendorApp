package com.l2b.vendor.feature.rental.presentation.screen.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Cloud
import androidx.compose.material.icons.outlined.Contacts
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.permission.L2BPermissionToggleRow
import com.l2b.vendor.feature.rental.data.mock.SettingsMockData
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorSettingsUiState
import com.l2b.vendor.feature.rental.presentation.state.SettingsPermissionId
import com.l2b.vendor.feature.rental.presentation.state.SettingsPermissionToggle
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalVendorSettingsViewModel

private object SettingsLayout {
    val screenPadding = 16.dp
    val sectionTitleBottomSpacing = 12.dp
    val permissionRowPaddingVertical = 14.dp
}

@Composable
fun RentalVendorSettingsScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RentalVendorSettingsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorSettingsContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onPermissionToggleChanged = viewModel::onPermissionToggleChanged,
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorSettingsContent(
    uiState: RentalVendorSettingsUiState,
    onBackClick: () -> Unit,
    onPermissionToggleChanged: (SettingsPermissionId, Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(L2BColors.White)
            .navigationBarsPadding(),
    ) {
        L2BTopBar(
            title = "Settings",
            onBackClick = onBackClick,
            containerColor = L2BColors.White,
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = SettingsLayout.screenPadding,
                end = SettingsLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingXl,
            ),
        ) {
            item {
                L2BElevatedListCard {
                    Text(
                        text = "Permissions",
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                        modifier = Modifier.padding(bottom = SettingsLayout.sectionTitleBottomSpacing),
                    )
                    uiState.permissions.forEachIndexed { index, permission ->
                        L2BPermissionToggleRow(
                            title = permission.label,
                            icon = permission.id.toIcon(),
                            checked = permission.enabled,
                            onCheckedChange = { enabled ->
                                onPermissionToggleChanged(permission.id, enabled)
                            },
                            verticalPadding = SettingsLayout.permissionRowPaddingVertical,
                        )
                        if (index < uiState.permissions.lastIndex) {
                            HorizontalDivider(
                                thickness = L2BDimens.inputFieldBorder,
                                color = L2BColors.Neutral5,
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun SettingsPermissionId.toIcon(): ImageVector = when (this) {
    SettingsPermissionId.Notification -> Icons.Outlined.Notifications
    SettingsPermissionId.GpsLocation -> Icons.Outlined.LocationOn
    SettingsPermissionId.CameraAccess -> Icons.Outlined.CameraAlt
    SettingsPermissionId.ContactsAccess -> Icons.Outlined.Contacts
    SettingsPermissionId.GalleryMedia -> Icons.Outlined.Folder
    SettingsPermissionId.Calendar -> Icons.Outlined.CalendarMonth
    SettingsPermissionId.BackgroundDataUsage -> Icons.Outlined.Cloud
    SettingsPermissionId.Microphone -> Icons.Outlined.Mic
}

@Preview(showBackground = true)
@Composable
private fun RentalVendorSettingsScreenPreview() {
    AppTheme {
        RentalVendorSettingsContent(
            uiState = SettingsMockData.settingsState(),
            onBackClick = {},
            onPermissionToggleChanged = { _, _ -> },
            modifier = Modifier.background(L2BColors.White),
        )
    }
}
