package com.hunnit.payloop.presentation.all.persondetail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.presentation.all.RecordDirection

private val DirectionIconSize = 16.dp
private val PersonNameRelationshipSpacing = 6.dp
private val SummaryStatHorizontalPadding = 14.dp
private val SummaryStatVerticalPadding = 12.dp
private val RecordDetailMemoLabelSpacing = 8.dp
private val RecordDetailSectionDividerHeight = 8.dp

@Composable
fun RecordDetailRoute(
    record: RecordDetailUiModel,
    onBackClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    showPersonSummary: Boolean = true,
) {
    RecordDetailScreen(
        record = record,
        onBackClick = onBackClick,
        onEditClick = onEditClick,
        onDeleteClick = onDeleteClick,
        onPersonSummaryClick = onBackClick,
        showPersonSummary = showPersonSummary,
    )
}

@Composable
fun RecordDetailScreen(
    record: RecordDetailUiModel,
    onBackClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onPersonSummaryClick: () -> Unit,
    modifier: Modifier = Modifier,
    showPersonSummary: Boolean = true,
) {
    Column(modifier = modifier.fillMaxSize()) {
        RecordDetailTopAppBar(
            direction = record.direction,
            onBackClick = onBackClick,
            onEditClick = onEditClick,
            onDeleteClick = onDeleteClick,
        )
        Column(
            modifier =
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .verticalScroll(rememberScrollState()),
        ) {
            Column(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .padding(horizontal = PayLoopSpacing.screenMargin)
                        .padding(bottom = PayLoopSpacing.sectionSpacingMax),
                verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMax),
            ) {
                RecordDetailPersonHeader(
                    name = record.personName,
                    relationship = record.personRelationship,
                )
                RecordDetailFields(record = record)
            }
            Spacer(modifier = Modifier.height(RecordDetailSectionDividerHeight))
            if (showPersonSummary) {
                Column(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceContainerLow)
                            .padding(horizontal = PayLoopSpacing.screenMargin)
                            .padding(vertical = PayLoopSpacing.sectionSpacingMax),
                ) {
                    RecordDetailPersonSummaryCard(record = record, onClick = onPersonSummaryClick)
                }
            }
        }
    }
}

@Composable
private fun RecordDetailTopAppBar(
    direction: RecordDirection,
    onBackClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showMenu by remember { mutableStateOf(false) }

    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceContainerLow)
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
            text =
                stringResource(
                    if (direction == RecordDirection.RECEIVED) {
                        R.string.record_detail_title_received
                    } else {
                        R.string.record_detail_title_sent
                    },
                ),
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Box {
            IconButton(onClick = { showMenu = true }) {
                Icon(
                    painter = painterResource(R.drawable.ic_more_vert),
                    contentDescription = stringResource(R.string.cd_more),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            }
            DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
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
                        showMenu = false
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
                        showMenu = false
                        onDeleteClick()
                    },
                )
            }
        }
    }
}

@Composable
private fun RecordDetailPersonHeader(
    name: String,
    relationship: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(PersonNameRelationshipSpacing),
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = relationship,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun RecordDetailFields(
    record: RecordDetailUiModel,
    modifier: Modifier = Modifier,
) {
    val directionColor =
        when (record.direction) {
            RecordDirection.RECEIVED -> PayLoopTheme.extendedColors.income
            RecordDirection.SENT -> PayLoopTheme.extendedColors.expense
        }
    val amountLabelRes =
        when (record.direction) {
            RecordDirection.RECEIVED -> R.string.record_detail_amount_label_received
            RecordDirection.SENT -> R.string.record_detail_amount_label_sent
        }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMin),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = stringResource(amountLabelRes),
                style = MaterialTheme.typography.labelLarge,
                color = directionColor,
            )
            Text(
                text = record.amountText,
                style = MaterialTheme.typography.displaySmall,
                color = directionColor,
            )
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        RecordDetailFieldRow(label = stringResource(R.string.record_detail_date_label)) {
            Text(
                text = record.dateText,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        RecordDetailFieldRow(label = stringResource(R.string.record_detail_event_label)) {
            Surface(
                shape = PayLoopExtraShapes.compactButton,
                color = MaterialTheme.colorScheme.surfaceContainerHighest,
            ) {
                Text(
                    text = record.eventLabel,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier =
                        Modifier.padding(
                            horizontal = PayLoopSpacing.compactButtonPaddingHorizontal,
                            vertical = PayLoopSpacing.compactButtonPaddingVertical,
                        ),
                )
            }
        }
        RecordDetailMemoSection(memo = record.memo)
    }
}

