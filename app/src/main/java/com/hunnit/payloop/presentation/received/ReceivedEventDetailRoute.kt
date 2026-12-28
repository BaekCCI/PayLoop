package com.hunnit.payloop.presentation.received

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.BasicTextField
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.presentation.common.component.PayLoopRecordListItem

private val TopAppBarTrailingSpacerSize = 48.dp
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
) {
    ReceivedEventDetailScreen(
        event = event,
        onBackClick = onBackClick,
        onAddRecordClick = onAddRecordClick,
        onRecordClick = onRecordClick,
    )
}

@Composable
fun ReceivedEventDetailScreen(
    event: ReceivedEventUiModel,
    onBackClick: () -> Unit,
    onAddRecordClick: () -> Unit,
    onRecordClick: (ReceivedEventRecordUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    var query by remember { mutableStateOf("") }
    var isSearchVisible by remember { mutableStateOf(false) }
    var sortOption by remember { mutableStateOf(ReceivedGuestSortOption.DEFAULT) }
    var showSortSheet by remember { mutableStateOf(false) }
    val filteredRecords =
        remember(query, event.records, sortOption) {
            val matched =
                if (query.isBlank()) {
                    event.records
                } else {
                    event.records.filter { it.name.contains(query, ignoreCase = true) }
                }
            matched.sortedByGuestOption(sortOption)
        }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
        ) {
            ReceivedEventDetailTopAppBar(title = event.title, onBackClick = onBackClick)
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
                        averageAmount = event.averageAmount,
                        modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin),
                    )
                }
                item {
                    Column(
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .padding(horizontal = PayLoopSpacing.screenMargin),
                        verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
                    ) {
                        Text(
                            text = stringResource(R.string.received_event_detail_guest_list_title),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        ReceivedEventGuestListToolbar(
                            sortOption = sortOption,
                            onSortClick = { showSortSheet = true },
                            onSearchClick = { isSearchVisible = !isSearchVisible },
                        )
                        if (isSearchVisible) {
                            ReceivedEventSearchField(query = query, onQueryChange = { query = it })
                        }
                    }
                }
                item {
                    if (filteredRecords.isEmpty()) {
                        Text(
                            text = stringResource(R.string.received_event_detail_guest_list_empty),
                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = PayLoopSpacing.screenMargin)
                                    .padding(top = PayLoopSpacing.sectionSpacingMin),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    } else {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
                        ) {
                            filteredRecords.forEach { record ->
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
}

@Composable
private fun ReceivedEventDetailTopAppBar(
    title: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .windowInsetsPadding(WindowInsets.statusBars)
                .height(PayLoopSpacing.topAppBarHeight)
                .padding(horizontal = PayLoopSpacing.screenMarginModal),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                painter = painterResource(R.drawable.ic_arrow_back),
                contentDescription = stringResource(R.string.cd_back),
                tint = MaterialTheme.colorScheme.onSurface,
            )
        }
        Text(
            text = title,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Box(modifier = Modifier.size(TopAppBarTrailingSpacerSize))
    }
}

@Composable
private fun ReceivedEventSummaryCard(
    categoryLabel: String,
    title: String,
    dateText: String,
    totalAmount: Long,
    guestCount: Int,
    averageAmount: Long,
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
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.inverseOnSurface,
                )
                Text(
                    text = dateText,
                    style = MaterialTheme.typography.bodySmall,
                    color = mutedColor,
                )
            }
            ReceivedEventSummaryCategoryChip(label = categoryLabel)
        }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = stringResource(R.string.received_event_detail_total_label),
                style = MaterialTheme.typography.labelLarge,
                color = mutedColor,
            )
            Text(
                text = "₩%,d".format(totalAmount),
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.inverseOnSurface,
            )
        }
        HorizontalDivider(color = mutedColor.copy(alpha = 0.2f))
        Row(horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMax)) {
            ReceivedEventStat(
                label = stringResource(R.string.received_event_detail_guest_count_label),
                value = stringResource(R.string.received_event_detail_guest_count_format, guestCount),
                mutedColor = mutedColor,
            )
            ReceivedEventStat(
                label = stringResource(R.string.received_event_detail_average_label),
                value = "₩%,d".format(averageAmount),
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
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = mutedColor)
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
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
                painter = painterResource(R.drawable.ic_arrow_down),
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

@Composable
private fun ReceivedEventSearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = PayLoopExtraShapes.pill,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.outline),
    ) {
        Row(
            modifier =
                Modifier.padding(
                    horizontal = PayLoopSpacing.inputFieldPaddingHorizontal,
                    vertical = PayLoopSpacing.inputFieldPaddingVertical,
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_search),
                contentDescription = null,
                modifier = Modifier.size(SearchFieldIconSize),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Box(modifier = Modifier.weight(1f)) {
                if (query.isEmpty()) {
                    Text(
                        text = stringResource(R.string.received_event_detail_search_placeholder),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    textStyle =
                        TextStyle(
                            fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                            color = MaterialTheme.colorScheme.onSurface,
                        ),
                    singleLine = true,
                )
            }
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
        )
    }
}
