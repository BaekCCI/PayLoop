package com.hunnit.payloop.presentation.sent

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.presentation.common.component.PayLoopRecordListItem

private val HeaderPaddingTop = 8.dp
private val HeaderPaddingBottom = 14.dp
private val SearchFieldPaddingHorizontal = 18.dp
private val SearchFieldPaddingVertical = 11.dp
private val SearchFieldIconSize = 16.dp
private val FabMargin = 16.dp

@Composable
fun SentHistoryRoute() {
    var query by remember { mutableStateOf("") }
    var records by remember { mutableStateOf(sampleSentRecords()) }
    var showAddRecord by remember { mutableStateOf(false) }

    if (showAddRecord) {
        SentAddRecordRoute(
            onCloseClick = { showAddRecord = false },
            onSaveClick = { newRecord ->
                records = listOf(newRecord) + records
                showAddRecord = false
            },
        )
    } else {
        SentHistoryScreen(
            query = query,
            onQueryChange = { query = it },
            records = records,
            onAddClick = { showAddRecord = true },
        )
    }
}

@Composable
fun SentHistoryScreen(
    query: String,
    onQueryChange: (String) -> Unit,
    records: List<SentRecordUiModel>,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val filteredRecords =
        remember(query, records) {
            if (query.isBlank()) {
                records
            } else {
                records.filter { it.name.contains(query, ignoreCase = true) }
            }
        }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.statusBars),
        ) {
            Text(
                text = stringResource(R.string.sent_history_title),
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = PayLoopSpacing.screenMargin)
                        .padding(top = HeaderPaddingTop, bottom = HeaderPaddingBottom),
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            SentSearchField(
                query = query,
                onQueryChange = onQueryChange,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = PayLoopSpacing.screenMargin)
                        .padding(bottom = HeaderPaddingBottom),
            )
            if (filteredRecords.isEmpty()) {
                SentHistoryEmptyMessage(
                    hasQuery = query.isNotBlank(),
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                )
            } else {
                LazyColumn(
                    modifier =
                        Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(horizontal = PayLoopSpacing.screenMargin),
                    verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
                    contentPadding = PaddingValues(bottom = PayLoopSpacing.sectionSpacingMax),
                ) {
                    items(filteredRecords, key = { it.id }) { record ->
                        PayLoopRecordListItem(
                            name = record.name,
                            subtitle = record.subtitle,
                            amountText = record.amountText,
                            direction = RecordDirection.SENT,
                            onClick = {},
                        )
                    }
                }
            }
        }
        FloatingActionButton(
            onClick = onAddClick,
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
}

@Composable
private fun SentSearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = PayLoopExtraShapes.pill,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.outline),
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
            Box(modifier = Modifier.weight(1f)) {
                if (query.isEmpty()) {
                    Text(
                        text = stringResource(R.string.sent_history_search_placeholder),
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

@Composable
private fun SentHistoryEmptyMessage(
    hasQuery: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Text(
            text =
                stringResource(
                    if (hasQuery) R.string.sent_history_search_empty else R.string.sent_history_empty,
                ),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

private fun sampleSentRecords() =
    listOf(
        SentRecordUiModel(id = "1", name = "정하율", subtitle = "결혼식 · 2026.12.14", amountText = "₩100,000"),
        SentRecordUiModel(id = "2", name = "윤서아", subtitle = "돌잔치 · 2026.11.30", amountText = "₩50,000"),
        SentRecordUiModel(id = "3", name = "강태민", subtitle = "장례식 · 2026.10.22", amountText = "₩50,000"),
        SentRecordUiModel(id = "4", name = "오지민", subtitle = "칠순잔치 · 2026.09.05", amountText = "₩150,000"),
    )

@Preview(showBackground = true)
@Composable
private fun SentHistoryScreenPreview() {
    PayLoopTheme {
        SentHistoryScreen(
            query = "",
            onQueryChange = {},
            records = sampleSentRecords(),
            onAddClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SentHistoryScreenEmptyPreview() {
    PayLoopTheme {
        SentHistoryScreen(
            query = "",
            onQueryChange = {},
            records = emptyList(),
            onAddClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SentHistoryScreenSearchEmptyPreview() {
    PayLoopTheme {
        SentHistoryScreen(
            query = "존재하지 않는 이름",
            onQueryChange = {},
            records = sampleSentRecords(),
            onAddClick = {},
        )
    }
}
