package com.l2b.vendor.feature.onboarding.presentation.screen.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.outlined.FileUpload
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.control.L2BCheckbox
import com.l2b.vendor.core.designsystem.components.input.L2BInputFieldGap
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.feature.onboarding.presentation.state.OperatorTellUsAboutYourselfUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.OperatorTellUsAboutYourselfViewModel

private object OperatorTellUsLayout {
    val screenPaddingHorizontal = 24.dp
    val headerPaddingStart = 12.dp
    val headerIconWidth = 30.dp
    val headerIconHeight = 30.dp
    val headerIconToTitle = 12.dp
    val progressHeight = 4.dp
    val gapHeaderToProgress = 8.dp
    val gapProgressToContent = 24.dp
    val profilePhotoSize = 96.dp
    val cameraBadgeSize = 32.dp
    val gapPhotoToFields = 24.dp
    val gapBetweenFields = L2BInputFieldGap
    val gapCheckboxToCompanyId = 12.dp
    val gapCompanyHelperTop = 4.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingBottom = 24.dp
    val uploadHintTop = 2.dp
    val uploadIconSize = 22.dp
    val checkboxToLabelGap = 12.dp
    /** Step 1 of operator onboarding (FR-DRV-002). */
    val onboardingProgress = 1f / 3f
}

private object OperatorTellUsTypography {
    val screenTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val checkboxLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val helperText = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val errorText = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val uploadTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val uploadHint = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        lineHeight = 14.sp,
    )
}

@Composable
fun OperatorTellUsAboutYourselfScreen(
    onBack: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: OperatorTellUsAboutYourselfViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    OperatorTellUsAboutYourselfContent(
        uiState = uiState,
        onBack = onBack,
        onNameChange = viewModel::onNameChange,
        onEmailChange = viewModel::onEmailChange,
        onProfilePhotoClick = viewModel::onProfilePhotoClick,
        onTpiDocumentUploaded = viewModel::onTpiDocumentUploaded,
        onAssociatedWithCompanyChange = viewModel::onAssociatedWithCompanyChange,
        onCompanyIdChange = viewModel::onCompanyIdChange,
        onCompanyIdFocusLost = viewModel::onCompanyIdFocusLost,
        onContinue = { viewModel.onContinue(onContinue) },
        modifier = modifier,
    )
}

@Composable
private fun OperatorTellUsAboutYourselfContent(
    uiState: OperatorTellUsAboutYourselfUiState,
    onBack: () -> Unit,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onProfilePhotoClick: () -> Unit,
    onTpiDocumentUploaded: () -> Unit,
    onAssociatedWithCompanyChange: (Boolean) -> Unit,
    onCompanyIdChange: (String) -> Unit,
    onCompanyIdFocusLost: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(L2BColors.White)
                    .navigationBarsPadding()
                    .padding(
                        start = OperatorTellUsLayout.bottomBarPaddingHorizontal,
                        end = OperatorTellUsLayout.bottomBarPaddingHorizontal,
                        bottom = OperatorTellUsLayout.bottomBarPaddingBottom,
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
                .statusBarsPadding()
                .background(L2BColors.White),
        ) {
            OperatorTellUsTopBar(
                onBack = onBack,
                modifier = Modifier.padding(start = OperatorTellUsLayout.headerPaddingStart),
            )

            OperatorTellUsProgressBar(
                progress = OperatorTellUsLayout.onboardingProgress,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = OperatorTellUsLayout.gapHeaderToProgress),
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(horizontal = OperatorTellUsLayout.screenPaddingHorizontal)
                    .padding(top = OperatorTellUsLayout.gapProgressToContent),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                OperatorProfilePhotoSection(
                    hasPhoto = uiState.hasProfilePhoto,
                    onClick = onProfilePhotoClick,
                )

                L2BOutlinedTextField(
                    value = uiState.name,
                    onValueChange = onNameChange,
                    placeholder = "Your name",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = OperatorTellUsLayout.gapPhotoToFields),
                )

                L2BOutlinedTextField(
                    value = uiState.email,
                    onValueChange = onEmailChange,
                    placeholder = "Your email Id",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = OperatorTellUsLayout.gapBetweenFields),
                )

                TpiDocumentUploadField(
                    uploaded = uiState.hasTpiDocument,
                    onClick = onTpiDocumentUploaded,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = OperatorTellUsLayout.gapBetweenFields),
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = OperatorTellUsLayout.gapBetweenFields),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    L2BCheckbox(
                        checked = uiState.isAssociatedWithCompany,
                        onCheckedChange = onAssociatedWithCompanyChange,
                    )
                    Text(
                        text = "Are you associated with a company?",
                        style = OperatorTellUsTypography.checkboxLabel,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(start = OperatorTellUsLayout.checkboxToLabelGap),
                    )
                }

                if (uiState.isAssociatedWithCompany) {
                    L2BOutlinedTextField(
                        value = uiState.companyId,
                        onValueChange = onCompanyIdChange,
                        placeholder = "Company ID",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = OperatorTellUsLayout.gapCheckboxToCompanyId)
                            .onFocusChanged { focusState ->
                                if (!focusState.isFocused) {
                                    onCompanyIdFocusLost()
                                }
                            },
                    )
                    Text(
                        text = "Please get Company Id from your admin",
                        style = OperatorTellUsTypography.helperText,
                        color = L2BColors.Neutral3,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = OperatorTellUsLayout.gapCompanyHelperTop),
                    )
                    uiState.companyIdError?.let { error ->
                        Text(
                            text = error,
                            style = OperatorTellUsTypography.errorText,
                            color = L2BColors.Danger1,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = OperatorTellUsLayout.gapCompanyHelperTop),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(OperatorTellUsLayout.gapBetweenFields))
            }
        }
    }
}

