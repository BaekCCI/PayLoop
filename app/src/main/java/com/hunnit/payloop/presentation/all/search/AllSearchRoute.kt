package com.hunnit.payloop.presentation.all.search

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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.presentation.all.AllPersonListItem
import com.hunnit.payloop.presentation.all.AllPersonUiModel
import com.hunnit.payloop.presentation.all.RecordDirection

private val SearchFieldIconSize = 16.dp

@Composable
fun AllSearchRoute(onBackClick: () -> Unit) {
    var query by remember { mutableStateOf("") }
    AllSearchScreen(
        query = query,
        onQueryChange = { query = it },
        results = sampleAllPeople(),
        onBackClick = onBackClick,
    )
}

@Composable
fun AllSearchScreen(
    query: String,
    onQueryChange: (String) -> Unit,
    results: List<AllPersonUiModel>,
    onBackClick: () -> Unit,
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
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 11.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_search),
                        contentDescription = null,
                        modifier = Modifier.size(SearchFieldIconSize),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Box(modifier = Modifier.fillMaxWidth()) {
                        if (query.isEmpty()) {
                            Text(
                                text = stringResource(R.string.all_search_placeholder),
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
                        )
                    }
                }
            }
        }
        Column(
            modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin),
        ) {
            Text(
                text = stringResource(R.string.all_search_result_count, results.size),
                modifier = Modifier.padding(start = 4.dp, top = 4.dp, bottom = PayLoopSpacing.itemSpacing),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
                contentPadding = PaddingValues(bottom = PayLoopSpacing.sectionSpacingMax),
            ) {
                items(results, key = { it.id }) { person ->
                    AllPersonListItem(
                        name = person.name,
                        relationship = person.relationship,
                        totalAmountText = person.totalAmountText,
                        balanceColor = person.balanceColor,
                        duplicateCount = person.duplicateCount,
                        onClick = {},
                    )
                }
            }
        }
    }
}

private fun sampleAllPeople() =
    listOf(
        AllPersonUiModel(
            id = "1",
            name = "박지훈",
            relationship = "대학 동기",
            totalAmountText = "₩350,000",
            balanceColor = RecordDirection.RECEIVED,
        ),
    )

@Preview(showBackground = true)
@Composable
private fun AllSearchScreenPreview() {
    PayLoopTheme {
        AllSearchScreen(
            query = "박지훈",
            onQueryChange = {},
            results = sampleAllPeople(),
            onBackClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AllSearchScreenEmptyPreview() {
    PayLoopTheme {
        AllSearchScreen(
            query = "",
            onQueryChange = {},
            results = emptyList(),
            onBackClick = {},
        )
    }
}
