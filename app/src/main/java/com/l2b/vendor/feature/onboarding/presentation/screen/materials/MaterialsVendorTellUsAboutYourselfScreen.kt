package com.l2b.vendor.feature.onboarding.presentation.screen.materials



import androidx.compose.animation.core.animateFloatAsState

import androidx.compose.foundation.Image

import androidx.compose.foundation.background

import androidx.compose.foundation.border

import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.Box

import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.Row

import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.fillMaxHeight

import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.fillMaxWidth

import androidx.compose.foundation.layout.height

import androidx.compose.foundation.layout.navigationBarsPadding

import androidx.compose.foundation.layout.offset

import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.layout.size

import androidx.compose.foundation.rememberScrollState

import androidx.compose.foundation.shape.CircleShape

import androidx.compose.foundation.text.KeyboardOptions

import androidx.compose.foundation.verticalScroll

import androidx.compose.material.icons.Icons

import androidx.compose.material.icons.filled.CameraAlt

import androidx.compose.material.icons.filled.KeyboardArrowDown

import androidx.compose.material3.DropdownMenuItem

import androidx.compose.material3.ExperimentalMaterial3Api

import androidx.compose.material3.ExposedDropdownMenuBox

import androidx.compose.material3.Icon

import androidx.compose.material3.MenuAnchorType

import androidx.compose.material3.Scaffold

import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.runtime.getValue

import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier

import androidx.compose.ui.draw.clip

import androidx.compose.ui.draw.rotate

import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.res.painterResource

import androidx.compose.ui.text.TextStyle

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.text.input.KeyboardType

import androidx.compose.ui.text.style.TextOverflow

import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.ui.unit.dp

import androidx.compose.ui.unit.sp

import androidx.hilt.navigation.compose.hiltViewModel

import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.l2b.vendor.app.R

import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton

import com.l2b.vendor.core.designsystem.components.input.L2BInputFieldGap

import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField

import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBarBackButton

import com.l2b.vendor.core.designsystem.theme.AppTheme

import com.l2b.vendor.core.designsystem.theme.ExoFontFamily

import com.l2b.vendor.core.designsystem.theme.L2BColors

import com.l2b.vendor.core.designsystem.theme.L2BDimens

import com.l2b.vendor.core.designsystem.theme.L2BShapes

import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout

import com.l2b.vendor.feature.onboarding.domain.model.CompanyType

import com.l2b.vendor.feature.onboarding.presentation.state.MaterialsVendorTellUsAboutYourselfUiState

import com.l2b.vendor.feature.onboarding.presentation.screen.rental.MachineSuccessfullyAddedDialog

import com.l2b.vendor.feature.onboarding.presentation.screen.rental.OnboardingSuccessDialogTitles

import com.l2b.vendor.feature.onboarding.presentation.viewmodel.MaterialsVendorTellUsAboutYourselfViewModel



private object MaterialsTellUsLayout {

    val screenPaddingHorizontal = 24.dp

    val progressHeight = 4.dp

    val gapHeaderToProgress = 8.dp

    val gapProgressToContent = 24.dp

    val profilePhotoSize = 96.dp

    val cameraBadgeSize = 32.dp

    val gapPhotoToFields = 24.dp

    val gapBetweenFields = L2BInputFieldGap

    val dropdownMenuGap = 1.dp

    val dropdownLabelToChevron = 12.dp

    val bottomBarPaddingHorizontal = 24.dp

    val bottomBarPaddingBottom = 24.dp

    /** Step 1 of materials onboarding (FR-MAT-001). */

    val onboardingProgress = 1f / 3f

}



private object MaterialsTellUsTypography {

    val screenTitle = TextStyle(

        fontFamily = ExoFontFamily,

        fontWeight = FontWeight.SemiBold,

        fontSize = 20.sp,

        lineHeight = 24.sp,

    )

    val dropdownValue = TextStyle(

        fontFamily = ExoFontFamily,

        fontWeight = FontWeight.Medium,

        fontSize = 16.sp,

        lineHeight = 22.sp,

    )

}



@Composable

