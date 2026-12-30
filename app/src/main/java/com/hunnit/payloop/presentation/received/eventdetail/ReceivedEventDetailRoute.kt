package com.hunnit.payloop.presentation.received.eventdetail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.component.PayLoopBackTopAppBar
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.presentation.common.component.PayLoopRecordListItem
import com.hunnit.payloop.presentation.received.ReceivedEventRecordUiModel
import com.hunnit.payloop.presentation.received.ReceivedEventUiModel
import com.hunnit.payloop.presentation.received.eventcreate.ReceivedEventDeleteConfirmDialog
import com.hunnit.payloop.presentation.received.guestCount
import com.hunnit.payloop.presentation.received.sampleReceivedEvents
import com.hunnit.payloop.presentation.received.totalAmount

private val SearchFieldIconSize = 16.dp
private val FabMargin = 16.dp
private val FabSize = 56.dp
private val ListBottomPadding = FabMargin + FabSize + PayLoopSpacing.itemSpacing
private val CategoryChipPaddingHorizontal = 12.dp
private val CategoryChipPaddingVertical = 4.dp
private val CategoryChipBackgroundAlpha = 0.15f

@Composable
fun ReceivedEventDetailRoute(
    event: ReceivedEventUiModel,
    onBackClick: () -> Unit,
    onAddRecordClick: () -> Unit,
    onRecordClick: (ReceivedEventRecordUiModel) -> Unit,
    onSearchClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
) {
    ReceivedEventDetailScreen(
        event = event,
        onBackClick = onBackClick,
        onAddRecordClick = onAddRecordClick,
        onRecordClick = onRecordClick,
        onSearchClick = onSearchClick,
        onEditClick = onEditClick,
        onDeleteClick = onDeleteClick,
    )
}

@Composable
fun ReceivedEventDetailScreen(
    event: ReceivedEventUiModel,
    onBackClick: () -> Unit,
    onAddRecordClick: () -> Unit,
    onRecordClick: (ReceivedEventRecordUiModel) -> Unit,
    onSearchClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var sortOption by remember { mutableStateOf(ReceivedGuestSortOption.DEFAULT) }
    var showSortSheet by remember { mutableStateOf(false) }
    var showMoreMenu by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    val sortedRecords =
        remember(event.records, sortOption) {
            event.records.sortedByGuestOption(sortOption)
        }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
        ) {
            PayLoopBackTopAppBar(
                onBackClick = onBackClick,
                title = event.title,
                backgroundColor = MaterialTheme.colorScheme.background,
                trailingContent = {
                    Box {
                        IconButton(onClick = { showMoreMenu = true }) {
                            Icon(
                                painter = painterResource(R.drawable.ic_more_vert),
                                contentDescription = stringResource(R.string.cd_more),
                                tint = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        DropdownMenu(expanded = showMoreMenu, onDismissRequest = { showMoreMenu = false }) {
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.record_detail_edit)) },
                                leadingIcon = {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_edit),
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                },
                                onClick = {
                                    showMoreMenu = false
                                    onEditClick()
                                },
                            )
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = stringResource(R.string.record_detail_delete),
                                        color = MaterialTheme.colorScheme.error,
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        painter = painterResource(R.drawable.ic_delete),
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                    )
                                },
                                onClick = {
                                    showMoreMenu = false
                                    showDeleteDialog = true
                                },
                            )
                        }
                    }
                },
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding =
                    PaddingValues(
                        top = PayLoopSpacing.sectionSpacingMax,
                        bottom = ListBottomPadding,
                    ),
                verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMax),
            ) {
                item {
                    ReceivedEventSummaryCard(
                        categoryLabel = event.categoryLabel,
                        title = event.title,
                        dateText = event.dateText,
                        totalAmount = event.totalAmount,
                        guestCount = event.guestCount,
                        modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin),
                    )
                }
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing)) {
                        ReceivedEventGuestListToolbar(
                            sortOption = sortOption,
                            onSortClick = { showSortSheet = true },
                            onSearchClick = onSearchClick,
                            modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin),
                        )
                        if (sortedRecords.isEmpty()) {
                            Text(
                                text = stringResource(R.string.received_event_detail_guest_list_empty),
                                modifier =
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = PayLoopSpacing.screenMargin),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                        } else {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
                            ) {
                                sortedRecords.forEach { record ->
                                    PayLoopRecordListItem(
                                        name = record.name,
                                        subtitle = record.relationship,
                                        amountText = "₩%,d".format(record.amount),
                                        direction = RecordDirection.RECEIVED,
                                        onClick = { onRecordClick(record) },
                                        modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        FloatingActionButton(
            onClick = onAddRecordClick,
            modifier =
                Modifier
                    .align(Alignment.BottomEnd)
                    .padding(FabMargin),
            containerColor = MaterialTheme.colorScheme.primary,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_add),
                contentDescription = stringResource(R.string.cd_add_record),
            )
        }
    }

    if (showSortSheet) {
        ReceivedGuestSortBottomSheet(
            selectedSort = sortOption,
            onApply = {
                sortOption = it
                showSortSheet = false
            },
            onDismissRequest = { showSortSheet = false },
        )
    }

    if (showDeleteDialog) {
        ReceivedEventDeleteConfirmDialog(
            onDismissRequest = { showDeleteDialog = false },
            onConfirm = {
                showDeleteDialog = false
                onDeleteClick()
            },
        )
    }
}

