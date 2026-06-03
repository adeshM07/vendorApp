package com.l2b.vendor.core.ui.drawer

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material3.DrawerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

data class ProfileMenuItem(
    val label: String,
    val onClick: () -> Unit,
)

@Composable
fun ProfileMenuDrawer(
    drawerState: DrawerState,
    menuItems: List<ProfileMenuItem>,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier,
    header: @Composable () -> Unit = {},
    content: @Composable () -> Unit,
) {
    ModalNavigationDrawer(
        modifier = modifier,
        drawerState = drawerState,
        drawerContent = {
            ProfileMenuDrawerContent(
                menuItems = menuItems,
                onLogout = onLogout,
                header = header,
            )
        },
        content = content,
    )
}

@Composable
fun ProfileMenuDrawerContent(
    menuItems: List<ProfileMenuItem>,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier,
    header: @Composable () -> Unit = {},
) {
    ModalDrawerSheet(modifier = modifier.fillMaxHeight(0.92f)) {
        Column(modifier = Modifier.padding(L2BDimens.cardPadding)) {
            header()
            HorizontalDivider(modifier = Modifier.padding(vertical = L2BDimens.spacingMd))
            menuItems.forEach { item ->
                ProfileMenuRow(label = item.label, onClick = item.onClick)
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = L2BDimens.spacingMd))
            ProfileMenuRow(
                label = "Log out",
                onClick = onLogout,
                trailingIcon = Icons.AutoMirrored.Filled.Logout,
            )
        }
    }
}

@Composable
private fun ProfileMenuRow(
    label: String,
    onClick: () -> Unit,
    trailingIcon: ImageVector? = null,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = L2BDimens.spacingMd),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = L2BTheme.typography.title,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.weight(1f),
        )
        Icon(
            imageVector = trailingIcon ?: Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
