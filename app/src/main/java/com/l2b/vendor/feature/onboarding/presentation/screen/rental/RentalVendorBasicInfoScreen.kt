package com.l2b.vendor.feature.onboarding.presentation.screen.rental

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.feature.onboarding.domain.model.CompanyType
import com.l2b.vendor.feature.onboarding.domain.model.VendorRegistrationType
import com.l2b.vendor.feature.onboarding.presentation.state.RentalVendorBasicInfoUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.RentalVendorBasicInfoViewModel

/**
 * Rental vendor — Tell us about yourself (Vendor Basic Information).
 * Single scrollable form matching onboarding mockup.
 */
private object RentalBasicInfoLayout {
    val screenPaddingHorizontal = 24.dp
    val headerPaddingStart = 12.dp
    val headerIconWidth = 30.dp
    val headerIconHeight = 30.dp
    val headerIconToTitle = 12.dp
    val dropdownLabelToChevron = 12.dp
    val dropdownTriggerToListGap = 2.dp
    val progressHeight = 4.dp
    val gapHeaderToProgress = 8.dp
    val gapProgressToContent = 24.dp
    val gapBetweenFields = 12.dp
    val profilePhotoSize = 96.dp
    val cameraBadgeSize = 32.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
    val gapContactUsToButton = 8.dp
    val keyboardScrollRoom = 120.dp
    val companyRowRegistrationWeight = 0.68f
    val companyRowMachineCountWeight = 0.32f
    val companyRowGap = 8.dp
    /** SSOT: green progress ~one-third on first rental onboarding step */
    val onboardingProgress = 1f / 3f
}

private object RentalBasicInfoTypography {
    val screenTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val dropdownValue = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val dropdownOption = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val dropdownOptionSelected = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val dropdownOptionSelectedBold = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val contactUs = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        textAlign = TextAlign.Center,
    )
}

