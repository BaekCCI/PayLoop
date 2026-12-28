package com.hunnit.payloop.presentation.received

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

private val HeaderPaddingTop = 8.dp
private val HeaderPaddingBottom = 14.dp
private val FabMargin = 16.dp
private val CategoryTagPaddingHorizontal = 12.dp
private val CategoryTagPaddingVertical = 2.dp

@Composable
fun ReceivedHistoryRoute(
    events: List<ReceivedEventListItemUiModel>,
    onAddClick: () -> Unit,
    onEventClick: (ReceivedEventListItemUiModel) -> Unit,
) {
    ReceivedHistoryScreen(
        events = events,
        onAddClick = onAddClick,
        onEventClick = onEventClick,
    )
}

@Composable
fun ReceivedHistoryScreen(
    events: List<ReceivedEventListItemUiModel>,
    onAddClick: () -> Unit,
    onEventClick: (ReceivedEventListItemUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.statusBars),
        ) {
            Text(
                text = stringResource(R.string.received_history_title),
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = PayLoopSpacing.screenMargin)
                        .padding(top = HeaderPaddingTop, bottom = HeaderPaddingBottom),
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onSurface,
            )
            if (events.isEmpty()) {
                ReceivedHistoryEmptyMessage(modifier = Modifier.weight(1f).fillMaxWidth())
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier =
                        Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(horizontal = PayLoopSpacing.screenMargin),
                    horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
                    verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
                    contentPadding = PaddingValues(bottom = PayLoopSpacing.sectionSpacingMax),
                ) {
                    items(events, key = { it.id }) { event ->
                        ReceivedEventCard(event = event, onClick = { onEventClick(event) })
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
                contentDescription = stringResource(R.string.cd_add_event),
            )
        }
    }
}

@Composable
private fun ReceivedEventCard(
    event: ReceivedEventListItemUiModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.outline),
    ) {
        Column(
            modifier =
                Modifier.padding(
                    horizontal = PayLoopSpacing.cardPaddingMax,
                    vertical = PayLoopSpacing.cardPaddingMin,
                ),
            verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
        ) {
            ReceivedEventCategoryTag(label = event.categoryLabel)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = event.title,
                    modifier = Modifier.padding(vertical = 4.dp),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Text(
                    text = stringResource(R.string.received_history_total_amount_format, event.totalAmount),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = stringResource(R.string.received_history_guest_count_format, event.guestCount),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun ReceivedEventCategoryTag(
    label: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = PayLoopExtraShapes.compactButton,
        color = PayLoopTheme.extendedColors.incomeContainer,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = PayLoopTheme.extendedColors.income,
            modifier =
                Modifier.padding(
                    horizontal = CategoryTagPaddingHorizontal,
                    vertical = CategoryTagPaddingVertical,
                ),
        )
    }
}

@Composable
private fun ReceivedHistoryEmptyMessage(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Text(
            text = stringResource(R.string.received_history_empty),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

internal fun sampleReceivedEvents() =
    listOf(
        ReceivedEventUiModel(
            id = "1",
            categoryLabel = "결혼식",
            title = "민준 결혼식",
            dateText = "2026.11.08",
            records =
                listOf(
                    ReceivedEventRecordUiModel(id = "1-1", name = "박지훈", relationship = "대학 동기", amount = 100_000_000),
                    ReceivedEventRecordUiModel(id = "1-2", name = "이서연", relationship = "회사 동료", amount = 50_000),
                    ReceivedEventRecordUiModel(id = "1-3", name = "최민호 · 수진", relationship = "고모 가족", amount = 200_000),
                    ReceivedEventRecordUiModel(id = "1-4", name = "김하은", relationship = "사촌", amount = 100_000),
                    ReceivedEventRecordUiModel(id = "1-5", name = "정우성", relationship = "고등학교 동창", amount = 50_000),
                    ReceivedEventRecordUiModel(id = "1-6", name = "한지민", relationship = "대학 동기", amount = 100_000),
                    ReceivedEventRecordUiModel(id = "1-7", name = "오세훈", relationship = "회사 동료", amount = 50_000),
                    ReceivedEventRecordUiModel(id = "1-8", name = "강민재 · 서연", relationship = "이모 가족", amount = 150_000),
                    ReceivedEventRecordUiModel(id = "1-9", name = "윤아름", relationship = "회사 후배", amount = 50_000),
                    ReceivedEventRecordUiModel(id = "1-10", name = "장도윤", relationship = "친구", amount = 100_000),
                    ReceivedEventRecordUiModel(id = "1-11", name = "신예은", relationship = "동호회", amount = 50_000),
                    ReceivedEventRecordUiModel(id = "1-12", name = "임현우", relationship = "고등학교 동창", amount = 100_000),
                    ReceivedEventRecordUiModel(id = "1-13", name = "배수지", relationship = "사촌", amount = 100_000),
                    ReceivedEventRecordUiModel(id = "1-14", name = "최동훈", relationship = "회사 동료", amount = 50_000),
                    ReceivedEventRecordUiModel(id = "1-15", name = "홍지수", relationship = "친구", amount = 100_000),
                ),
        ),
        ReceivedEventUiModel(
            id = "2",
            categoryLabel = "칠순",
            title = "아버지 칠순잔치",
            dateText = "2026.09.20",
        ),
        ReceivedEventUiModel(
            id = "3",
            categoryLabel = "돌잔치",
            title = "현우 돌잔치",
            dateText = "2026.08.02",
        ),
    )

@Preview(showBackground = true)
@Composable
private fun ReceivedHistoryScreenPreview() {
    PayLoopTheme {
        ReceivedHistoryScreen(
            events = sampleReceivedEvents().map { it.toListItemUiModel() },
            onAddClick = {},
            onEventClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedHistoryScreenEmptyPreview() {
    PayLoopTheme {
        ReceivedHistoryScreen(events = emptyList(), onAddClick = {}, onEventClick = {})
    }
}