@Composable
private fun RecordDetailMemoSection(
    memo: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(RecordDetailMemoLabelSpacing),
    ) {
        Text(
            text = stringResource(R.string.record_detail_memo_label),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.surfaceContainerHighest,
                        shape = PayLoopShapes.small,
                    ).padding(
                        horizontal = PayLoopSpacing.inputFieldPaddingHorizontal,
                        vertical = PayLoopSpacing.inputFieldPaddingVertical,
                    ),
        ) {
            Text(
                text = memo.ifBlank { stringResource(R.string.record_detail_memo_empty) },
                style = MaterialTheme.typography.bodyLarge,
                color =
                    if (memo.isBlank()) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
            )
        }
    }
}

@Composable
private fun RecordDetailFieldRow(
    label: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        content()
    }
}

@Composable
private fun RecordDetailPersonSummaryCard(
    record: RecordDetailUiModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .clickable(onClick = onClick),
        verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMin),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.record_detail_person_summary_title, record.personName),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Icon(
                painter = painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                modifier = Modifier.size(DirectionIconSize),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing)) {
            SummaryStatBox(
                label = stringResource(R.string.person_detail_received_total_label),
                amountText = record.personReceivedTotalText,
                iconRes = R.drawable.ic_arrow_down,
                containerColor = PayLoopTheme.extendedColors.incomeContainer,
                contentColor = PayLoopTheme.extendedColors.income,
                modifier = Modifier.weight(1f),
            )
            SummaryStatBox(
                label = stringResource(R.string.person_detail_sent_total_label),
                amountText = record.personSentTotalText,
                iconRes = R.drawable.ic_arrow_up,
                containerColor = PayLoopTheme.extendedColors.expenseContainer,
                contentColor = PayLoopTheme.extendedColors.expense,
                modifier = Modifier.weight(1f),
            )
        }
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.surfaceContainerHighest,
                        shape = PayLoopShapes.small,
                    ).padding(
                        horizontal = SummaryStatHorizontalPadding,
                        vertical = SummaryStatVerticalPadding,
                    ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.record_detail_total_count, record.personRecordCount),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun SummaryStatBox(
    label: String,
    amountText: String,
    iconRes: Int,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .background(color = containerColor, shape = MaterialTheme.shapes.medium)
                .padding(horizontal = SummaryStatHorizontalPadding, vertical = SummaryStatVerticalPadding),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = null,
                modifier = Modifier.size(DirectionIconSize),
                tint = contentColor,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = contentColor,
                fontWeight = FontWeight.Bold,
            )
        }
        Text(
            text = amountText,
            style = MaterialTheme.typography.titleLarge,
            color = contentColor,
        )
    }
}

private fun sampleRecordDetail() =
    RecordDetailUiModel(
        recordId = "1",
        personName = "박지훈",
        personRelationship = "대학 동기",
        direction = RecordDirection.RECEIVED,
        amountText = "₩100,000",
        dateText = "2026.11.08",
        eventLabel = "민준 결혼식",
        memo = "축하 전달 완료, 식사 같이 함. 다음에 또 보기로 약속함. 오랜만에 만나서 좋았고 다음 모임도 기대된다는 이야기를 나눔.",
        personReceivedTotalText = "₩350,000",
        personSentTotalText = "₩100,000",
        personRecordCount = 3,
    )

@Preview(showBackground = true)
@Composable
private fun RecordDetailScreenPreview() {
    PayLoopTheme {
        RecordDetailScreen(
            record = sampleRecordDetail(),
            onBackClick = {},
            onEditClick = {},
            onDeleteClick = {},
            onPersonSummaryClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RecordDetailScreenSentPreview() {
    PayLoopTheme {
        RecordDetailScreen(
            record = sampleRecordDetail().copy(direction = RecordDirection.SENT, memo = ""),
            onBackClick = {},
            onEditClick = {},
            onDeleteClick = {},
            onPersonSummaryClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun RecordDetailScreenWithoutPersonSummaryPreview() {
    PayLoopTheme {
        RecordDetailScreen(
            record = sampleRecordDetail(),
            onBackClick = {},
            onEditClick = {},
            onDeleteClick = {},
            onPersonSummaryClick = {},
            showPersonSummary = false,
        )
    }
}
