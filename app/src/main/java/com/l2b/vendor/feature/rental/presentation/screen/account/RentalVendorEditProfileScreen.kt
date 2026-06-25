package com.l2b.vendor.feature.rental.presentation.screen.account

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.input.L2BInputFieldGap
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorEditProfileUiState
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalVendorEditProfileViewModel

private object EditProfileLayout {
    val screenPadding = 16.dp
    val profilePhotoSize = 96.dp
    val cameraBadgeSize = 32.dp
    val sectionTopSpacing = 20.dp
}

@Composable
fun RentalVendorEditProfileScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RentalVendorEditProfileViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorEditProfileContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onFullNameChanged = viewModel::onFullNameChanged,
        onPhoneNumberChanged = viewModel::onPhoneNumberChanged,
        onUpdateCompanyClick = viewModel::onUpdateCompanyClick,
        onProfilePhotoClick = viewModel::onProfilePhotoClick,
        onSaveClick = viewModel::onSaveClick,
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorEditProfileContent(
    uiState: RentalVendorEditProfileUiState,
    onBackClick: () -> Unit,
    onFullNameChanged: (String) -> Unit,
    onPhoneNumberChanged: (String) -> Unit,
    onUpdateCompanyClick: () -> Unit,
    onProfilePhotoClick: () -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBar(
                title = "Edit Profile",
                onBackClick = onBackClick,
                containerColor = L2BColors.White,
            )
        },
        bottomBar = {
            L2BPrimaryButton(
                text = "Save",
                onClick = onSaveClick,
                enabled = uiState.isSaveEnabled,
                modifier = Modifier
                    .padding(
                        horizontal = EditProfileLayout.screenPadding,
                        vertical = L2BDimens.spacingMd,
                    )
                    .navigationBarsPadding(),
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = EditProfileLayout.screenPadding,
                end = EditProfileLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingMd,
            ),
        ) {
            item {
                L2BElevatedListCard {
                    EditProfilePhoto(
                        onClick = onProfilePhotoClick,
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .padding(bottom = L2BDimens.spacingLg),
                    )
                    Text(
                        text = "Profile Info",
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                    )
                    L2BOutlinedTextField(
                        value = uiState.fullName,
                        onValueChange = onFullNameChanged,
                        placeholder = "Enter your name",
                        modifier = Modifier.padding(top = L2BInputFieldGap),
                    )
                    L2BOutlinedTextField(
                        value = uiState.phoneNumber,
                        onValueChange = onPhoneNumberChanged,
                        placeholder = "Enter your mobile number",
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        modifier = Modifier.padding(top = L2BInputFieldGap),
                    )
                    EditProfileCompanySectionHeader(
                        onUpdateClick = onUpdateCompanyClick,
                        modifier = Modifier.padding(top = EditProfileLayout.sectionTopSpacing),
                    )
                    EditProfileReadOnlyField(
                        value = uiState.companyName,
                        modifier = Modifier.padding(top = L2BInputFieldGap),
                    )
                    EditProfileReadOnlyField(
                        value = uiState.companyEmail,
                        modifier = Modifier.padding(top = L2BInputFieldGap),
                    )
                }
            }
        }
    }
}

@Composable
private fun EditProfilePhoto(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.size(EditProfileLayout.profilePhotoSize),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(R.drawable.ic_vendor_profile_photo),
            contentDescription = "Profile photo",
            modifier = Modifier
                .size(EditProfileLayout.profilePhotoSize)
                .clip(CircleShape)
                .clickable(onClick = onClick),
            contentScale = ContentScale.Crop,
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 4.dp, y = 4.dp)
                .size(EditProfileLayout.cameraBadgeSize)
                .clip(CircleShape)
                .background(L2BColors.White)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Default.CameraAlt,
                contentDescription = "Change profile photo",
                tint = L2BColors.Neutral1,
                modifier = Modifier.size(18.dp),
            )
        }
    }
}

@Composable
private fun EditProfileCompanySectionHeader(
    onUpdateClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "Company info",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
            modifier = Modifier.weight(1f),
        )
        TextButton(onClick = onUpdateClick) {
            Text(
                text = "Update",
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Normal),
                color = L2BColors.Success1,
            )
        }
    }
}

@Composable
private fun EditProfileReadOnlyField(
    value: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(L2BDimens.inputFieldHeight)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
                shape = L2BShapes.inputField,
            )
            .background(L2BColors.White, L2BShapes.inputField)
            .padding(L2BDimens.inputFieldPadding),
        contentAlignment = Alignment.CenterStart,
    ) {
        Text(
            text = value,
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Normal),
            color = L2BColors.Neutral3,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RentalVendorEditProfileScreenPreview() {
    AppTheme {
        RentalVendorEditProfileContent(
            uiState = RentalVendorEditProfileUiState(
                fullName = "Adesh malegaon",
                phoneNumber = "+91 9292929292",
                companyName = "Vedapixel Tech Solutions Pvt Ltd.",
                companyEmail = "Shruti@vedapixel.com",
            ),
            onBackClick = {},
            onFullNameChanged = {},
            onPhoneNumberChanged = {},
            onUpdateCompanyClick = {},
            onProfilePhotoClick = {},
            onSaveClick = {},
            modifier = Modifier.background(L2BColors.White),
        )
    }
}
