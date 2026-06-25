package com.l2b.vendor.feature.rental.presentation.screen.team

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

private object TeamMemberSwipeLayout {
    val actionWidth = 88.dp
    val actionIconSize = 24.dp
    val actionIconGlyphSize = 20.dp
    val settleDurationMs = 200
    val cardRadius = 16.dp
    val containerShape = RoundedCornerShape(cardRadius)
    val foregroundRevealedShape = RoundedCornerShape(
        topStart = cardRadius,
        bottomStart = cardRadius,
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TeamMemberSwipeableCard(
    revealed: Boolean,
    onRevealRequest: () -> Unit,
    onHideRequest: () -> Unit,
    onRemoveClick: () -> Unit,
    onCardClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val density = LocalDensity.current
    val actionWidthPx = with(density) { TeamMemberSwipeLayout.actionWidth.toPx() }
    val scope = rememberCoroutineScope()
    val offsetX = remember { Animatable(0f) }

    LaunchedEffect(revealed) {
        offsetX.animateTo(
            targetValue = if (revealed) -actionWidthPx else 0f,
            animationSpec = tween(TeamMemberSwipeLayout.settleDurationMs),
        )
    }

    val exposingActions = revealed || offsetX.value < 0f
    val foregroundShape = if (exposingActions) {
        TeamMemberSwipeLayout.foregroundRevealedShape
    } else {
        TeamMemberSwipeLayout.containerShape
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clip(TeamMemberSwipeLayout.containerShape)
            .background(L2BColors.Primary5),
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .width(TeamMemberSwipeLayout.actionWidth)
                .fillMaxHeight(),
            contentAlignment = Alignment.Center,
        ) {
            TeamMemberRemoveAction(onClick = onRemoveClick)
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .offset { IntOffset(offsetX.value.roundToInt(), 0) }
                .clip(foregroundShape)
                .background(L2BColors.White, foregroundShape)
                .border(
                    width = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                    shape = foregroundShape,
                )
                .pointerInput(revealed, actionWidthPx) {
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            scope.launch {
                                val shouldReveal = -offsetX.value > actionWidthPx / 2f
                                if (shouldReveal) {
                                    onRevealRequest()
                                } else {
                                    onHideRequest()
                                }
                                offsetX.animateTo(
                                    targetValue = if (shouldReveal) -actionWidthPx else 0f,
                                    animationSpec = tween(TeamMemberSwipeLayout.settleDurationMs),
                                )
                            }
                        },
                        onHorizontalDrag = { _, dragAmount ->
                            scope.launch {
                                offsetX.snapTo(
                                    (offsetX.value + dragAmount).coerceIn(-actionWidthPx, 0f),
                                )
                            }
                        },
                    )
                }
                .combinedClickable(
                    onClick = {
                        if (revealed) {
                            onHideRequest()
                        } else {
                            onCardClick()
                        }
                    },
                    onLongClick = onRevealRequest,
                ),
        ) {
            content()
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun TeamMemberRemoveAction(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.combinedClickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(TeamMemberSwipeLayout.actionIconSize)
                .clip(CircleShape)
                .background(L2BColors.Danger1),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Outlined.DeleteOutline,
                contentDescription = "Remove",
                tint = L2BColors.White,
                modifier = Modifier.size(TeamMemberSwipeLayout.actionIconGlyphSize),
            )
        }
        Text(
            text = "Remove",
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Normal),
            color = L2BColors.Danger1,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 4.dp),
        )
    }
}
