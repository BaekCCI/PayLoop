package com.hunnit.payloop.presentation.all.sort

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.component.ActionButton
import com.hunnit.payloop.core.designsystem.component.PayLoopDragHandle
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSheetSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

private val SortIndicatorSize = 24.dp
private val SortIndicatorBorderWidth = 1.dp
private val SortIndicatorIconSize = 14.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllSortBottomSheet(
    selectedSort: AllSortOption,
    onApply: (AllSortOption) -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
        shape = PayLoopExtraShapes.bottomSheetTop,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        dragHandle = { PayLoopDragHandle() },
    ) {
        AllSortSheetContent(selectedSort = selectedSort, onApply = onApply)
    }
}

@Composable
private fun AllSortSheetContent(
    selectedSort: AllSortOption,
    onApply: (AllSortOption) -> Unit,
    modifier: Modifier = Modifier,
) {
    var pendingSort by remember(selectedSort) { mutableStateOf(selectedSort) }

    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(
                    top = PayLoopSheetSpacing.contentPaddingTop,
                    bottom = PayLoopSheetSpacing.contentPaddingBottom,
                ),
    ) {
        Text(
            text = stringResource(R.string.all_sort_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier =
                Modifier
                    .padding(horizontal = PayLoopSpacing.screenMargin)
                    .padding(
                        start = PayLoopSheetSpacing.titlePaddingHorizontal,
                        end = PayLoopSheetSpacing.titlePaddingHorizontal,
                        top = PayLoopSheetSpacing.titlePaddingTop,
                        bottom = PayLoopSheetSpacing.titlePaddingBottom,
                    ),
        )
        AllSortOption.entries.forEach { option ->
            AllSortOptionRow(
                label = stringResource(option.labelRes),
                selected = option == pendingSort,
                onClick = { pendingSort = option },
            )
        }
        ActionButton(
            label = stringResource(R.string.all_sort_apply),
            onClick = { onApply(pendingSort) },
            modifier =
                Modifier
                    .padding(horizontal = PayLoopSpacing.screenMargin)
                    .padding(top = PayLoopSpacing.sectionSpacingMin),
        )
    }
}

@Composable
private fun AllSortOptionRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .selectable(selected = selected, onClick = onClick, role = Role.RadioButton)
                .padding(horizontal = PayLoopSpacing.screenMargin)
                .padding(
                    horizontal = PayLoopSheetSpacing.optionRowPaddingHorizontal,
                    vertical = PayLoopSpacing.cardPaddingMin,
                ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
        )
        AllSortIndicator(selected = selected)
    }
}

@Composable
private fun AllSortIndicator(
    selected: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier =
            modifier
                .size(SortIndicatorSize)
                .then(
                    if (selected) {
                        Modifier.background(
                            color = MaterialTheme.colorScheme.primary,
                            shape = CircleShape,
                        )
                    } else {
                        Modifier.border(
                            width = SortIndicatorBorderWidth,
                            color = MaterialTheme.colorScheme.outline,
                            shape = CircleShape,
                        )
                    },
                ),
        contentAlignment = Alignment.Center,
    ) {
        if (selected) {
            Icon(
                painter = painterResource(R.drawable.ic_check),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(SortIndicatorIconSize),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AllSortSheetContentPreview() {
    PayLoopTheme {
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow) {
            AllSortSheetContent(selectedSort = AllSortOption.LATEST, onApply = {})
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AllSortSheetContentLowestAmountSelectedPreview() {
    PayLoopTheme {
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow) {
            AllSortSheetContent(selectedSort = AllSortOption.LOWEST_AMOUNT, onApply = {})
        }
    }
}
