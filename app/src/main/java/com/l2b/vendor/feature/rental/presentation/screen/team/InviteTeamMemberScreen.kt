package com.l2b.vendor.feature.rental.presentation.screen.team

import android.content.Intent
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.data.mock.ManageTeamMockData
import com.l2b.vendor.feature.rental.domain.model.InviteTeamStep
import com.l2b.vendor.feature.rental.presentation.state.ManageTeamUiState
import com.l2b.vendor.feature.rental.presentation.viewmodel.ManageTeamViewModel

private object InviteTeamLayout {
    val screenPadding = 16.dp
    val cardGap = 16.dp
    val inviteCodeCorner = 12.dp
    val inviteCodePadding = 16.dp
    val stepIconSize = 20.dp
    val stepRowPaddingVertical = 12.dp
}

@Composable
fun InviteTeamMemberScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ManageTeamViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.copiedMessage) {
        uiState.copiedMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.onCopiedMessageShown()
        }
    }

    InviteTeamMemberContent(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onBackClick = onBackClick,
        onCopyCodeClick = {
            clipboardManager.setText(AnnotatedString(uiState.inviteCode))
            viewModel.onInviteCodeCopied()
        },
        onSendCodeClick = {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, viewModel.shareMessage)
            }
            context.startActivity(Intent.createChooser(shareIntent, "Send the code"))
        },
        modifier = modifier,
    )
}

@Composable
fun InviteTeamMemberContent(
    uiState: ManageTeamUiState,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onCopyCodeClick: () -> Unit,
    onSendCodeClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            L2BTopBar(
                title = "Invite team member",
                onBackClick = onBackClick,
                containerColor = L2BColors.White,
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = InviteTeamLayout.screenPadding,
                end = InviteTeamLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingXl,
            ),
            verticalArrangement = Arrangement.spacedBy(InviteTeamLayout.cardGap),
        ) {
            item {
                HowToInviteTeamCard(steps = uiState.inviteSteps)
            }
            item {
                InviteCodeCard(
                    inviteCode = uiState.inviteCode,
                    onCopyCodeClick = onCopyCodeClick,
                    onSendCodeClick = onSendCodeClick,
                )
            }
        }
    }
}

@Composable
private fun HowToInviteTeamCard(
    steps: List<InviteTeamStep>,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        Text(
            text = "How to invite Team",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        steps.forEachIndexed { index, step ->
            if (index > 0) {
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = L2BDimens.spacingSm),
                    thickness = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                )
            } else {
                HorizontalDivider(
                    modifier = Modifier.padding(top = L2BDimens.spacingMd, bottom = L2BDimens.spacingSm),
                    thickness = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                )
            }
            InviteTeamStepRow(step = step)
        }
    }
}

@Composable
private fun InviteTeamStepRow(
    step: InviteTeamStep,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = InviteTeamLayout.stepRowPaddingVertical),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = step.icon,
            contentDescription = null,
            tint = L2BColors.Neutral3,
            modifier = Modifier.size(InviteTeamLayout.stepIconSize),
        )
        Text(
            text = step.title,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral2,
            modifier = Modifier.padding(start = L2BDimens.spacingMd),
        )
    }
}

@Composable
private fun InviteCodeCard(
    inviteCode: String,
    onCopyCodeClick: () -> Unit,
    onSendCodeClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        InviteCodeBox(
            inviteCode = inviteCode,
            onCopyClick = onCopyCodeClick,
        )
        Text(
            text = "Share this code with your team member to connect their account with yours.",
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd),
        )
        TextButton(
            onClick = onSendCodeClick,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = L2BDimens.spacingSm),
        ) {
            Text(
                text = "Send the code",
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Success1,
            )
        }
    }
}

@Composable
private fun InviteCodeBox(
    inviteCode: String,
    onCopyClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(InviteTeamLayout.inviteCodeCorner)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .border(L2BDimens.inputFieldBorder, L2BColors.Neutral5, shape)
            .padding(InviteTeamLayout.inviteCodePadding),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = inviteCode,
                style = L2BTheme.typography.title.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                ),
                color = L2BColors.Neutral1,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
            )
            Icon(
                imageVector = Icons.Outlined.ContentCopy,
                contentDescription = "Copy invite code",
                tint = L2BColors.Neutral2,
                modifier = Modifier
                    .size(L2BDimens.iconSizeSmall)
                    .clickable(onClick = onCopyClick),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun InviteTeamMemberScreenPreview() {
    AppTheme {
        InviteTeamMemberContent(
            uiState = ManageTeamUiState(
                inviteCode = ManageTeamMockData.INVITE_CODE,
                inviteSteps = ManageTeamMockData.inviteSteps(),
            ),
            snackbarHostState = remember { SnackbarHostState() },
            onBackClick = {},
            onCopyCodeClick = {},
            onSendCodeClick = {},
        )
    }
}