@Composable
fun RentalVendorBasicInfoScreen(
    onBack: () -> Unit,
    onContinue: (machineCount: Int, isCompany: Boolean) -> Unit,
    onContactUsToRegister: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RentalVendorBasicInfoViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    RentalVendorBasicInfoContent(
        uiState = uiState,
        onBack = onBack,
        onProfilePhotoClick = viewModel::onProfilePhotoCaptured,
        onNameChange = viewModel::onNameChange,
        onEmailChange = viewModel::onEmailChange,
        onRegistrationTypeMenuExpandedChange = viewModel::onRegistrationTypeMenuExpandedChange,
        onRegistrationTypeSelected = viewModel::onRegistrationTypeSelected,
        onCompanyTypeMenuExpandedChange = viewModel::onCompanyTypeMenuExpandedChange,
        onCompanyTypeSelected = viewModel::onCompanyTypeSelected,
        onMachineCountMenuExpandedChange = viewModel::onMachineCountMenuExpandedChange,
        onMachineCountSelected = viewModel::onMachineCountSelected,
        onContactUsToRegister = {
            onContactUsToRegister()
            openSupportContact(context)
        },
        onContinue = { viewModel.onContinue(onContinue) },
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorBasicInfoContent(
    uiState: RentalVendorBasicInfoUiState,
    onBack: () -> Unit,
    onProfilePhotoClick: () -> Unit,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onRegistrationTypeMenuExpandedChange: (Boolean) -> Unit,
    onRegistrationTypeSelected: (VendorRegistrationType) -> Unit,
    onCompanyTypeMenuExpandedChange: (Boolean) -> Unit,
    onCompanyTypeSelected: (CompanyType) -> Unit,
    onMachineCountMenuExpandedChange: (Boolean) -> Unit,
    onMachineCountSelected: (Int) -> Unit,
    onContactUsToRegister: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        contentWindowInsets = WindowInsets.safeDrawing.only(
            WindowInsetsSides.Horizontal + WindowInsetsSides.Top,
        ),
        bottomBar = {
            RentalBasicInfoBottomBar(
                canContinue = uiState.canContinue,
                onContinue = onContinue,
                onContactUsToRegister = onContactUsToRegister,
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding()
                .background(L2BColors.White),
        ) {
            RentalBasicInfoTopBar(
                onBack = onBack,
                modifier = Modifier.padding(start = RentalBasicInfoLayout.headerPaddingStart),
            )

            RentalOnboardingProgressBar(
                progress = RentalBasicInfoLayout.onboardingProgress,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = RentalBasicInfoLayout.gapHeaderToProgress),
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(horizontal = RentalBasicInfoLayout.screenPaddingHorizontal)
                    .padding(
                        top = RentalBasicInfoLayout.gapProgressToContent,
                        bottom = RentalBasicInfoLayout.keyboardScrollRoom,
                    ),
            ) {
                ProfilePhotoSection(
                    hasPhoto = uiState.hasProfilePhoto,
                    onClick = onProfilePhotoClick,
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                )

                L2BOutlinedTextField(
                    value = uiState.name,
                    onValueChange = onNameChange,
                    placeholder = "Your / Company name *",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = RentalBasicInfoLayout.gapBetweenFields),
                )

                L2BOutlinedTextField(
                    value = uiState.email,
                    onValueChange = onEmailChange,
                    placeholder = "Your / Company email Id *",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = RentalBasicInfoLayout.gapBetweenFields),
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = RentalBasicInfoLayout.gapBetweenFields),
                    horizontalArrangement = Arrangement.spacedBy(RentalBasicInfoLayout.companyRowGap),
                ) {
                    FormDropdownField(
                        label = uiState.registrationType?.label ?: "Is this a company? *",
                        expanded = uiState.registrationTypeMenuExpanded,
                        onExpandedChange = onRegistrationTypeMenuExpandedChange,
                        isPlaceholder = uiState.registrationType == null,
                        modifier = Modifier.weight(RentalBasicInfoLayout.companyRowRegistrationWeight),
                    ) {
                        VendorRegistrationType.entries.forEach { option ->
                            DropdownMenuItem(
                                text = option.label,
                                selected = uiState.registrationType == option,
                                onClick = { onRegistrationTypeSelected(option) },
                            )
                        }
                    }

                    FormDropdownField(
                        label = uiState.machineCount?.toString() ?: "No . of Machinery *",
                        expanded = uiState.machineCountMenuExpanded,
                        onExpandedChange = onMachineCountMenuExpandedChange,
                        isPlaceholder = uiState.machineCount == null,
                        centerLabel = true,
                        modifier = Modifier.weight(RentalBasicInfoLayout.companyRowMachineCountWeight),
                    ) {
                        uiState.machineCountOptions.forEach { count ->
                            DropdownMenuItem(
                                text = count.toString(),
                                selected = uiState.machineCount == count,
                                onClick = { onMachineCountSelected(count) },
                                centerText = true,
                                selectedBold = true,
                            )
                        }
                    }
                }

                if (uiState.isCompany) {
                    FormDropdownField(
                        label = uiState.companyType?.label ?: "Type of company *",
                        expanded = uiState.companyTypeMenuExpanded,
                        onExpandedChange = onCompanyTypeMenuExpandedChange,
                        isPlaceholder = uiState.companyType == null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = RentalBasicInfoLayout.gapBetweenFields),
                    ) {
                        CompanyType.entries.forEach { option ->
                            DropdownMenuItem(
                                text = option.label,
                                selected = uiState.companyType == option,
                                onClick = { onCompanyTypeSelected(option) },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RentalBasicInfoBottomBar(
    canContinue: Boolean,
    onContinue: () -> Unit,
    onContactUsToRegister: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(L2BColors.White)
            .navigationBarsPadding()
            .imePadding()
            .padding(
                start = RentalBasicInfoLayout.bottomBarPaddingHorizontal,
                end = RentalBasicInfoLayout.bottomBarPaddingHorizontal,
                bottom = RentalBasicInfoLayout.bottomBarPaddingBottom,
            ),
    ) {
        Text(
            text = "Contact us to register",
            style = RentalBasicInfoTypography.contactUs,
            color = L2BColors.Neutral3,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onContactUsToRegister)
                .padding(vertical = RentalBasicInfoLayout.gapContactUsToButton),
        )
        L2BPrimaryButton(
            text = "Continue",
            onClick = onContinue,
            enabled = canContinue,
            containerColor = L2BColors.Primary2,
            contentColor = L2BColors.Neutral2,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = RentalBasicInfoLayout.bottomBarPaddingTop),
        )
    }
}

@Composable
private fun RentalBasicInfoTopBar(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .padding(end = RentalBasicInfoLayout.screenPaddingHorizontal),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
            contentDescription = "Back",
            tint = L2BColors.Neutral2,
            modifier = Modifier
                .size(
                    width = RentalBasicInfoLayout.headerIconWidth,
                    height = RentalBasicInfoLayout.headerIconHeight,
                )
                .clickable(onClick = onBack),
        )
        Text(
            text = "Tell us about yourself ?",
            style = RentalBasicInfoTypography.screenTitle,
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(start = RentalBasicInfoLayout.headerIconToTitle),
        )
    }
}

@Composable
private fun RentalOnboardingProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.height(RentalBasicInfoLayout.progressHeight),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(L2BColors.Neutral5),
        )
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .background(L2BColors.Success1),
        )
    }
}

@Composable
private fun ProfilePhotoSection(
    hasPhoto: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.size(RentalBasicInfoLayout.profilePhotoSize),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(RentalBasicInfoLayout.profilePhotoSize)
                .clip(CircleShape)
                .background(if (hasPhoto) L2BColors.Neutral5 else L2BColors.Neutral6)
                .clickable(onClick = onClick),
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 4.dp, y = 4.dp)
                .size(RentalBasicInfoLayout.cameraBadgeSize)
                .clip(CircleShape)
                .background(L2BColors.White)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Default.CameraAlt,
                contentDescription = "Add profile photo",
                tint = L2BColors.Neutral1,
                modifier = Modifier.size(18.dp),
            )
        }
    }
}

