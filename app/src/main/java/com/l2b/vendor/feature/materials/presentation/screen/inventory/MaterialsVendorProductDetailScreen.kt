package com.l2b.vendor.feature.materials.presentation.screen.inventory

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBarBackButton
import com.l2b.vendor.core.designsystem.icons.L2BInfoIcon
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout
import com.l2b.vendor.core.ui.importcsv.L2BMaterialsImportCsvCard

private object ProductDetailLayout {
    val screenPaddingHorizontal = 24.dp
    val screenPaddingTop = 8.dp
    val scrollBottomPadding = 24.dp
    val sectionGap = 16.dp
    val cardRadius = 12.dp
    val cardPadding = 16.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
    val productImageSize = 48.dp
    val productImageRadius = 8.dp
    val stockBadgeRadius = 12.dp
    val stockDotSize = 8.dp
    val lastUpdatedRadius = 6.dp
    val warningRadius = 8.dp
}

private object ProductDetailTypography {
    val screenTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val stockBadgeLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val lastUpdated = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        lineHeight = 14.sp,
    )
    val warning = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
}

private data class ProductDetailDisplay(
    val imageRes: Int,
    val title: String,
    val subtitle: String,
    val stockStatusLabel: String,
    val stockStatusDotColor: androidx.compose.ui.graphics.Color,
    val stockQuantityAmount: String,
    val stockQuantityUnit: String,
    val lastUpdated: String,
    val showLowStockWarning: Boolean,
    val category: String,
    val rows: List<Pair<String, String>>,
)

private fun productDetailDisplay(productId: String): ProductDetailDisplay {
    return when (productId) {
        "inv-brick" -> ProductDetailDisplay(
            imageRes = R.drawable.ic_material_cement,
            title = "Red Clay Brick",
            subtitle = "9\"x3\"x3\" (230x75x75mm) - Single",
            stockStatusLabel = "In stock",
            stockStatusDotColor = L2BColors.Success1,
            stockQuantityAmount = "2000",
            stockQuantityUnit = "Pieces",
            lastUpdated = "Last Updated 22 Jun 2026",
            showLowStockWarning = false,
            category = "Bricks",
            rows = listOf(
                "Product Name" to "Red Clay Brick Standard",
                "Brand" to "Generic",
                "Pricing" to "₹8",
                "Unit" to "Piece",
                "Stock Available" to "2000 Pieces",
                "Low stock Alert" to "500 Pieces",
                "Grade" to "First Class",
                "Bag Weight" to "3 KG",
                "Type" to "Clay",
                "Status" to "In Stock",
            ),
        )
        else -> ProductDetailDisplay(
            imageRes = R.drawable.ic_material_cement,
            title = "UltraTech Cement",
            subtitle = "OPC 53",
            stockStatusLabel = "Low Stock",
            stockStatusDotColor = L2BColors.Primary1,
            stockQuantityAmount = "50",
            stockQuantityUnit = "Bags",
            lastUpdated = "Last Updated 22 Jun 2026",
            showLowStockWarning = true,
            category = "Cement",
            rows = listOf(
                "Product Name" to "UltraTech OPC 53 Cement",
                "Brand" to "Ultratech",
                "Pricing" to "₹420",
                "Unit" to "Bag",
                "Stock Available" to "500 Bags",
                "Low stock Alert" to "50 Bags",
                "Grade" to "OPC 33",
                "Bag Weight" to "25 KG",
                "Type" to "OPC",
                "Status" to "In Stock",
            ),
        )
    }
}

