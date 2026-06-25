package com.l2b.vendor.core.ui.drawer

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme

data class ProfileMenuItem(
    val label: String,
    val icon: ImageVector,
    val onClick: () -> Unit,
)

private object ProfileMenuLayout {
    val drawerWidthFraction = 0.88f
    val drawerCornerRadius = 16.dp
    val headerCornerRadius = 12.dp
    val avatarSize = 56.dp
    val menuIconSize = 22.dp
    val rowPaddingVertical = 14.dp
    val companyIdBadgeRadius = 12.dp
    val companyIdBadgePaddingHorizontal = 12.dp
    val companyIdBadgePaddingVertical = 6.dp
    val menuListCornerRadius = 12.dp
    val menuListPaddingHorizontal = 12.dp
}

private object ProfileCompanyIdBadgeStyle {
    val gradientTop = Color(0xFFFFFFFF)
    val gradientBottom = Color(0xFFFFDB9B)
    val innerShadowColor = Color(0xFFFEFEFE).copy(alpha = 0.38f)
    val innerShadowOffsetY = 1.dp
    val innerShadowBlur = 3.2.dp
}

@OptIn(ExperimentalMaterial3Api::class)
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileMenuDrawerContent(
    menuItems: List<ProfileMenuItem>,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier,
    header: @Composable () -> Unit = {},
) {
    ModalDrawerSheet(
        modifier = modifier
            .fillMaxWidth(ProfileMenuLayout.drawerWidthFraction)
            .fillMaxHeight(),
        drawerShape = RoundedCornerShape(
            topEnd = ProfileMenuLayout.drawerCornerRadius,
            bottomEnd = ProfileMenuLayout.drawerCornerRadius,
        ),
        drawerContainerColor = L2BColors.White,
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .padding(L2BDimens.cardPadding),
        ) {
            header()
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(top = L2BDimens.spacingLg),
            ) {
                ProfileMenuListCard(menuItems = menuItems)
            }
            ProfileMenuLogoutButton(
                onClick = onLogout,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingLg),
            )
        }
    }
}

@Composable
private fun ProfileMenuListCard(
    menuItems: List<ProfileMenuItem>,
    modifier: Modifier = Modifier,
) {
    val listShape = RoundedCornerShape(ProfileMenuLayout.menuListCornerRadius)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(listShape)
            .background(L2BColors.White, listShape)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral8,
                shape = listShape,
            )
            .padding(horizontal = ProfileMenuLayout.menuListPaddingHorizontal),
    ) {
        menuItems.forEachIndexed { index, item ->
            ProfileMenuRow(
                label = item.label,
                icon = item.icon,
                onClick = item.onClick,
            )
            if (index < menuItems.lastIndex) {
                HorizontalDivider(
                    modifier = Modifier.padding(
                        start = ProfileMenuLayout.menuIconSize + L2BDimens.spacingMd,
                        end = L2BDimens.iconSize,
                    ),
                    thickness = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                )
            }
        }
    }
}

@Composable
fun ProfileMenuHeaderCard(
    name: String,
    companyId: String,
    @DrawableRes photoRes: Int,
    modifier: Modifier = Modifier,
    idLabel: String = "Company Id",
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(ProfileMenuLayout.headerCornerRadius))
            .background(L2BColors.Primary5)
            .padding(L2BDimens.spacingMd),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(photoRes),
            contentDescription = null,
            modifier = Modifier
                .size(ProfileMenuLayout.avatarSize)
                .clip(CircleShape),
            contentScale = ContentScale.Crop,
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            Text(
                text = name,
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
            )
            ProfileCompanyIdBadge(
                companyId = companyId,
                idLabel = idLabel,
                modifier = Modifier.padding(top = L2BDimens.spacingXs),
            )
        }
    }
}

@Composable
private fun ProfileCompanyIdBadge(
    companyId: String,
    idLabel: String = "Company Id",
    modifier: Modifier = Modifier,
) {
    val badgeShape = RoundedCornerShape(ProfileMenuLayout.companyIdBadgeRadius)
    Row(
        modifier = modifier
            .clip(badgeShape)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        ProfileCompanyIdBadgeStyle.gradientTop,
                        ProfileCompanyIdBadgeStyle.gradientBottom,
                    ),
                ),
                shape = badgeShape,
            )
            .companyIdInnerShadow(
                shapeRadius = ProfileMenuLayout.companyIdBadgeRadius,
                offsetY = ProfileCompanyIdBadgeStyle.innerShadowOffsetY,
                blur = ProfileCompanyIdBadgeStyle.innerShadowBlur,
                color = ProfileCompanyIdBadgeStyle.innerShadowColor,
            )
            .padding(
                horizontal = ProfileMenuLayout.companyIdBadgePaddingHorizontal,
                vertical = ProfileMenuLayout.companyIdBadgePaddingVertical,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = companyId,
            style = L2BTheme.typography.subTitle.copy(
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
            ),
            color = L2BColors.Neutral1,
        )
        Text(
            text = idLabel,
            style = L2BTheme.typography.subTitle.copy(
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
            ),
            color = L2BColors.Neutral2,
            modifier = Modifier.padding(start = L2BDimens.spacingXs),
        )
    }
}

private fun Modifier.companyIdInnerShadow(
    shapeRadius: Dp,
    offsetY: Dp,
    blur: Dp,
    color: Color,
): Modifier = drawWithContent {
    drawContent()
    val offsetPx = offsetY.toPx()
    val blurPx = blur.toPx()
    val cornerRadius = minOf(shapeRadius.toPx(), size.height / 2f)
    drawRoundRect(
        brush = Brush.verticalGradient(
            0f to color,
            1f to Color.Transparent,
            startY = offsetPx,
            endY = offsetPx + blurPx * 2f,
        ),
        cornerRadius = CornerRadius(cornerRadius, cornerRadius),
        blendMode = BlendMode.SrcAtop,
    )
}

@Composable
private fun ProfileMenuRow(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = ProfileMenuLayout.rowPaddingVertical),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = L2BColors.Neutral2,
            modifier = Modifier.size(ProfileMenuLayout.menuIconSize),
        )
        Text(
            text = label,
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Normal),
            color = L2BColors.Neutral1,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = L2BDimens.spacingMd),
        )
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = L2BColors.Neutral3,
            modifier = Modifier.size(L2BDimens.iconSize),
        )
    }
}

@Composable
private fun ProfileMenuLogoutButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(L2BDimens.buttonHeight),
        shape = L2BShapes.button,
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = L2BColors.Neutral1,
        ),
        border = ButtonDefaults.outlinedButtonBorder(enabled = true),
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.Logout,
            contentDescription = null,
            modifier = Modifier.size(L2BDimens.iconSizeSmall),
        )
        Spacer(modifier = Modifier.width(L2BDimens.spacingSm))
        Text(
            text = "Log Out",
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Normal),
        )
    }
}
