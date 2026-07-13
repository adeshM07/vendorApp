package com.l2b.vendor.feature.onboarding.presentation.screen.role

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.feature.onboarding.domain.model.UserRole
import com.l2b.vendor.feature.onboarding.presentation.state.RoleSelectionUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.RoleSelectionViewModel

/**
 * Role selection — 1× mockup spacing. Figma px → dp/sp.
 */
private object RoleSelectionLayout {
    val illustrationTop = 16.dp
    val illustrationWidth = 279.dp
    val illustrationHeight = 284.dp
    /** White content card — inset from screen edges (does not touch horizontally) */
    val contentCardMarginHorizontal = 16.dp
    val contentCardCorner = 16.dp
    val contentCardPaddingHorizontal = 16.dp
    val contentCardPaddingTop = 24.dp
    val contentCardPaddingBottom = 16.dp
    val gapTitleToCards = 20.dp
    val gapBetweenCards = 30.dp
    val roleCardPadding = 12.dp
    val roleCardCorner = 12.dp
    val roleCardBorder = 1.dp
    /** Figma icon frame — 87.35 × 68.95 px → dp */
    val roleIconWidth = 87.35.dp
    val roleIconHeight = 68.95.dp
    val roleIconToText = 12.dp
    val roleTextGap = 4.dp
    val bottomBarPaddingHorizontal = 16.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
}

private object RoleSelectionTypography {
    val contentTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val roleTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    )
    val roleDescription = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
}

@Composable
fun RoleSelectionScreen(
    onContinue: (UserRole) -> Unit,
    onContactUsToRegister: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    viewModel: RoleSelectionViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    RoleSelectionContent(
        uiState = uiState,
        onRegisterYourself = viewModel::onRegisterYourself,
        onContactUsToRegister = {
            viewModel.onContactUsToRegister {
                if (onContactUsToRegister != null) {
                    onContactUsToRegister()
                } else {
                    openSupportContact(context)
                }
            }
        },
        onRoleSelected = viewModel::onRoleSelected,
        onNext = { viewModel.onNext(onContinue) },
        modifier = modifier,
    )
}

@Composable
private fun RoleSelectionContent(
    uiState: RoleSelectionUiState,
    onRegisterYourself: () -> Unit,
    onContactUsToRegister: () -> Unit,
    onRoleSelected: (UserRole) -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val contentCardShape = RoundedCornerShape(RoleSelectionLayout.contentCardCorner)

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.Neutral7,
        bottomBar = {
            L2BPrimaryButton(
                text = "Next",
                onClick = onNext,
                enabled = uiState.canContinue,
                containerColor = L2BColors.Primary2,
                contentColor = L2BColors.Neutral2,
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(
                        start = RoleSelectionLayout.bottomBarPaddingHorizontal,
                        end = RoleSelectionLayout.bottomBarPaddingHorizontal,
                        top = RoleSelectionLayout.bottomBarPaddingTop,
                        bottom = RoleSelectionLayout.bottomBarPaddingBottom,
                    ),
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding(),
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = RoleSelectionLayout.illustrationTop),
                    contentAlignment = Alignment.Center,
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_role_selection_top_illustration),
                        contentDescription = null,
                        modifier = Modifier.size(
                            width = RoleSelectionLayout.illustrationWidth,
                            height = RoleSelectionLayout.illustrationHeight,
                        ),
                        contentScale = ContentScale.Fit,
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .background(L2BColors.Neutral7)
                        .padding(horizontal = RoleSelectionLayout.contentCardMarginHorizontal),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(contentCardShape)
                            .background(L2BColors.White)
                            .padding(
                                start = RoleSelectionLayout.contentCardPaddingHorizontal,
                                end = RoleSelectionLayout.contentCardPaddingHorizontal,
                                top = RoleSelectionLayout.contentCardPaddingTop,
                                bottom = RoleSelectionLayout.contentCardPaddingBottom,
                            ),
                    ) {
                        Text(
                            text = "Select your role ?",
                            style = RoleSelectionTypography.contentTitle,
                            color = L2BColors.Neutral1,
                        )

                    RoleOptionCard(
                        title = "Vendor / Owner",
                        description = "Manages a business, sells materials, or owns equipment.",
                        iconRes = R.drawable.ic_role_vendor_owner,
                        selected = uiState.selectedRole == UserRole.VendorOwner,
                        onClick = { onRoleSelected(UserRole.VendorOwner) },
                        modifier = Modifier.padding(top = RoleSelectionLayout.gapTitleToCards),
                    )

                    RoleOptionCard(
                        title = "Operator / Driver",
                        description = "Provides service by operating machinery or driving.",
                        iconRes = R.drawable.ic_role_operator_driver,
                        selected = uiState.selectedRole == UserRole.OperatorDriver,
                        onClick = { onRoleSelected(UserRole.OperatorDriver) },
                        modifier = Modifier.padding(top = RoleSelectionLayout.gapBetweenCards),
                    )
                    }
                }
            }

            if (uiState.showPostOtpDialog) {
                PostOtpRegistrationChoiceDialog(
                    onRegisterYourself = onRegisterYourself,
                    onContactUsToRegister = onContactUsToRegister,
                )
            }
        }
    }
}

@Composable
private fun RoleOptionCard(
    title: String,
    description: String,
    iconRes: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(RoleSelectionLayout.roleCardCorner)
    val borderColor = if (selected) L2BColors.Primary2 else L2BColors.Neutral6

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .border(
                width = RoleSelectionLayout.roleCardBorder,
                color = borderColor,
                shape = cardShape,
            )
            .background(L2BColors.White)
            .clickable(onClick = onClick)
            .padding(RoleSelectionLayout.roleCardPadding),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(iconRes),
            contentDescription = null,
            modifier = Modifier.size(
                width = RoleSelectionLayout.roleIconWidth,
                height = RoleSelectionLayout.roleIconHeight,
            ),
            contentScale = ContentScale.Fit,
        )
        Column(
            modifier = Modifier.padding(start = RoleSelectionLayout.roleIconToText),
        ) {
            Text(
                text = title,
                style = RoleSelectionTypography.roleTitle,
                color = L2BColors.Neutral1,
            )
            Text(
                text = description,
                style = RoleSelectionTypography.roleDescription,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = RoleSelectionLayout.roleTextGap),
            )
        }
    }
}

private fun openSupportContact(context: android.content.Context) {
    val supportUri = Uri.parse("tel:+911800000000")
    context.startActivity(Intent(Intent.ACTION_DIAL, supportUri))
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RoleSelectionScreenPreview() {
    AppTheme {
        RoleSelectionContent(
            uiState = RoleSelectionUiState(showPostOtpDialog = false, selectedRole = UserRole.VendorOwner),
            onRegisterYourself = {},
            onContactUsToRegister = {},
            onRoleSelected = {},
            onNext = {},
        )
    }
}