/** Materials Vendor — Product Details (UI only). */
@Composable
fun MaterialsVendorProductDetailScreen(
    productId: String,
    onBack: () -> Unit,
    onEdit: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val display = remember(productId) { productDetailDisplay(productId) }
    var importExpanded by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBarLayout(containerColor = L2BColors.White) {
                L2BTopBarBackButton(onClick = onBack)
                Text(
                    text = "Product Details",
                    style = ProductDetailTypography.screenTitle,
                    color = L2BColors.Neutral1,
                    modifier = Modifier.weight(1f),
                )
                ProductDetailStockBadge(
                    statusLabel = display.stockStatusLabel,
                    dotColor = display.stockStatusDotColor,
                    quantityAmount = display.stockQuantityAmount,
                    quantityUnit = display.stockQuantityUnit,
                )
            }
        },
        bottomBar = {
            L2BPrimaryButton(
                text = "Edit",
                onClick = onEdit,
                containerColor = L2BColors.Primary2,
                contentColor = L2BColors.Neutral2,
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(
                        start = ProductDetailLayout.bottomBarPaddingHorizontal,
                        end = ProductDetailLayout.bottomBarPaddingHorizontal,
                        top = ProductDetailLayout.bottomBarPaddingTop,
                        bottom = ProductDetailLayout.bottomBarPaddingBottom,
                    ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(horizontal = ProductDetailLayout.screenPaddingHorizontal)
                .padding(
                    top = ProductDetailLayout.screenPaddingTop,
                    bottom = ProductDetailLayout.scrollBottomPadding,
                ),
            verticalArrangement = Arrangement.spacedBy(ProductDetailLayout.sectionGap),
        ) {
            L2BMaterialsImportCsvCard(
                expanded = importExpanded,
                onExpandedChange = { importExpanded = it },
                onImportClick = {},
                onDownloadSampleClick = {},
                selectedFileName = null,
            )

            ProductDetailSummaryCard(display = display)

            ProductDetailCategoryRow(category = display.category)

            ProductDetailInfoCard(rows = display.rows)
        }
    }
}

@Composable
private fun ProductDetailStockBadge(
    statusLabel: String,
    dotColor: androidx.compose.ui.graphics.Color,
    quantityAmount: String,
    quantityUnit: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(ProductDetailLayout.stockBadgeRadius),
        color = L2BColors.White,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Primary4),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.End,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(ProductDetailLayout.stockDotSize)
                        .clip(CircleShape)
                        .background(dotColor),
                )
                Text(
                    text = statusLabel,
                    style = ProductDetailTypography.stockBadgeLabel,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(start = 6.dp),
                )
            }
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = L2BColors.Neutral1)) {
                        append(quantityAmount)
                    }
                    withStyle(SpanStyle(fontWeight = FontWeight.Normal, color = L2BColors.Neutral3)) {
                        append(" / $quantityUnit")
                    }
                },
                style = ProductDetailTypography.stockBadgeLabel,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

@Composable
private fun ProductDetailSummaryCard(
    display: ProductDetailDisplay,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(ProductDetailLayout.cardRadius)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(L2BDimens.inputFieldBorder, L2BColors.Neutral5, shape)
            .clip(shape)
            .background(L2BColors.White)
            .padding(ProductDetailLayout.cardPadding),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
        ) {
            Image(
                painter = painterResource(display.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(ProductDetailLayout.productImageSize)
                    .clip(RoundedCornerShape(ProductDetailLayout.productImageRadius)),
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = L2BDimens.spacingMd),
            ) {
                Text(
                    text = display.title,
                    style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = display.subtitle,
                    style = L2BTheme.typography.subHeading,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }
            Text(
                text = display.lastUpdated,
                style = ProductDetailTypography.lastUpdated,
                color = L2BColors.Neutral2,
                modifier = Modifier
                    .clip(RoundedCornerShape(ProductDetailLayout.lastUpdatedRadius))
                    .background(L2BColors.Primary5)
                    .padding(horizontal = 8.dp, vertical = 4.dp),
            )
        }

        if (display.showLowStockWarning) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .clip(RoundedCornerShape(ProductDetailLayout.warningRadius))
                    .background(L2BColors.Danger4)
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                L2BInfoIcon(
                    modifier = Modifier.size(16.dp),
                    tint = L2BColors.Danger1,
                )
                Text(
                    text = "Low stock products are running out. Update Inventory or restock soon.",
                    style = ProductDetailTypography.warning,
                    color = L2BColors.Danger1,
                    modifier = Modifier.padding(start = 8.dp),
                )
            }
        }
    }
}

@Composable
private fun ProductDetailCategoryRow(
    category: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "Category",
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral1,
        )
        Text(
            text = category,
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Primary1,
        )
    }
}

@Composable
private fun ProductDetailInfoCard(
    rows: List<Pair<String, String>>,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(ProductDetailLayout.cardRadius)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(L2BDimens.inputFieldBorder, L2BColors.Neutral5, shape)
            .clip(shape)
            .background(L2BColors.White)
            .padding(ProductDetailLayout.cardPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        rows.forEach { (label, value) ->
            ProductDetailInfoRow(label = label, value = value)
        }
    }
}

@Composable
private fun ProductDetailInfoRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
    ) {
        Text(
            text = label,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = value,
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(start = L2BDimens.spacingMd),
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorProductDetailPreview() {
    AppTheme {
        MaterialsVendorProductDetailScreen(
            productId = "inv-cement",
            onBack = {},
        )
    }
}
