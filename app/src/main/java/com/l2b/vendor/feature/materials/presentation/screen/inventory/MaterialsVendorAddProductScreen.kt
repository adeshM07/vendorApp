package com.l2b.vendor.feature.materials.presentation.screen.inventory

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BInputFieldGap
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBarBackButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout

private object AddProductLayout {
    val screenPaddingHorizontal = 24.dp
    val screenPaddingTop = 8.dp
    val scrollBottomPadding = 24.dp
    val sectionGap = 24.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
    val statusChipHeight = 40.dp
    val statusChipRadius = 20.dp
}

private object AddProductTypography {
    val screenTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val sectionTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 20.sp,
    )
    val statusChip = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
}

private enum class AddProductStatus(val label: String) {
    InStock("In Stock"),
    OutOfStock("Out of Stock"),
    Hidden("Hidden"),
}

/**
 * Materials Vendor — Add Product form (UI only).
 * Wire [onSave] with your ViewModel / API when integrating.
 */
@Composable
fun MaterialsVendorAddProductScreen(
    onBack: () -> Unit,
    onSave: () -> Unit,
    isEditMode: Boolean = false,
    modifier: Modifier = Modifier,
) {
    var category by remember { mutableStateOf<String?>(null) }
    var productName by remember { mutableStateOf("") }
    var brand by remember { mutableStateOf<String?>(null) }
    var sellingPrice by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf<String?>(null) }
    var stockAvailable by remember { mutableStateOf("") }
    var lowStockAlert by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf<String?>(null) }
    var bagWeight by remember { mutableStateOf<String?>(null) }
    var type by remember { mutableStateOf<String?>(null) }
    var productStatus by remember { mutableIntStateOf(AddProductStatus.InStock.ordinal) }

    var categoryExpanded by remember { mutableStateOf(false) }
    var brandExpanded by remember { mutableStateOf(false) }
    var unitExpanded by remember { mutableStateOf(false) }
    var gradeExpanded by remember { mutableStateOf(false) }
    var bagWeightExpanded by remember { mutableStateOf(false) }
    var typeExpanded by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBarLayout(containerColor = L2BColors.White) {
                L2BTopBarBackButton(onClick = onBack)
                Text(
                    text = if (isEditMode) "Edit Product" else "Add Product",
                    style = AddProductTypography.screenTitle,
                    color = L2BColors.Neutral1,
                    modifier = Modifier.weight(1f),
                )
            }
        },
        bottomBar = {
            L2BPrimaryButton(
                text = "Save",
                onClick = onSave,
                containerColor = L2BColors.Primary2,
                contentColor = L2BColors.Neutral2,
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(
                        start = AddProductLayout.bottomBarPaddingHorizontal,
                        end = AddProductLayout.bottomBarPaddingHorizontal,
                        top = AddProductLayout.bottomBarPaddingTop,
                        bottom = AddProductLayout.bottomBarPaddingBottom,
                    ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(horizontal = AddProductLayout.screenPaddingHorizontal)
                .padding(
                    top = AddProductLayout.screenPaddingTop,
                    bottom = AddProductLayout.scrollBottomPadding,
                ),
        ) {
            AddProductSection(title = "Product Details") {
                AddProductDropdownField(
                    value = category,
                    placeholder = "Category *",
                    options = listOf("Cement", "Steel", "Sand", "Bricks", "PVC Pipes"),
                    expanded = categoryExpanded,
                    onExpandedChange = { categoryExpanded = it },
                    onOptionSelected = {
                        category = it
                        categoryExpanded = false
                    },
                )

                L2BOutlinedTextField(
                    value = productName,
                    onValueChange = { productName = it },
                    placeholder = "Product Name *",
                    modifier = Modifier.padding(top = L2BInputFieldGap),
                )

                AddProductDropdownField(
                    value = brand,
                    placeholder = "Brand *",
                    options = listOf("UltraTech", "Tata Steel", "ACC", "JSW", "Generic"),
                    expanded = brandExpanded,
                    onExpandedChange = { brandExpanded = it },
                    onOptionSelected = {
                        brand = it
                        brandExpanded = false
                    },
                    modifier = Modifier.padding(top = L2BInputFieldGap),
                )
            }

            AddProductSection(
                title = "Pricing",
                modifier = Modifier.padding(top = AddProductLayout.sectionGap),
            ) {
                L2BOutlinedTextField(
                    value = sellingPrice,
                    onValueChange = { sellingPrice = it },
                    placeholder = "Selling Price *",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                )

                AddProductDropdownField(
                    value = unit,
                    placeholder = "Unit *",
                    options = listOf("Bags", "Tons", "Kg", "Piece", "Cubic meter"),
                    expanded = unitExpanded,
                    onExpandedChange = { unitExpanded = it },
                    onOptionSelected = {
                        unit = it
                        unitExpanded = false
                    },
                    modifier = Modifier.padding(top = L2BInputFieldGap),
                )
            }

            AddProductSection(
                title = "Inventory",
                modifier = Modifier.padding(top = AddProductLayout.sectionGap),
            ) {
                L2BOutlinedTextField(
                    value = stockAvailable,
                    onValueChange = { stockAvailable = it },
                    placeholder = "Stock Available *",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                )

                L2BOutlinedTextField(
                    value = lowStockAlert,
                    onValueChange = { lowStockAlert = it },
                    placeholder = "Low Stock Alert At",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.padding(top = L2BInputFieldGap),
                )
            }

            AddProductSection(
                title = "Specifications",
                modifier = Modifier.padding(top = AddProductLayout.sectionGap),
            ) {
                AddProductDropdownField(
                    value = grade,
                    placeholder = "Grade",
                    options = listOf("Grade A", "Grade B", "Grade C", "Premium", "Standard"),
                    expanded = gradeExpanded,
                    onExpandedChange = { gradeExpanded = it },
                    onOptionSelected = {
                        grade = it
                        gradeExpanded = false
                    },
                )

                AddProductDropdownField(
                    value = bagWeight,
                    placeholder = "Bag Weight",
                    options = listOf("25 kg", "40 kg", "50 kg"),
                    expanded = bagWeightExpanded,
                    onExpandedChange = { bagWeightExpanded = it },
                    onOptionSelected = {
                        bagWeight = it
                        bagWeightExpanded = false
                    },
                    modifier = Modifier.padding(top = L2BInputFieldGap),
                )

                AddProductDropdownField(
                    value = type,
                    placeholder = "Type",
                    options = listOf("OPC", "PPC", "TMT", "MS", "HDPE"),
                    expanded = typeExpanded,
                    onExpandedChange = { typeExpanded = it },
                    onOptionSelected = {
                        type = it
                        typeExpanded = false
                    },
                    modifier = Modifier.padding(top = L2BInputFieldGap),
                )
            }

            AddProductSection(
                title = "Product Status",
                modifier = Modifier.padding(top = AddProductLayout.sectionGap),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
                ) {
                    AddProductStatus.entries.forEachIndexed { index, status ->
                        AddProductStatusChip(
                            label = status.label,
                            selected = productStatus == index,
                            onClick = { productStatus = index },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AddProductSection(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = AddProductTypography.sectionTitle,
            color = L2BColors.Neutral2,
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BInputFieldGap),
        ) {
            content()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddProductDropdownField(
    value: String?,
    placeholder: String,
    options: List<String>,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onOptionSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val displayText = value?.takeIf { it.isNotBlank() }
    val isPlaceholder = displayText == null
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "addProductDropdownChevron",
    )

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = onExpandedChange,
        modifier = modifier.fillMaxWidth(),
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
                text = displayText ?: placeholder,
                style = L2BTheme.typography.subTitle,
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
                    .size(L2BDimens.iconSizeSmall)
                    .rotate(chevronRotation),
            )
        }
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandedChange(false) },
            containerColor = L2BColors.White,
            tonalElevation = 0.dp,
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = option,
                            style = L2BTheme.typography.subTitle,
                            color = if (value == option) L2BColors.Neutral1 else L2BColors.Neutral3,
                            fontWeight = if (value == option) FontWeight.SemiBold else FontWeight.Normal,
                        )
                    },
                    onClick = { onOptionSelected(option) },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                )
            }
        }
    }
}

@Composable
private fun AddProductStatusChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(AddProductLayout.statusChipRadius)
    val backgroundColor = if (selected) L2BColors.Primary5 else L2BColors.White
    val borderColor = if (selected) L2BColors.Primary2 else L2BColors.Neutral5
    val textColor = if (selected) L2BColors.Neutral1 else L2BColors.Neutral3

    Box(
        modifier = modifier
            .height(AddProductLayout.statusChipHeight)
            .clip(shape)
            .border(width = L2BDimens.inputFieldBorder, color = borderColor, shape = shape)
            .background(backgroundColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = AddProductTypography.statusChip,
            color = textColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorAddProductScreenPreview() {
    AppTheme {
        MaterialsVendorAddProductScreen(
            onBack = {},
            onSave = {},
        )
    }
}
