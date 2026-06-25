package com.l2b.vendor.feature.helplegal.presentation.screen

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.ui.scaffold.L2BScreenScaffold
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme

private object HelpSupportLayout {
    val screenPadding = 16.dp
    val cardGap = 16.dp
    val liveChatIllustrationHeight = 200.dp
    val ticketIllustrationWidth = 120.dp
    val ticketIllustrationHeight = 108.dp
    val ticketContentGap = 12.dp
    val actionRowPaddingVertical = 8.dp
    val ticketCardBottomPadding = 8.dp
    const val supportPhoneUri = "tel:+911800000000"
}

@Composable
fun HelpSupportScreen(
    onBackClick: () -> Unit,
    onLiveChatClick: () -> Unit = {},
    onRaiseTicketClick: () -> Unit = {},
    onTicketHistoryClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    HelpSupportContent(
        onBackClick = onBackClick,
        onCallSupportClick = { openSupportDialer(context) },
        onLiveChatClick = onLiveChatClick,
        onRaiseTicketClick = onRaiseTicketClick,
        onTicketHistoryClick = onTicketHistoryClick,
        modifier = modifier,
    )
}

@Composable
private fun HelpSupportContent(
    onBackClick: () -> Unit,
    onCallSupportClick: () -> Unit,
    onLiveChatClick: () -> Unit,
    onRaiseTicketClick: () -> Unit,
    onTicketHistoryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BScreenScaffold(
        title = "Help & Support",
        onBackClick = onBackClick,
        outlinedActionText = "Call Support",
        onOutlinedActionClick = onCallSupportClick,
        modifier = modifier,
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = HelpSupportLayout.screenPadding,
                end = HelpSupportLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingXl,
            ),
            verticalArrangement = Arrangement.spacedBy(HelpSupportLayout.cardGap),
        ) {
            item {
                LiveChatCard(onLiveChatClick = onLiveChatClick)
            }
            item {
                SupportTicketCard(
                    onRaiseTicketClick = onRaiseTicketClick,
                    onTicketHistoryClick = onTicketHistoryClick,
                )
            }
        }
    }
}

@Composable
private fun LiveChatCard(
    onLiveChatClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        Image(
            painter = painterResource(R.drawable.ic_help_live_chat_illustration),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(HelpSupportLayout.liveChatIllustrationHeight),
            contentScale = ContentScale.Fit,
        )
        Text(
            text = "We're ready to help - just choose an option below.",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.Medium),
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
        Text(
            text = "Working Hours : 8:00 AM - 8:00 PM",
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(top = L2BDimens.spacingXs),
        )
        LiveChatButton(
            onClick = onLiveChatClick,
            modifier = Modifier.padding(top = L2BDimens.spacingLg),
        )
    }
}

@Composable
private fun LiveChatButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(L2BDimens.buttonHeight),
        shape = L2BShapes.button,
        colors = ButtonDefaults.buttonColors(
            containerColor = L2BColors.Primary2,
            contentColor = L2BColors.Neutral1,
        ),
    ) {
        Icon(
            imageVector = Icons.Outlined.ChatBubbleOutline,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
        )
        Text(
            text = "Live chat",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            modifier = Modifier.padding(start = L2BDimens.spacingSm),
        )
    }
}

@Composable
private fun SupportTicketCard(
    onRaiseTicketClick: () -> Unit,
    onTicketHistoryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(
        modifier = modifier,
        contentPadding = PaddingValues(
            start = L2BDimens.cardPadding,
            end = L2BDimens.cardPadding,
            top = L2BDimens.cardPadding,
            bottom = HelpSupportLayout.ticketCardBottomPadding,
        ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(HelpSupportLayout.ticketContentGap),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Raise a Support Ticket for Assistance",
                    style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                )
                Text(
                    text = "Just fill in your details and we'll get back to you with a solution soon.",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(top = L2BDimens.spacingXs),
                )
            }
            SupportTicketIllustration()
        }
        HorizontalDivider(
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
            thickness = L2BDimens.inputFieldBorder,
            color = L2BColors.Neutral5,
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = HelpSupportLayout.actionRowPaddingVertical),
        ) {
            HelpSupportActionLabel(
                text = "Raise Ticket",
                onClick = onRaiseTicketClick,
                modifier = Modifier.weight(1f),
            )
            VerticalDivider(
                thickness = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
            )
            HelpSupportActionLabel(
                text = "Ticket history",
                onClick = onTicketHistoryClick,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun SupportTicketIllustration(
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .width(HelpSupportLayout.ticketIllustrationWidth)
            .height(HelpSupportLayout.ticketIllustrationHeight)
            .clip(RoundedCornerShape(12.dp))
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(L2BColors.Primary5, L2BColors.Primary4),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Outlined.SupportAgent,
            contentDescription = null,
            tint = L2BColors.Auxiliary2,
            modifier = Modifier.size(48.dp),
        )
    }
}

@Composable
private fun HelpSupportActionLabel(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Success1,
            textAlign = TextAlign.Center,
        )
    }
}

private fun openSupportDialer(context: android.content.Context) {
    context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse(HelpSupportLayout.supportPhoneUri)))
}

@Preview(showBackground = true)
@Composable
private fun HelpSupportScreenPreview() {
    AppTheme {
        HelpSupportContent(
            onBackClick = {},
            onCallSupportClick = {},
            onLiveChatClick = {},
            onRaiseTicketClick = {},
            onTicketHistoryClick = {},
            modifier = Modifier.background(L2BColors.White),
        )
    }
}
