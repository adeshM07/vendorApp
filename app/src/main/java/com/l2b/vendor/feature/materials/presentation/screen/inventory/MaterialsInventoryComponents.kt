package com.l2b.vendor.feature.materials.presentation.screen.inventory

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BSearchField
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.materials.presentation.state.MaterialsInventoryItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsInventoryStockFilter
import kotlinx.coroutines.launch
import kotlin.math.roundToInt
import kotlinx.coroutines.coroutineScope

internal object MaterialsInventoryItemLayout {
    val listGap = 12.dp
    val searchToListGap = 16.dp
    val filterButtonSize = 44.dp
    val filterButtonRadius = 8.dp
    val filterChipsTopGap = 12.dp
    val itemImageSize = 48.dp
    val itemImageRadius = 8.dp
    val itemPadding = 12.dp
    val itemRadius = 12.dp
    val swipeActionWidth = 88.dp
    val swipeSettleDurationMs = 200
    val statusDotSize = 8.dp
    val sectionHeaderTopGap = 16.dp
}

private data class MaterialsInventoryCardPresentation(
    val quantityAmount: String,
    val quantityUnit: String,
    val isInStock: Boolean,
)

private fun MaterialsInventoryItem.cardPresentation(): MaterialsInventoryCardPresentation {
    val unit = when (id) {
        "inv-cement" -> "Bags"
        "inv-steel" -> "Tons"
        "inv-pvc" -> "Piece"
        else -> "Pieces"
    }
    val displayQuantity = when (id) {
        "inv-cement" -> "50"
        else -> quantity.toString()
    }
    return MaterialsInventoryCardPresentation(
        quantityAmount = displayQuantity,
        quantityUnit = unit,
        isInStock = quantity > 0,
    )
}

@Composable
fun MaterialsInventoryAddProductButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BOutlinedButton(
        text = "+ Add Product",
        onClick = onClick,
        modifier = modifier.height(L2BDimens.buttonHeightSmall),
        contentColor = L2BColors.Neutral1,
        textStyle = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
    )
}

@Composable
fun MaterialsInventoryCatalogHeader(
    onSeeAllClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "All Material Inventory",
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        Text(
            text = "See All",
            style = L2BTheme.typography.subHeading.copy(fontWeight = FontWeight.Medium),
            color = L2BColors.Success1,
            modifier = Modifier.clickable(onClick = onSeeAllClick),
        )
    }
}

@Composable
fun MaterialsInventorySearchRow(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    selectedFilter: MaterialsInventoryStockFilter,
    onFilterSelected: (MaterialsInventoryStockFilter) -> Unit,
    modifier: Modifier = Modifier,
) {
    var filterChipsVisible by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            L2BSearchField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                placeholder = "Search material",
                modifier = Modifier.weight(1f),
            )
            Surface(
                onClick = { filterChipsVisible = !filterChipsVisible },
                modifier = Modifier.size(MaterialsInventoryItemLayout.filterButtonSize),
                shape = RoundedCornerShape(MaterialsInventoryItemLayout.filterButtonRadius),
                color = if (filterChipsVisible) L2BColors.Primary5 else L2BColors.White,
                border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Outlined.FilterList,
                        contentDescription = "Filter",
                        tint = L2BColors.Neutral1,
                    )
                }
            }
        }
        if (filterChipsVisible) {
            MaterialsInventoryStockFilterChips(
                selectedFilter = selectedFilter,
                onFilterSelected = onFilterSelected,
                modifier = Modifier.padding(top = MaterialsInventoryItemLayout.filterChipsTopGap),
            )
        }
    }
}

@Composable
fun MaterialsInventoryStockFilterChips(
    selectedFilter: MaterialsInventoryStockFilter,
    onFilterSelected: (MaterialsInventoryStockFilter) -> Unit,
    modifier: Modifier = Modifier,
) {
    val chipShape = RoundedCornerShape(L2BDimens.pillTabHeight / 2)
    val scrollState = rememberScrollState()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState),
        horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
    ) {
        MaterialsInventoryStockFilter.entries.forEach { filter ->
            val selected = filter == selectedFilter
            FilterChip(
                selected = selected,
                onClick = { onFilterSelected(filter) },
                modifier = Modifier.height(L2BDimens.pillTabHeight),
                shape = chipShape,
                label = {
                    Text(
                        text = filter.label,
                        style = if (selected) {
                            L2BTheme.typography.switcher
                        } else {
                            L2BTheme.typography.subTitle
                        },
                        color = if (selected) L2BColors.Neutral1 else L2BColors.Neutral3,
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = L2BColors.White,
                    labelColor = L2BColors.Neutral3,
                    selectedContainerColor = L2BColors.Primary5,
                    selectedLabelColor = L2BColors.Neutral1,
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = selected,
                    borderColor = L2BColors.Neutral5,
                    selectedBorderColor = Color.Transparent,
                    disabledBorderColor = L2BColors.Neutral5,
                    borderWidth = L2BDimens.inputFieldBorder,
                    selectedBorderWidth = L2BDimens.inputFieldBorder,
                ),
            )
        }
    }
}