@Composable
private fun OperatorTellUsTopBar(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
            contentDescription = "Back",
            tint = L2BColors.Neutral2,
            modifier = Modifier
                .size(
                    width = OperatorTellUsLayout.headerIconWidth,
                    height = OperatorTellUsLayout.headerIconHeight,
                )
                .clickable(onClick = onBack),
        )
        Text(
            text = "Tell us about yourself ?",
            style = OperatorTellUsTypography.screenTitle,
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(start = OperatorTellUsLayout.headerIconToTitle),
        )
    }
}

@Composable
private fun OperatorTellUsProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.height(OperatorTellUsLayout.progressHeight)) {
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
private fun OperatorProfilePhotoSection(
    hasPhoto: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.size(OperatorTellUsLayout.profilePhotoSize),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(OperatorTellUsLayout.profilePhotoSize)
                .clip(CircleShape)
                .border(
                    width = L2BDimens.inputFieldBorder,
                    color = if (hasPhoto) L2BColors.Success1 else L2BColors.Neutral5,
                    shape = CircleShape,
                )
                .background(if (hasPhoto) L2BColors.Success4 else L2BColors.Neutral6)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center,
        ) {
            if (hasPhoto) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = null,
                    tint = L2BColors.Success1,
                    modifier = Modifier.size(28.dp),
                )
            }
        }
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 4.dp, y = 4.dp)
                .size(OperatorTellUsLayout.cameraBadgeSize)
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
private fun TpiDocumentUploadField(
    uploaded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .height(L2BDimens.inputFieldHeight)
            .clip(L2BShapes.inputField)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = if (uploaded) L2BColors.Success1 else L2BColors.Neutral5,
                shape = L2BShapes.inputField,
            )
            .background(L2BColors.White)
            .clickable(onClick = onClick)
            .padding(L2BDimens.inputFieldPadding),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = if (uploaded) {
                    "TPI certificate document uploaded"
                } else {
                    "Upload TPI certificate document *"
                },
                style = OperatorTellUsTypography.uploadTitle,
                color = if (uploaded) L2BColors.Success1 else L2BColors.Neutral4,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            if (!uploaded) {
                Text(
                    text = "( upto 6mb jpeg, pdf )",
                    style = OperatorTellUsTypography.uploadHint,
                    color = L2BColors.Neutral4,
                    modifier = Modifier.padding(top = OperatorTellUsLayout.uploadHintTop),
                )
            }
        }
        Icon(
            imageVector = Icons.Outlined.FileUpload,
            contentDescription = "Upload TPI certificate",
            tint = if (uploaded) L2BColors.Success1 else L2BColors.Neutral3,
            modifier = Modifier.size(OperatorTellUsLayout.uploadIconSize),
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun OperatorTellUsAboutYourselfScreenPreview() {
    AppTheme {
        OperatorTellUsAboutYourselfContent(
            uiState = OperatorTellUsAboutYourselfUiState(
                name = "Samadhan",
                email = "samadhan@example.com",
                hasProfilePhoto = true,
            ),
            onBack = {},
            onNameChange = {},
            onEmailChange = {},
            onProfilePhotoClick = {},
            onTpiDocumentUploaded = {},
            onAssociatedWithCompanyChange = {},
            onCompanyIdChange = {},
            onCompanyIdFocusLost = {},
            onContinue = {},
        )
    }
}
