package com.hunnit.payloop.presentation.all

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavBackStack
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.component.PayLoopSegmentedControl
import com.hunnit.payloop.core.designsystem.component.PayLoopTopAppBar
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.navigation.PayLoopKey
import com.hunnit.payloop.presentation.all.filter.AllFilterBottomSheet
import com.hunnit.payloop.presentation.all.filter.AllFilterCategory
import com.hunnit.payloop.presentation.all.filter.AllFilterChip
import com.hunnit.payloop.presentation.all.sort.AllSortBottomSheet
import com.hunnit.payloop.presentation.all.sort.AllSortOption
import com.hunnit.payloop.presentation.common.component.PayLoopRecordListItem

private val FabMargin = 16.dp
private val ListTopFadeHeight = 24.dp

// TODO: 실제 기록 중 가장 큰 금액으로 교체
private const val ALL_FILTER_AMOUNT_RANGE_MAX_PLACEHOLDER = 1_000_000L

@Composable
fun AllRoute(backStack: NavBackStack<PayLoopKey>) {
    AllScreen(
        records = sampleAllRecords(),
        people = sampleAllPeople(),
        onSearchClick = { backStack.add(PayLoopKey.AllSearch) },
        onPersonClick = { backStack.add(PayLoopKey.PersonDetail(it.toPersonDetailUiModel())) },
        onRecordClick = {
            backStack.add(PayLoopKey.RecordDetail(it.toRecordDetailUiModel(), showPersonSummary = false))
        },
    )
}

@Composable
fun AllScreen(
    records: List<AllRecordUiModel>,
    people: List<AllPersonUiModel>,
    onSearchClick: () -> Unit,
    onPersonClick: (AllPersonUiModel) -> Unit,
    onRecordClick: (AllRecordUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    var selectedSegment by remember { mutableStateOf(AllSegment.ALL_RECORDS) }
    var selectedSort by remember { mutableStateOf(AllSortOption.LATEST) }
    var showSortSheet by remember { mutableStateOf(false) }
    var selectedCategories by remember { mutableStateOf(emptySet<AllFilterCategory>()) }
    var selectedDirection by remember { mutableStateOf<RecordDirection?>(null) }
    var selectedMinAmount by remember { mutableStateOf<Long?>(null) }
    var selectedMaxAmount by remember { mutableStateOf<Long?>(null) }
    var showFilterSheet by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxWidth(),
            ) {
                PayLoopTopAppBar(
                    title = stringResource(R.string.app_name),
                    onSearchClick = onSearchClick,
                    backgroundColor = MaterialTheme.colorScheme.background,
                )
                PayLoopSegmentedControl(
                    segments = AllSegment.entries.map { stringResource(it.labelRes) },
                    selectedIndex = selectedSegment.ordinal,
                    onSegmentSelected = { selectedSegment = AllSegment.entries[it] },
                    modifier =
                        Modifier.padding(
                            horizontal = PayLoopSpacing.screenMargin,
                            vertical = PayLoopSpacing.itemSpacing,
                        ),
                )
            }
            Box(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = PayLoopSpacing.screenMargin),
            ) {
                if (selectedSegment == AllSegment.ALL_RECORDS) {
                    AllRecordsList(
                        records = records,
                        selectedSort = selectedSort,
                        onSortClick = { showSortSheet = true },
                        onFilterClick = { showFilterSheet = true },
                        onRecordClick = onRecordClick,
                    )
                } else {
                    AllPeopleList(
                        people = people,
                        selectedSort = selectedSort,
                        onSortClick = { showSortSheet = true },
                        onFilterClick = { showFilterSheet = true },
                        onPersonClick = onPersonClick,
                    )
                }
                Box(
                    modifier =
                        Modifier
                            .align(Alignment.TopCenter)
                            .fillMaxWidth()
                            .height(ListTopFadeHeight)
                            .background(
                                Brush.verticalGradient(
                                    colors =
                                        listOf(
                                            MaterialTheme.colorScheme.surface,
                                            MaterialTheme.colorScheme.surface.copy(alpha = 0f),
                                        ),
                                ),
                            ),
                )
            }
        }
        FloatingActionButton(
            onClick = {},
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
        AllSortBottomSheet(
            selectedSort = selectedSort,
            onApply = { newSort ->
                selectedSort = newSort
                showSortSheet = false
            },
            onDismissRequest = { showSortSheet = false },
        )
    }

    if (showFilterSheet) {
        AllFilterBottomSheet(
            selectedCategories = selectedCategories,
            selectedDirection = selectedDirection,
            selectedMinAmount = selectedMinAmount,
            selectedMaxAmount = selectedMaxAmount,
            amountRangeMax = ALL_FILTER_AMOUNT_RANGE_MAX_PLACEHOLDER,
            onApply = { categories, direction, minAmount, maxAmount ->
                selectedCategories = categories
                selectedDirection = direction
                selectedMinAmount = minAmount
                selectedMaxAmount = maxAmount
                showFilterSheet = false
            },
            onDismissRequest = { showFilterSheet = false },
        )
    }
}

@Composable
private fun AllRecordsList(
    records: List<AllRecordUiModel>,
    selectedSort: AllSortOption,
    onSortClick: () -> Unit,
    onFilterClick: () -> Unit,
    onRecordClick: (AllRecordUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
        contentPadding = PaddingValues(bottom = PayLoopSpacing.sectionSpacingMax),
    ) {
        item {
            AllFilterChipRow(selectedSort = selectedSort, onSortClick = onSortClick, onFilterClick = onFilterClick)
        }
        items(records, key = { it.id }) { record ->
            PayLoopRecordListItem(
                name = record.name,
                subtitle = record.subtitle,
                amountText = record.amountText,
                direction = record.direction,
                onClick = { onRecordClick(record) },
            )
        }
    }
}

@Composable
private fun AllPeopleList(
    people: List<AllPersonUiModel>,
    selectedSort: AllSortOption,
    onSortClick: () -> Unit,
    onFilterClick: () -> Unit,
    onPersonClick: (AllPersonUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
        contentPadding = PaddingValues(bottom = PayLoopSpacing.sectionSpacingMax),
    ) {
        item {
            AllFilterChipRow(selectedSort = selectedSort, onSortClick = onSortClick, onFilterClick = onFilterClick)
        }
        items(people, key = { it.id }) { person ->
            AllPersonListItem(
                name = person.name,
                relationship = person.relationship,
                totalAmountText = person.totalAmountText,
                balanceColor = person.balanceColor,
                duplicateCount = person.duplicateCount,
                onClick = { onPersonClick(person) },
            )
        }
    }
}

@Composable
private fun AllFilterChipRow(
    selectedSort: AllSortOption,
    onSortClick: () -> Unit,
    onFilterClick: () -> Unit,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
    ) {
        AllFilterChip(
            label = stringResource(selectedSort.labelRes),
            iconRes = R.drawable.ic_sort,
            onClick = onSortClick,
        )
        AllFilterChip(
            label = stringResource(R.string.all_filter_filter),
            iconRes = R.drawable.ic_filter,
            onClick = onFilterClick,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AllScreenPreview() {
    PayLoopTheme {
        AllScreen(
            records = sampleAllRecords(),
            people = sampleAllPeople(),
            onSearchClick = {},
            onPersonClick = {},
            onRecordClick = {},
        )
    }
}
