package com.l2b.vendor.feature.onboarding.presentation.screen.rental

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.imeNestedScroll
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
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
import kotlinx.coroutines.delay
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.feature.onboarding.domain.model.CompanyType
import com.l2b.vendor.feature.onboarding.domain.model.VendorRegistrationType
import com.l2b.vendor.feature.onboarding.presentation.state.RentalBasicInfoStep
import com.l2b.vendor.feature.onboarding.presentation.state.RentalVendorBasicInfoUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.RentalVendorBasicInfoViewModel

/**
 * Rental vendor — Tell us about yourself (Vendor Basic Information).
 * One field per step with horizontal slide transitions.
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
    val gapSectionToQuestion = 8.dp
    /** Figma 1× — step block starts 300px below screen top */
    val stepContentTopFromScreen = 300.dp
    val topBarHeight = 48.dp
    /** Extra scroll room so focused inputs can sit above the keyboard */
    val keyboardScrollRoom = 320.dp
    val gapQuestionToInput = 16.dp
    val profilePhotoSize = 96.dp
    val cameraBadgeSize = 32.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
    val gapContactUsToBottom = 8.dp
    val nextButtonSize = 56.dp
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
    val stepCounter = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 12.sp,
    )
    val sectionLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 12.sp,
    )
    val question = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 28.sp,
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
        onBack = { viewModel.onWizardBack(onBack) },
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
        onNext = { viewModel.onNext(onContinue) },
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
    onNext: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        contentWindowInsets = WindowInsets.safeDrawing.only(
            WindowInsetsSides.Horizontal + WindowInsetsSides.Top,
        ),
        bottomBar = {
            RentalBasicInfoBottomBar(
                uiState = uiState,
                onNext = onNext,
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
                stepCounter = "${uiState.currentStepIndex}/${uiState.totalSteps}",
                modifier = Modifier.padding(start = RentalBasicInfoLayout.headerPaddingStart),
            )

            RentalOnboardingProgressBar(
                progress = RentalBasicInfoLayout.onboardingProgress * uiState.stepProgress,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = RentalBasicInfoLayout.gapHeaderToProgress),
            )

            AnimatedContent(
                targetState = uiState.currentStep,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                transitionSpec = {
                    val forward = targetState.ordinal > initialState.ordinal
                    if (forward) {
                        slideInHorizontally { fullWidth -> fullWidth } + fadeIn() togetherWith
                            slideOutHorizontally { fullWidth -> -fullWidth } + fadeOut()
                    } else {
                        slideInHorizontally { fullWidth -> -fullWidth } + fadeIn() togetherWith
                            slideOutHorizontally { fullWidth -> fullWidth } + fadeOut()
                    }
                },
                label = "rentalBasicInfoStep",
            ) { step ->
                KeyboardAwareStepColumn(step = step) {
                    when (step) {
                        RentalBasicInfoStep.Name -> NameStep(
                            name = uiState.name,
                            onNameChange = onNameChange,
                        )
                        RentalBasicInfoStep.Email -> EmailStep(
                            email = uiState.email,
                            onEmailChange = onEmailChange,
                        )
                        RentalBasicInfoStep.RegistrationType -> RegistrationTypeStep(
                            registrationType = uiState.registrationType,
                            expanded = uiState.registrationTypeMenuExpanded,
                            onExpandedChange = onRegistrationTypeMenuExpandedChange,
                            onSelected = onRegistrationTypeSelected,
                        )
                        RentalBasicInfoStep.CompanyType -> CompanyTypeStep(
                            companyType = uiState.companyType,
                            expanded = uiState.companyTypeMenuExpanded,
                            onExpandedChange = onCompanyTypeMenuExpandedChange,
                            onSelected = onCompanyTypeSelected,
                        )
                        RentalBasicInfoStep.MachineCount -> MachineCountStep(
                            machineCount = uiState.machineCount,
                            options = uiState.machineCountOptions,
                            expanded = uiState.machineCountMenuExpanded,
                            onExpandedChange = onMachineCountMenuExpandedChange,
                            onSelected = onMachineCountSelected,
                        )
                        RentalBasicInfoStep.ProfilePhoto -> Unit
                    }
                }
            }
        }
    }
}

