package com.hunnit.payloop.presentation.received.search

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicTextField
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.presentation.common.component.PayLoopRecordListItem
import com.hunnit.payloop.presentation.received.ReceivedEventRecordUiModel
import com.hunnit.payloop.presentation.received.sampleReceivedEvents

private val SearchFieldIconSize = 16.dp
private val SearchFieldPaddingHorizontal = 16.dp
private val SearchFieldPaddingVertical = 11.dp

@Composable
fun ReceivedGuestSearchRoute(
    records: List<ReceivedEventRecordUiModel>,
    onBackClick: () -> Unit,
    onRecordClick: (ReceivedEventRecordUiModel) -> Unit,
) {
    var query by remember { mutableStateOf("") }
    val results =
        remember(query, records) {
            if (query.isBlank()) {
                emptyList()
            } else {
                records.filter { it.name.contains(query, ignoreCase = true) }
            }
        }

    ReceivedGuestSearchScreen(
        query = query,
        onQueryChange = { query = it },
        results = results,
        onBackClick = onBackClick,
        onRecordClick = onRecordClick,
    )
}

@Composable
fun ReceivedGuestSearchScreen(
    query: String,
    onQueryChange: (String) -> Unit,
    results: List<ReceivedEventRecordUiModel>,
    onBackClick: () -> Unit,
    onRecordClick: (ReceivedEventRecordUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surfaceContainerLow),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(horizontal = PayLoopSpacing.screenMarginModal, vertical = PayLoopSpacing.itemSpacing),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_back),
                    contentDescription = stringResource(R.string.cd_back),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            }
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = PayLoopExtraShapes.pill,
                color = MaterialTheme.colorScheme.outlineVariant,
            ) {
                Row(
                    modifier =
                        Modifier.padding(
                            horizontal = SearchFieldPaddingHorizontal,
                            vertical = SearchFieldPaddingVertical,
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
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                        Text(
                            text = stringResource(R.string.received_event_detail_search_placeholder),
                            modifier = Modifier.alpha(if (query.isEmpty()) 1f else 0f),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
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
        if (query.isNotBlank()) {
            Column(modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin)) {
                Text(
                    text = stringResource(R.string.received_guest_search_result_count, results.size),
                    modifier = Modifier.padding(start = 4.dp, top = 4.dp, bottom = PayLoopSpacing.itemSpacing),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (results.isEmpty()) {
                    Text(
                        text = stringResource(R.string.received_event_detail_guest_list_empty),
                        modifier = Modifier.fillMaxWidth().padding(top = PayLoopSpacing.sectionSpacingMin),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
                        contentPadding = PaddingValues(bottom = PayLoopSpacing.sectionSpacingMax),
                    ) {
                        items(results, key = { it.id }) { record ->
                            PayLoopRecordListItem(
                                name = record.name,
                                subtitle = record.relationship,
                                amountText = "₩%,d".format(record.amount),
                                direction = RecordDirection.RECEIVED,
                                onClick = { onRecordClick(record) },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedGuestSearchScreenPreview() {
    PayLoopTheme {
        ReceivedGuestSearchScreen(
            query = "박",
            onQueryChange = {},
            results = sampleReceivedEvents().first().records.filter { it.name.contains("박") },
            onBackClick = {},
            onRecordClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedGuestSearchScreenEmptyPreview() {
    PayLoopTheme {
        ReceivedGuestSearchScreen(
            query = "",
            onQueryChange = {},
            results = emptyList(),
            onBackClick = {},
            onRecordClick = {},
        )
    }
}