fun MaterialsVendorTellUsAboutYourselfScreen(

    onBack: () -> Unit,

    onSkipKyc: () -> Unit,

    onCompleteKyc: () -> Unit,

    modifier: Modifier = Modifier,

    viewModel: MaterialsVendorTellUsAboutYourselfViewModel = hiltViewModel(),

) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()



    if (uiState.showKycPromptDialog) {

        MachineSuccessfullyAddedDialog(

            title = OnboardingSuccessDialogTitles.MATERIALS_PROFILE,

            onSkip = { viewModel.onSkipKyc(onSkipKyc) },

            onCompleteKyc = { viewModel.onCompleteKyc(onCompleteKyc) },

        )

    }



    MaterialsVendorTellUsAboutYourselfContent(

        uiState = uiState,

        onBack = onBack,

        onNameChange = viewModel::onNameChange,

        onEmailChange = viewModel::onEmailChange,

        onProfilePhotoClick = viewModel::onProfilePhotoClick,

        onCompanyTypeMenuExpandedChange = viewModel::onCompanyTypeMenuExpandedChange,

        onCompanyTypeSelected = viewModel::onCompanyTypeSelected,

        onContinue = viewModel::onContinue,

        modifier = modifier,

    )

}



@Composable

private fun MaterialsVendorTellUsAboutYourselfContent(

    uiState: MaterialsVendorTellUsAboutYourselfUiState,

    onBack: () -> Unit,

    onNameChange: (String) -> Unit,

    onEmailChange: (String) -> Unit,

    onProfilePhotoClick: () -> Unit,

    onCompanyTypeMenuExpandedChange: (Boolean) -> Unit,

    onCompanyTypeSelected: (CompanyType) -> Unit,

    onContinue: () -> Unit,

    modifier: Modifier = Modifier,

) {

    val scrollState = rememberScrollState()



    Scaffold(

        modifier = modifier.fillMaxSize(),

        containerColor = L2BColors.White,

        topBar = {

            L2BTopBarLayout(containerColor = L2BColors.White) {

                L2BTopBarBackButton(onClick = onBack)

                Text(

                    text = "Tell us about yourself ?",

                    style = MaterialsTellUsTypography.screenTitle,

                    color = L2BColors.Neutral1,

                    modifier = Modifier.padding(start = L2BDimens.topBarBackTitleGap),

                )

            }

        },

        bottomBar = {

            Column(

                modifier = Modifier

                    .fillMaxWidth()

                    .background(L2BColors.White)

                    .navigationBarsPadding()

                    .padding(

                        start = MaterialsTellUsLayout.bottomBarPaddingHorizontal,

                        end = MaterialsTellUsLayout.bottomBarPaddingHorizontal,

                        bottom = MaterialsTellUsLayout.bottomBarPaddingBottom,

                    ),

            ) {

                L2BPrimaryButton(

                    text = "Continue",

                    onClick = onContinue,

                    enabled = uiState.canContinue,

                    containerColor = L2BColors.Primary2,

                    contentColor = L2BColors.Neutral2,

                )

            }

        },

    ) { innerPadding ->

        Column(

            modifier = Modifier

                .fillMaxSize()

                .padding(innerPadding)

                .background(L2BColors.White),

        ) {

            MaterialsTellUsProgressBar(

                progress = MaterialsTellUsLayout.onboardingProgress,

                modifier = Modifier

                    .fillMaxWidth()

                    .padding(top = MaterialsTellUsLayout.gapHeaderToProgress),

            )



            Column(

                modifier = Modifier

                    .weight(1f)

                    .verticalScroll(scrollState)

                    .padding(horizontal = MaterialsTellUsLayout.screenPaddingHorizontal)

                    .padding(top = MaterialsTellUsLayout.gapProgressToContent),

                horizontalAlignment = Alignment.CenterHorizontally,

            ) {

                MaterialsProfilePhotoSection(

                    hasPhoto = uiState.hasProfilePhoto,

                    onClick = onProfilePhotoClick,

                )



                L2BOutlinedTextField(

                    value = uiState.name,

                    onValueChange = onNameChange,

                    placeholder = "Your name",

                    modifier = Modifier

                        .fillMaxWidth()

                        .padding(top = MaterialsTellUsLayout.gapPhotoToFields),

                )



                L2BOutlinedTextField(

                    value = uiState.email,

                    onValueChange = onEmailChange,

                    placeholder = "Your email id",

                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),

                    modifier = Modifier

                        .fillMaxWidth()

                        .padding(top = MaterialsTellUsLayout.gapBetweenFields),

                )



                MaterialsCompanyTypeDropdown(

                    companyType = uiState.companyType,

                    expanded = uiState.companyTypeMenuExpanded,

                    onExpandedChange = onCompanyTypeMenuExpandedChange,

                    onSelected = onCompanyTypeSelected,

                    modifier = Modifier

                        .fillMaxWidth()

                        .padding(top = MaterialsTellUsLayout.gapBetweenFields),

                )



                Spacer(modifier = Modifier.height(MaterialsTellUsLayout.gapBetweenFields))

            }

        }

    }

}