@Composable
fun MaterialsInventorySwipeableItem(
    item: MaterialsInventoryItem,
    revealed: Boolean,
    onRevealRequest: () -> Unit,
    onHideRequest: () -> Unit,
    onDeleteClick: () -> Unit,
    onItemClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    val actionWidthPx = with(density) { MaterialsInventoryItemLayout.swipeActionWidth.toPx() }
    val scope = rememberCoroutineScope()
    val offsetX = remember { Animatable(0f) }

    LaunchedEffect(revealed) {
        offsetX.animateTo(
            targetValue = if (revealed) -actionWidthPx else 0f,
            animationSpec = tween(MaterialsInventoryItemLayout.swipeSettleDurationMs),
        )
    }

    val foregroundShape = if (revealed || offsetX.value < 0f) {
        RoundedCornerShape(
            topStart = MaterialsInventoryItemLayout.itemRadius,
            bottomStart = MaterialsInventoryItemLayout.itemRadius,
        )
    } else {
        RoundedCornerShape(MaterialsInventoryItemLayout.itemRadius)
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clip(RoundedCornerShape(MaterialsInventoryItemLayout.itemRadius)),
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(L2BColors.Primary5),
            contentAlignment = Alignment.CenterEnd,
        ) {
            Column(
                modifier = Modifier
                    .width(MaterialsInventoryItemLayout.swipeActionWidth)
                    .fillMaxHeight()
                    .clickable(onClick = onDeleteClick)
                    .padding(horizontal = L2BDimens.spacingSm),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(L2BColors.Danger1),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.DeleteOutline,
                        contentDescription = "Delete",
                        tint = L2BColors.White,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Text(
                    text = "Delete",
                    style = L2BTheme.typography.subHeading,
                    color = L2BColors.Danger1,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .offset { IntOffset(offsetX.value.roundToInt(), 0) }
                .clip(foregroundShape)
                .background(
                    color = L2BColors.White,
                    shape = foregroundShape,
                )
                .border(
                    width = L2BDimens.inputFieldBorder,
                    color = L2BColors.Neutral5,
                    shape = foregroundShape,
                )
                .pointerInput(revealed, actionWidthPx) {
                    coroutineScope {
                        launch {
                            detectTapGestures(
                                onTap = {
                                    if (revealed) {
                                        onHideRequest()
                                    } else {
                                        onItemClick()
                                    }
                                },
                                onLongPress = { onRevealRequest() },
                            )
                        }
                        launch {
                            detectHorizontalDragGestures(
                                onDragEnd = {
                                    scope.launch {
                                        val shouldReveal = -offsetX.value > actionWidthPx / 2f
                                        if (shouldReveal) onRevealRequest() else onHideRequest()
                                        offsetX.animateTo(
                                            targetValue = if (shouldReveal) -actionWidthPx else 0f,
                                            animationSpec = tween(MaterialsInventoryItemLayout.swipeSettleDurationMs),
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
                    }
                }
                .padding(MaterialsInventoryItemLayout.itemPadding),
        ) {
            MaterialsInventoryItemContent(item = item)
        }
    }
}

@Composable
private fun MaterialsInventoryItemContent(
    item: MaterialsInventoryItem,
    modifier: Modifier = Modifier,
) {
    val presentation = item.cardPresentation()
    val statusDotColor = if (presentation.isInStock) L2BColors.Success1 else L2BColors.Danger1
    val statusLabel = if (presentation.isInStock) "In stock" else "Out of Stock"

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(item.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(MaterialsInventoryItemLayout.itemImageSize)
                .clip(RoundedCornerShape(MaterialsInventoryItemLayout.itemImageRadius)),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = L2BDimens.spacingMd),
        ) {
            Text(
                text = item.name,
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = item.spec,
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral3,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
        Column(
            horizontalAlignment = Alignment.End,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(MaterialsInventoryItemLayout.statusDotSize)
                        .clip(CircleShape)
                        .background(statusDotColor),
                )
                Text(
                    text = statusLabel,
                    style = L2BTheme.typography.subHeading,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(start = 6.dp),
                )
            }
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        SpanStyle(
                            fontWeight = FontWeight.SemiBold,
                            color = L2BColors.Neutral1,
                        ),
                    ) {
                        append(presentation.quantityAmount)
                    }
                    withStyle(
                        SpanStyle(
                            fontWeight = FontWeight.Normal,
                            color = L2BColors.Neutral3,
                        ),
                    ) {
                        append("/${presentation.quantityUnit}")
                    }
                },
                style = L2BTheme.typography.subHeading,
                modifier = Modifier.padding(top = 4.dp),
            )
        }
    }
}

@Composable
fun MaterialsInventoryDeleteConfirmationDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(L2BColors.Black.copy(alpha = 0.45f)),
            contentAlignment = Alignment.Center,
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = L2BDimens.screenPadding),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Are you sure you want to delete the inventory permanently?",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp),
                    ) {
                        L2BOutlinedButton(
                            text = "Cancel",
                            onClick = onDismiss,
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 6.dp),
                            contentColor = L2BColors.Primary1,
                            textStyle = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        )
                        L2BPrimaryButton(
                            text = "Delete",
                            onClick = onConfirm,
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 6.dp),
                            fillWidth = false,
                            containerColor = L2BColors.Primary2,
                            contentColor = L2BColors.Neutral1,
                        )
                    }
                }
            }
        }
    }
}
