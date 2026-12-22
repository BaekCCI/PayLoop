package com.hunnit.payloop.presentation.common.persondetail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.domain.model.RecordDirection

private val RecordDirectionIconSize = 16.dp
private val PersonNameRelationshipSpacing = 6.dp
private val PersonEditIconButtonSize = 28.dp

@Composable
fun PersonDetailRoute(
    person: PersonDetailUiModel,
    onBackClick: () -> Unit,
) {
    var showEditScreen by remember { mutableStateOf(false) }
    var selectedRecord by remember { mutableStateOf<PersonRecordUiModel?>(null) }
    val recordDetail = selectedRecord

    if (showEditScreen) {
        PersonEditRoute(
            person = person,
            onCloseClick = { showEditScreen = false },
            onSaveClick = { showEditScreen = false },
            onDeleteClick = {},
        )
    } else if (recordDetail != null) {
        RecordDetailRoute(
            record = person.toRecordDetailUiModel(recordDetail),
            onBackClick = { selectedRecord = null },
            onEditClick = {},
            onDeleteClick = { selectedRecord = null },
            showPersonSummary = false,
        )
    } else {
        PersonDetailScreen(
            person = person,
            onBackClick = onBackClick,
            onEditClick = { showEditScreen = true },
            onRecordClick = { selectedRecord = it },
        )
    }
}

@Composable
fun PersonDetailScreen(
    person: PersonDetailUiModel,
    onBackClick: () -> Unit,
    onEditClick: () -> Unit,
    onRecordClick: (PersonRecordUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    var selectedFilter by remember { mutableStateOf(PersonHistoryFilter.ALL) }
    var showFilterSheet by remember { mutableStateOf(false) }
    val filteredRecords = person.records.filter { selectedFilter.matches(it.direction) }

    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surfaceContainerLow),
    ) {
        PersonDetailTopAppBar(onBackClick = onBackClick)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMax),
            contentPadding = PaddingValues(bottom = PayLoopSpacing.sectionSpacingMax),
        ) {
            item {
                PersonSummarySection(
                    person = person,
                    onEditClick = onEditClick,
                    modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin),
                )
            }
            item {
                PersonHistoryFilterButton(
                    selectedFilter = selectedFilter,
                    onClick = { showFilterSheet = true },
                    modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin),
                )
            }
            item {
                PersonHistoryList(records = filteredRecords, onRecordClick = onRecordClick)
            }
        }
    }

    if (showFilterSheet) {
        PersonHistoryFilterBottomSheet(
            selectedFilter = selectedFilter,
            onSelect = {
                selectedFilter = it
                showFilterSheet = false
            },
            onDismissRequest = { showFilterSheet = false },
        )
    }
}

@Composable
private fun PersonHistoryFilterButton(
    selectedFilter: PersonHistoryFilter,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = stringResource(selectedFilter.labelRes),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Icon(
            painter = painterResource(R.drawable.ic_chevron_down),
            contentDescription = null,
            modifier = Modifier.size(RecordDirectionIconSize),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun PersonDetailTopAppBar(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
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
    }
}

@Composable
private fun PersonSummarySection(
    person: PersonDetailUiModel,
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMin),
    ) {
        Column(
            modifier = Modifier.padding(vertical = PayLoopSpacing.cardPaddingMin),
            verticalArrangement = Arrangement.spacedBy(PersonNameRelationshipSpacing),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = person.name,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                IconButton(
                    onClick = onEditClick,
                    modifier = Modifier.size(PersonEditIconButtonSize),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_edit),
                        contentDescription = stringResource(R.string.cd_edit),
                        modifier = Modifier.size(RecordDirectionIconSize),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Text(
                text = person.relationship,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing)) {
            PersonSummaryStat(
                label = stringResource(R.string.person_detail_received_total_label),
                amountText = person.receivedTotalText,
                iconRes = R.drawable.ic_arrow_down,
                containerColor = PayLoopTheme.extendedColors.incomeContainer,
                contentColor = PayLoopTheme.extendedColors.income,
                modifier = Modifier.weight(1f),
            )
            PersonSummaryStat(
                label = stringResource(R.string.person_detail_sent_total_label),
                amountText = person.sentTotalText,
                iconRes = R.drawable.ic_arrow_up,
                containerColor = PayLoopTheme.extendedColors.expenseContainer,
                contentColor = PayLoopTheme.extendedColors.expense,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun PersonHistoryList(
    records: List<PersonRecordUiModel>,
    onRecordClick: (PersonRecordUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        records.forEachIndexed { index, record ->
            PersonRecordRow(record = record, onClick = { onRecordClick(record) })
            if (index != records.lastIndex) {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin),
                    color = MaterialTheme.colorScheme.outline,
                )
            }
        }
    }
}

@Composable
private fun PersonRecordRow(
    record: PersonRecordUiModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(horizontal = PayLoopSpacing.screenMargin, vertical = PayLoopSpacing.cardPaddingMin),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column {
            Text(
                text = record.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = record.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            val directionColor =
                when (record.direction) {
                    RecordDirection.RECEIVED -> PayLoopTheme.extendedColors.income
                    RecordDirection.SENT -> PayLoopTheme.extendedColors.expense
                }
            Text(
                text = record.amountText,
                modifier = Modifier.padding(end = 4.dp),
                style = MaterialTheme.typography.titleMedium,
                color = directionColor,
            )
            Icon(
                painter =
                    painterResource(
                        when (record.direction) {
                            RecordDirection.RECEIVED -> R.drawable.ic_arrow_down
                            RecordDirection.SENT -> R.drawable.ic_arrow_up
                        },
                    ),
                contentDescription = null,
                modifier = Modifier.size(RecordDirectionIconSize),
                tint = directionColor,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PersonDetailScreenPreview() {
    PayLoopTheme {
        PersonDetailScreen(
            person = samplePersonDetail(),
            onBackClick = {},
            onEditClick = {},
            onRecordClick = {},
        )
    }
}