/**
 * Scrollable step body wired to the IME so the focused field glides above the keyboard
 * while the header stays fixed.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun KeyboardAwareStepColumn(
    step: RentalBasicInfoStep,
    content: @Composable () -> Unit,
) {
    val scrollState = rememberScrollState()
    val density = LocalDensity.current
    val statusBarTop = WindowInsets.statusBars.asPaddingValues(density).calculateTopPadding()
    val headerBand = RentalBasicInfoLayout.topBarHeight +
        RentalBasicInfoLayout.gapHeaderToProgress +
        RentalBasicInfoLayout.progressHeight
    val topOffset = (RentalBasicInfoLayout.stepContentTopFromScreen - statusBarTop - headerBand)
        .coerceAtLeast(0.dp)

    LaunchedEffect(step) {
        scrollState.scrollTo(0)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imeNestedScroll()
            .verticalScroll(scrollState)
            .padding(horizontal = RentalBasicInfoLayout.screenPaddingHorizontal),
    ) {
        Spacer(modifier = Modifier.height(topOffset))
        content()
        Spacer(modifier = Modifier.height(RentalBasicInfoLayout.keyboardScrollRoom))
    }
}

@Composable
private fun StepHeader(
    sectionLabel: String,
    question: String,
    textAlign: TextAlign = TextAlign.Start,
) {
    Text(
        text = sectionLabel,
        style = RentalBasicInfoTypography.sectionLabel,
        color = L2BColors.Neutral3,
        textAlign = textAlign,
        modifier = Modifier.fillMaxWidth(),
    )
    Text(
        text = question,
        style = RentalBasicInfoTypography.question,
        color = L2BColors.Neutral1,
        textAlign = textAlign,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = RentalBasicInfoLayout.gapSectionToQuestion),
    )
}

@Composable
private fun ProfilePhotoStep(
    hasPhoto: Boolean,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        StepHeader(
            sectionLabel = "Profile",
            question = "Add your profile photo",
            textAlign = TextAlign.Center,
        )
        ProfilePhotoSection(
            hasPhoto = hasPhoto,
            onClick = onClick,
            modifier = Modifier.padding(top = RentalBasicInfoLayout.gapQuestionToInput),
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun NameStep(
    name: String,
    onNameChange: (String) -> Unit,
) {
    val focusRequester = remember { FocusRequester() }
    val bringIntoViewRequester = remember { BringIntoViewRequester() }
    LaunchedEffect(Unit) {
        delay(350)
        focusRequester.requestFocus()
        bringIntoViewRequester.bringIntoView()
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        StepHeader(
            sectionLabel = "About you",
            question = "What's your / company name?",
        )
        L2BOutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            placeholder = "Your / Company name *",
            modifier = Modifier
                .padding(top = RentalBasicInfoLayout.gapQuestionToInput)
                .focusRequester(focusRequester)
                .bringIntoViewRequester(bringIntoViewRequester),
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun EmailStep(
    email: String,
    onEmailChange: (String) -> Unit,
) {
    val focusRequester = remember { FocusRequester() }
    val bringIntoViewRequester = remember { BringIntoViewRequester() }
    LaunchedEffect(Unit) {
        delay(350)
        focusRequester.requestFocus()
        bringIntoViewRequester.bringIntoView()
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        StepHeader(
            sectionLabel = "Contact",
            question = "What's your / company email?",
        )
        L2BOutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            placeholder = "Your / Company email Id *",
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier
                .padding(top = RentalBasicInfoLayout.gapQuestionToInput)
                .focusRequester(focusRequester)
                .bringIntoViewRequester(bringIntoViewRequester),
        )
    }
}

@Composable
private fun RegistrationTypeStep(
    registrationType: VendorRegistrationType?,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onSelected: (VendorRegistrationType) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        StepHeader(
            sectionLabel = "Business",
            question = "Is this a company?",
        )
        FormDropdownField(
            label = registrationType?.label ?: "Is this a company? *",
            expanded = expanded,
            onExpandedChange = onExpandedChange,
            isPlaceholder = registrationType == null,
            modifier = Modifier.padding(top = RentalBasicInfoLayout.gapQuestionToInput),
        ) {
            VendorRegistrationType.entries.forEach { option ->
                DropdownMenuItem(
                    text = option.label,
                    selected = registrationType == option,
                    onClick = { onSelected(option) },
                )
            }
        }
    }
}

@Composable
private fun CompanyTypeStep(
    companyType: CompanyType?,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onSelected: (CompanyType) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        StepHeader(
            sectionLabel = "Business",
            question = "What type of company is it?",
        )
        FormDropdownField(
            label = companyType?.label ?: "Type of company *",
            expanded = expanded,
            onExpandedChange = onExpandedChange,
            isPlaceholder = companyType == null,
            modifier = Modifier.padding(top = RentalBasicInfoLayout.gapQuestionToInput),
        ) {
            CompanyType.entries.forEach { option ->
                DropdownMenuItem(
                    text = option.label,
                    selected = companyType == option,
                    onClick = { onSelected(option) },
                )
            }
        }
    }
}

@Composable
private fun MachineCountStep(
    machineCount: Int?,
    options: List<Int>,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onSelected: (Int) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        StepHeader(
            sectionLabel = "Machinery",
            question = "How many machines do you have?",
        )
        FormDropdownField(
            label = machineCount?.toString() ?: "No . of Machinery *",
            expanded = expanded,
            onExpandedChange = onExpandedChange,
            isPlaceholder = machineCount == null,
            modifier = Modifier.padding(top = RentalBasicInfoLayout.gapQuestionToInput),
        ) {
            options.forEach { count ->
                DropdownMenuItem(
                    text = count.toString(),
                    selected = machineCount == count,
                    onClick = { onSelected(count) },
                    centerText = true,
                    selectedBold = true,
                )
            }
        }
    }
}

@Composable
private fun RentalBasicInfoBottomBar(
    uiState: RentalVendorBasicInfoUiState,
    onNext: () -> Unit,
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
                .padding(vertical = RentalBasicInfoLayout.gapContactUsToBottom),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = RentalBasicInfoLayout.bottomBarPaddingTop),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (uiState.isLastStep) {
                L2BPrimaryButton(
                    text = "Continue",
                    onClick = onNext,
                    enabled = uiState.canAdvance,
                    containerColor = L2BColors.Primary2,
                    contentColor = L2BColors.Neutral2,
                    modifier = Modifier.fillMaxWidth(),
                )
            } else {
                IconButton(
                    onClick = onNext,
                    enabled = uiState.canAdvance,
                    modifier = Modifier
                        .size(RentalBasicInfoLayout.nextButtonSize)
                        .clip(CircleShape)
                        .background(
                            color = if (uiState.canAdvance) {
                                L2BColors.Primary2
                            } else {
                                L2BColors.Neutral6
                            },
                        ),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Next",
                        tint = L2BColors.White,
                    )
                }
            }
        }
    }
}

@Composable
private fun RentalBasicInfoTopBar(
    onBack: () -> Unit,
    stepCounter: String,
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
            modifier = Modifier
                .padding(start = RentalBasicInfoLayout.headerIconToTitle)
                .weight(1f),
        )
        Text(
            text = stepCounter,
            style = RentalBasicInfoTypography.stepCounter,
            color = L2BColors.Neutral3,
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
    menuContent: @Composable () -> Unit,
) {
    Column(modifier = modifier.fillMaxWidth()) {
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
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = L2BColors.Neutral3,
                modifier = Modifier.padding(start = RentalBasicInfoLayout.dropdownLabelToChevron),
            )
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
                currentStep = RentalBasicInfoStep.Name,
                hasProfilePhoto = true,
                name = "VedaPixel",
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
            onNext = {},
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorBasicInfoScreenCompanyPreview() {
    AppTheme {
        RentalVendorBasicInfoContent(
            uiState = RentalVendorBasicInfoUiState(
                currentStep = RentalBasicInfoStep.CompanyType,
                hasProfilePhoto = true,
                name = "VedaPixel",
                email = "veda@example.com",
                registrationType = VendorRegistrationType.YesCompany,
                machineCount = 2,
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
            onNext = {},
        )
    }
}