@Composable

private fun MaterialsTellUsProgressBar(

    progress: Float,

    modifier: Modifier = Modifier,

) {

    Box(modifier = modifier.height(MaterialsTellUsLayout.progressHeight)) {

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

private fun MaterialsProfilePhotoSection(

    hasPhoto: Boolean,

    onClick: () -> Unit,

    modifier: Modifier = Modifier,

) {

    Box(

        modifier = modifier.size(MaterialsTellUsLayout.profilePhotoSize),

        contentAlignment = Alignment.Center,

    ) {

        Box(

            modifier = Modifier

                .size(MaterialsTellUsLayout.profilePhotoSize)

                .clip(CircleShape)

                .border(

                    width = L2BDimens.inputFieldBorder,

                    color = L2BColors.Neutral5,

                    shape = CircleShape,

                )

                .background(L2BColors.Neutral6)

                .clickable(onClick = onClick),

            contentAlignment = Alignment.Center,

        ) {

            if (hasPhoto) {

                Image(

                    painter = painterResource(R.drawable.ic_vendor_profile_photo),

                    contentDescription = null,

                    contentScale = ContentScale.Crop,

                    modifier = Modifier

                        .fillMaxSize()

                        .clip(CircleShape),

                )

            }

        }

        Box(

            modifier = Modifier

                .align(Alignment.BottomEnd)

                .offset(x = 4.dp, y = 4.dp)

                .size(MaterialsTellUsLayout.cameraBadgeSize)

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



@OptIn(ExperimentalMaterial3Api::class)

@Composable

private fun MaterialsCompanyTypeDropdown(

    companyType: CompanyType?,

    expanded: Boolean,

    onExpandedChange: (Boolean) -> Unit,

    onSelected: (CompanyType) -> Unit,

    modifier: Modifier = Modifier,

) {

    val displayText = companyType?.label

    val isPlaceholder = displayText == null

    val chevronRotation by animateFloatAsState(

        targetValue = if (expanded) 180f else 0f,

        label = "materialsCompanyTypeChevron",

    )



    ExposedDropdownMenuBox(

        expanded = expanded,

        onExpandedChange = onExpandedChange,

        modifier = modifier,

    ) {

        Row(

            modifier = Modifier

                .menuAnchor(MenuAnchorType.PrimaryNotEditable, enabled = true)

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

                .padding(horizontal = L2BDimens.inputFieldPadding),

            verticalAlignment = Alignment.CenterVertically,

        ) {

            Text(

                text = displayText ?: "Type of company",

                style = MaterialsTellUsTypography.dropdownValue,

                color = if (isPlaceholder) L2BColors.Neutral4 else L2BColors.Neutral1,

                maxLines = 1,

                overflow = TextOverflow.Ellipsis,

                modifier = Modifier.weight(1f),

            )

            Icon(

                imageVector = Icons.Default.KeyboardArrowDown,

                contentDescription = null,

                tint = L2BColors.Neutral3,

                modifier = Modifier

                    .padding(start = MaterialsTellUsLayout.dropdownLabelToChevron)

                    .size(L2BDimens.iconSizeSmall)

                    .rotate(chevronRotation),

            )

        }

        ExposedDropdownMenu(

            expanded = expanded,

            onDismissRequest = { onExpandedChange(false) },

            modifier = Modifier.offset(y = MaterialsTellUsLayout.dropdownMenuGap),

            containerColor = L2BColors.White,

            tonalElevation = 0.dp,

        ) {

            CompanyType.entries.forEach { option ->

                DropdownMenuItem(

                    text = {

                        Text(

                            text = option.label,

                            style = MaterialsTellUsTypography.dropdownValue,

                            color = L2BColors.Neutral1,

                        )

                    },

                    onClick = { onSelected(option) },

                )

            }

        }

    }

}



@Preview(showBackground = true)

@Composable

private fun MaterialsVendorTellUsAboutYourselfScreenPreview() {

    AppTheme {

        MaterialsVendorTellUsAboutYourselfContent(

            uiState = MaterialsVendorTellUsAboutYourselfUiState(

                name = "VedaPixel",

                email = "vedapixel@gmail.com",

                hasProfilePhoto = true,

                companyType = CompanyType.SoleProprietorship,

            ),

            onBack = {},

            onNameChange = {},

            onEmailChange = {},

            onProfilePhotoClick = {},

            onCompanyTypeMenuExpandedChange = {},

            onCompanyTypeSelected = {},

            onContinue = {},

        )

    }

}


