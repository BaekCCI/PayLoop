package com.hunnit.payloop.presentation.common.persondetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.component.PayLoopDragHandle
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSheetSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

private val FilterCheckIconSize = 20.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonHistoryFilterBottomSheet(
    selectedFilter: PersonHistoryFilter,
    onSelect: (PersonHistoryFilter) -> Unit,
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
        PersonHistoryFilterSheetContent(
            selectedFilter = selectedFilter,
            onSelect = onSelect,
            onCloseClick = onDismissRequest,
        )
    }
}

@Composable
private fun PersonHistoryFilterSheetContent(
    selectedFilter: PersonHistoryFilter,
    onSelect: (PersonHistoryFilter) -> Unit,
    onCloseClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(
                    top = PayLoopSheetSpacing.contentPaddingTop,
                    bottom = PayLoopSheetSpacing.contentPaddingBottom,
                ),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = PayLoopSpacing.screenMargin)
                    .padding(
                        start = PayLoopSheetSpacing.titlePaddingHorizontal,
                        top = PayLoopSheetSpacing.titlePaddingTop,
                        bottom = PayLoopSheetSpacing.titlePaddingBottom,
                    ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.person_detail_history_filter_title),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            IconButton(onClick = onCloseClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_close),
                    contentDescription = stringResource(R.string.cd_close),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        PersonHistoryFilter.entries.forEach { filter ->
            PersonHistoryFilterRow(
                label = stringResource(filter.labelRes),
                selected = filter == selectedFilter,
                onClick = { onSelect(filter) },
            )
        }
    }
}

@Composable
private fun PersonHistoryFilterRow(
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
        if (selected) {
            Icon(
                painter = painterResource(R.drawable.ic_check),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(FilterCheckIconSize),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PersonHistoryFilterSheetContentPreview() {
    PayLoopTheme {
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow) {
            PersonHistoryFilterSheetContent(
                selectedFilter = PersonHistoryFilter.ALL,
                onSelect = {},
                onCloseClick = {},
            )
        }
    }
}
