package com.l2b.vendor.core.designsystem.components.sheet

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.theme.L2BColors
import kotlinx.coroutines.delay

/**
 * L2B wrapper around M3 [ModalBottomSheet] with shared container styling and sheet state.
 * Use product-specific content in [core.ui.sheet] composables built on top of this shell.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun L2BModalBottomSheet(
    visible: Boolean,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    skipPartiallyExpanded: Boolean = false,
    showDragHandle: Boolean = false,
    requestExpanded: Boolean = false,
    content: @Composable ColumnScope.() -> Unit,
) {
    if (!visible) return

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = skipPartiallyExpanded)

    LaunchedEffect(requestExpanded) {
        if (requestExpanded) {
            // Wait for in-sheet content size animation before expanding the sheet.
            delay(320)
            sheetState.expand()
        } else if (!skipPartiallyExpanded && sheetState.currentValue == SheetValue.Expanded) {
            sheetState.partialExpand()
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        modifier = modifier,
        containerColor = L2BColors.White,
        dragHandle = if (showDragHandle) {
            { androidx.compose.material3.BottomSheetDefaults.DragHandle() }
        } else {
            null
        },
        content = content,
    )
}