@Composable
private fun ReceivedEventSummaryCard(
    categoryLabel: String,
    title: String,
    dateText: String,
    totalAmount: Long,
    guestCount: Int,
    modifier: Modifier = Modifier,
) {
    val mutedColor = MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.7f)

    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .background(color = MaterialTheme.colorScheme.inverseSurface, shape = PayLoopShapes.large)
                .padding(PayLoopSpacing.cardPaddingMax),
        verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 2.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.inverseOnSurface,
            )
            ReceivedEventSummaryCategoryChip(label = categoryLabel)
        }
        Column {
            Text(
                text = stringResource(R.string.received_event_detail_total_label),
                style = MaterialTheme.typography.labelMedium,
                color = mutedColor,
            )
            Text(
                text = "%,d원".format(totalAmount),
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.inverseOnSurface,
            )
        }
        HorizontalDivider(color = mutedColor.copy(alpha = 0.2f))
        Row(
            horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMax),
            verticalAlignment = Alignment.Bottom,
        ) {
            ReceivedEventStat(
                label = stringResource(R.string.received_event_detail_date_label),
                value = dateText,
                mutedColor = mutedColor,
            )
            ReceivedEventStat(
                label = stringResource(R.string.received_event_detail_guest_count_label),
                value = stringResource(R.string.received_event_detail_guest_count_format, guestCount),
                mutedColor = mutedColor,
            )
        }
    }
}

@Composable
private fun ReceivedEventSummaryCategoryChip(
    label: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = PayLoopExtraShapes.compactButton,
        color = MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = CategoryChipBackgroundAlpha),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.inverseOnSurface,
            modifier =
                Modifier.padding(
                    horizontal = CategoryChipPaddingHorizontal,
                    vertical = CategoryChipPaddingVertical,
                ),
        )
    }
}

@Composable
private fun ReceivedEventStat(
    label: String,
    value: String,
    mutedColor: Color,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = mutedColor,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.inverseOnSurface,
        )
    }
}

@Composable
private fun ReceivedEventGuestListToolbar(
    sortOption: ReceivedGuestSortOption,
    onSortClick: () -> Unit,
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.clickable(onClick = onSortClick),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = stringResource(sortOption.labelRes),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Icon(
                painter = painterResource(R.drawable.ic_chevron_down),
                contentDescription = null,
                modifier = Modifier.size(SearchFieldIconSize),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        IconButton(onClick = onSearchClick) {
            Icon(
                painter = painterResource(R.drawable.ic_search),
                contentDescription = stringResource(R.string.received_event_detail_search_placeholder),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedEventDetailScreenPreview() {
    PayLoopTheme {
        ReceivedEventDetailScreen(
            event = sampleReceivedEvents().first(),
            onBackClick = {},
            onAddRecordClick = {},
            onRecordClick = {},
            onSearchClick = {},
            onEditClick = {},
            onDeleteClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedEventDetailScreenEmptyPreview() {
    PayLoopTheme {
        ReceivedEventDetailScreen(
            event = sampleReceivedEvents()[1],
            onBackClick = {},
            onAddRecordClick = {},
            onRecordClick = {},
            onSearchClick = {},
            onEditClick = {},
            onDeleteClick = {},
        )
    }
}