@Composable
private fun FormDropdownField(
    label: String,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    isPlaceholder: Boolean,
    modifier: Modifier = Modifier,
    centerLabel: Boolean = false,
    menuContent: @Composable () -> Unit,
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(L2BDimens.inputFieldHeight)
                .clip(L2BShapes.inputField)
                .border(
                    width = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                    shape = L2BShapes.inputField,
                )
                .background(L2BColors.White)
                .clickable { onExpandedChange(!expanded) }
                .padding(L2BDimens.inputFieldPadding),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = label,
                style = RentalBasicInfoTypography.dropdownValue,
                color = if (isPlaceholder) L2BColors.Neutral4 else L2BColors.Neutral1,
                maxLines = if (centerLabel) 1 else 2,
                overflow = TextOverflow.Ellipsis,
                textAlign = if (centerLabel) TextAlign.Center else TextAlign.Start,
                modifier = Modifier.weight(1f),
            )
            if (!centerLabel) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = L2BColors.Neutral3,
                    modifier = Modifier.padding(start = RentalBasicInfoLayout.dropdownLabelToChevron),
                )
            } else {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = L2BColors.Neutral3,
                )
            }
        }
        if (expanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = RentalBasicInfoLayout.dropdownTriggerToListGap)
                    .clip(L2BShapes.inputField)
                    .border(
                        width = L2BDimens.inputFieldBorder,
                        color = L2BColors.Neutral5,
                        shape = L2BShapes.inputField,
                    )
                    .background(L2BColors.White),
            ) {
                menuContent()
            }
        }
    }
}

@Composable
private fun DropdownMenuItem(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    centerText: Boolean = false,
    selectedBold: Boolean = false,
) {
    val textAlign = if (centerText) TextAlign.Center else TextAlign.Start
    val textStyle = when {
        selected && selectedBold -> RentalBasicInfoTypography.dropdownOptionSelectedBold
        selected -> RentalBasicInfoTypography.dropdownOptionSelected
        else -> RentalBasicInfoTypography.dropdownOption
    }
    val textColor = when {
        selected && selectedBold -> L2BColors.Neutral1
        selected -> L2BColors.Neutral2
        else -> L2BColors.Neutral3
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(if (selected) L2BColors.Neutral7 else L2BColors.White)
            .clickable(onClick = onClick)
            .padding(horizontal = L2BDimens.inputFieldPadding, vertical = 10.dp),
        contentAlignment = if (centerText) Alignment.Center else Alignment.CenterStart,
    ) {
        Text(
            text = text,
            style = textStyle.copy(textAlign = textAlign),
            color = textColor,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

private fun openSupportContact(context: android.content.Context) {
    val supportUri = Uri.parse("tel:+911800000000")
    context.startActivity(Intent(Intent.ACTION_DIAL, supportUri))
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorBasicInfoScreenPreview() {
    AppTheme {
        RentalVendorBasicInfoContent(
            uiState = RentalVendorBasicInfoUiState(
                hasProfilePhoto = true,
                name = "VedaPixel",
                email = "vedapixel@gmail.com",
                registrationType = VendorRegistrationType.YesCompany,
                machineCount = 2,
                companyTypeMenuExpanded = true,
            ),
            onBack = {},
            onProfilePhotoClick = {},
            onNameChange = {},
            onEmailChange = {},
            onRegistrationTypeMenuExpandedChange = {},
            onRegistrationTypeSelected = {},
            onCompanyTypeMenuExpandedChange = {},
            onCompanyTypeSelected = {},
            onMachineCountMenuExpandedChange = {},
            onMachineCountSelected = {},
            onContactUsToRegister = {},
            onContinue = {},
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorBasicInfoScreenIndividualPreview() {
    AppTheme {
        RentalVendorBasicInfoContent(
            uiState = RentalVendorBasicInfoUiState(
                hasProfilePhoto = true,
                name = "VedaPixel",
                email = "vedapixel@gmail.com",
                registrationType = VendorRegistrationType.NotCompany,
                machineCount = 1,
            ),
            onBack = {},
            onProfilePhotoClick = {},
            onNameChange = {},
            onEmailChange = {},
            onRegistrationTypeMenuExpandedChange = {},
            onRegistrationTypeSelected = {},
            onCompanyTypeMenuExpandedChange = {},
            onCompanyTypeSelected = {},
            onMachineCountMenuExpandedChange = {},
            onMachineCountSelected = {},
            onContactUsToRegister = {},
            onContinue = {},
        )
    }
}
