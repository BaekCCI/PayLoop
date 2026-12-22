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
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.component.PayLoopSegmentedControl
import com.hunnit.payloop.core.designsystem.component.PayLoopTopAppBar
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.presentation.all.search.AllSearchRoute
import com.hunnit.payloop.presentation.common.component.PayLoopRecordListItem
import com.hunnit.payloop.presentation.common.persondetail.PersonDetailRoute

private val FabMargin = 16.dp
private val ListTopFadeHeight = 24.dp

// TODO: 실제 기록 중 가장 큰 금액으로 교체
private const val ALL_FILTER_AMOUNT_RANGE_MAX_PLACEHOLDER = 1_000_000L

@Composable
fun AllRoute() {
    var showSearch by remember { mutableStateOf(false) }
    var selectedPerson by remember { mutableStateOf<AllPersonUiModel?>(null) }

    val person = selectedPerson
    if (person != null) {
        PersonDetailRoute(
            person = person.toPersonDetailUiModel(),
            onBackClick = { selectedPerson = null },
        )
    } else if (showSearch) {
        AllSearchRoute(onBackClick = { showSearch = false })
    } else {
        AllScreen(
            records = sampleAllRecords(),
            people = sampleAllPeople(),
            onSearchClick = { showSearch = true },
            onPersonClick = { selectedPerson = it },
        )
    }
}

@Composable
fun AllScreen(
    records: List<AllRecordUiModel>,
    people: List<AllPersonUiModel>,
    onSearchClick: () -> Unit,
    onPersonClick: (AllPersonUiModel) -> Unit,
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
                PayLoopTopAppBar(title = stringResource(R.string.app_name), onSearchClick = onSearchClick)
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
                onClick = {},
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

private fun sampleAllRecords() =
    listOf(
        AllRecordUiModel(
            id = "1",
            name = "박지훈",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩100,000",
            direction = RecordDirection.RECEIVED,
        ),
        AllRecordUiModel(
            id = "2",
            name = "정하율",
            subtitle = "결혼식 · 2026.12.14",
            amountText = "₩100,000",
            direction = RecordDirection.SENT,
        ),
        AllRecordUiModel(
            id = "3",
            name = "이서연",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩50,000",
            direction = RecordDirection.RECEIVED,
        ),
        AllRecordUiModel(
            id = "4",
            name = "윤서아",
            subtitle = "돌잔치 · 2026.11.30",
            amountText = "₩50,000",
            direction = RecordDirection.SENT,
        ),
        AllRecordUiModel(
            id = "5",
            name = "최민호 · 수진",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩200,000",
            direction = RecordDirection.RECEIVED,
        ),
        AllRecordUiModel(
            id = "6",
            name = "박지훈",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩100,000",
            direction = RecordDirection.RECEIVED,
        ),
        AllRecordUiModel(
            id = "7",
            name = "정하율",
            subtitle = "결혼식 · 2026.12.14",
            amountText = "₩100,000",
            direction = RecordDirection.SENT,
        ),
        AllRecordUiModel(
            id = "8",
            name = "이서연",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩50,000",
            direction = RecordDirection.RECEIVED,
        ),
        AllRecordUiModel(
            id = "9",
            name = "윤서아",
            subtitle = "돌잔치 · 2026.11.30",
            amountText = "₩50,000",
            direction = RecordDirection.SENT,
        ),
        AllRecordUiModel(
            id = "10",
            name = "최민호 · 수진",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩200,000",
            direction = RecordDirection.RECEIVED,
        ),
    )

private fun sampleAllPeople() =
    listOf(
        AllPersonUiModel(
            id = "1",
            name = "박지훈",
            relationship = "대학 동기",
            totalAmountText = "₩350,000",
            balanceColor = RecordDirection.RECEIVED,
        ),
        AllPersonUiModel(
            id = "2",
            name = "이서연",
            relationship = "회사 동료",
            totalAmountText = "₩50,000",
            balanceColor = RecordDirection.SENT,
        ),
        AllPersonUiModel(
            id = "3",
            name = "최민호",
            relationship = "고모부",
            totalAmountText = "₩200,000",
            balanceColor = RecordDirection.RECEIVED,
            duplicateCount = 2,
        ),
        AllPersonUiModel(
            id = "4",
            name = "김하은",
            relationship = "사촌",
            totalAmountText = "₩100,000",
            balanceColor = RecordDirection.RECEIVED,
        ),
        AllPersonUiModel(
            id = "5",
            name = "정하율",
            relationship = "친구",
            totalAmountText = "₩100,000",
            balanceColor = RecordDirection.RECEIVED,
        ),
    )

@Preview(showBackground = true)
@Composable
private fun AllScreenPreview() {
    PayLoopTheme {
        AllScreen(records = sampleAllRecords(), people = sampleAllPeople(), onSearchClick = {}, onPersonClick = {})
    }
}
