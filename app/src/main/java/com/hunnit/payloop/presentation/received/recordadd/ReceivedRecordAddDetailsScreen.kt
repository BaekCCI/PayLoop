package com.hunnit.payloop.presentation.received.recordadd

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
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
import com.hunnit.payloop.core.designsystem.component.FieldLabel
import com.hunnit.payloop.core.designsystem.component.LabeledTextField
import com.hunnit.payloop.core.designsystem.theme.PayLoopShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

private val SuggestionRowIconSize = 16.dp
private val MemoFieldMinHeight = 60.dp
private val SuggestionListMaxHeight = 160.dp

@Composable
internal fun ReceivedRecordAddDetailsScreen(
    personQuery: String,
    onPersonQueryChange: (String) -> Unit,
    suggestions: List<ReceivedPersonUiModel>,
    showDropdown: Boolean,
    onSuggestionSelect: (ReceivedPersonUiModel) -> Unit,
    selectedPerson: ReceivedPersonUiModel?,
    isAddingNewPerson: Boolean,
    onAddNewPersonClick: () -> Unit,
    newPersonRelationship: String,
    onNewPersonRelationshipChange: (String) -> Unit,
    memo: String,
    onMemoChange: (String) -> Unit,
    isSaveEnabled: Boolean,
    progress: Float,
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ReceivedRecordAddStepScaffold(
        progress = progress,
        onLeadingClick = onBackClick,
        leadingIconRes = R.drawable.ic_arrow_back,
        leadingContentDescription = stringResource(R.string.cd_back),
        ctaLabel = stringResource(R.string.received_record_add_save),
        ctaEnabled = isSaveEnabled,
        onCtaClick = onSaveClick,
        modifier = modifier,
    ) {
        ReceivedRecordAddStepTitle(stringResource(R.string.received_record_add_step_details_title))
        Column(verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing)) {
            FieldLabel(stringResource(R.string.received_record_add_person_label))
            if (isAddingNewPerson) {
                ReceivedNewPersonFields(
                    name = personQuery,
                    onNameChange = onPersonQueryChange,
                    relationship = newPersonRelationship,
                    onRelationshipChange = onNewPersonRelationshipChange,
                )
            } else {
                LabeledTextField(
                    value = personQuery,
                    onValueChange = onPersonQueryChange,
                    placeholder = stringResource(R.string.received_record_add_person_placeholder),
                    label = null,
                )
                if (showDropdown) {
                    ReceivedPersonSuggestionList(
                        suggestions = suggestions,
                        query = personQuery,
                        onSelect = onSuggestionSelect,
                        onAddNewPersonClick = onAddNewPersonClick,
                    )
                }
                if (selectedPerson != null) {
                    ReceivedPersonRecommendationCard(person = selectedPerson)
                }
            }
        }
        LabeledTextField(
            value = memo,
            onValueChange = onMemoChange,
            placeholder = stringResource(R.string.received_record_add_memo_placeholder),
            label = stringResource(R.string.received_record_add_memo_label),
            minHeight = MemoFieldMinHeight,
            singleLine = false,
        )
    }
}

@Composable
private fun ReceivedPersonSuggestionList(
    suggestions: List<ReceivedPersonUiModel>,
    query: String,
    onSelect: (ReceivedPersonUiModel) -> Unit,
    onAddNewPersonClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = PayLoopShapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerHighest,
        border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.outline),
    ) {
        Column {
            if (suggestions.isNotEmpty()) {
                Column(
                    modifier =
                        Modifier
                            .heightIn(max = SuggestionListMaxHeight)
                            .verticalScroll(rememberScrollState()),
                ) {
                    suggestions.forEach { person ->
                        ReceivedPersonSuggestionRow(person = person, onClick = { onSelect(person) })
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outline)
            }
            ReceivedAddNewPersonRow(query = query, onClick = onAddNewPersonClick)
        }
    }
}

@Composable
private fun ReceivedPersonSuggestionRow(
    person: ReceivedPersonUiModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(
                    horizontal = PayLoopSpacing.inputFieldPaddingHorizontal,
                    vertical = PayLoopSpacing.cardPaddingMin,
                ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = person.name,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = person.relationship,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun ReceivedAddNewPersonRow(
    query: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(
                    horizontal = PayLoopSpacing.inputFieldPaddingHorizontal,
                    vertical = PayLoopSpacing.cardPaddingMin,
                ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_add),
            contentDescription = null,
            modifier = Modifier.size(SuggestionRowIconSize),
            tint = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = stringResource(R.string.received_record_add_new_person, query),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}

@Composable
private fun ReceivedNewPersonFields(
    name: String,
    onNameChange: (String) -> Unit,
    relationship: String,
    onRelationshipChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing)) {
        LabeledTextField(
            value = name,
            onValueChange = onNameChange,
            placeholder = stringResource(R.string.person_edit_name_placeholder),
            label = null,
        )
        LabeledTextField(
            value = relationship,
            onValueChange = onRelationshipChange,
            placeholder = stringResource(R.string.person_edit_relationship_placeholder),
            label = stringResource(R.string.received_record_add_new_person_relationship_label),
        )
    }
}

@Composable
private fun ReceivedPersonRecommendationCard(
    person: ReceivedPersonUiModel,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .background(color = MaterialTheme.colorScheme.surfaceContainerHigh, shape = PayLoopShapes.small)
                .padding(PayLoopSpacing.cardPaddingMin),
    ) {
        Text(
            text = stringResource(R.string.received_record_add_relationship_label, person.relationship),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = stringResource(R.string.received_record_add_recent_record_label, person.recentRecordText),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedRecordAddDetailsScreenEmptyPreview() {
    PayLoopTheme {
        ReceivedRecordAddDetailsScreen(
            personQuery = "",
            onPersonQueryChange = {},
            suggestions = emptyList(),
            showDropdown = false,
            onSuggestionSelect = {},
            selectedPerson = null,
            isAddingNewPerson = false,
            onAddNewPersonClick = {},
            newPersonRelationship = "",
            onNewPersonRelationshipChange = {},
            memo = "",
            onMemoChange = {},
            isSaveEnabled = false,
            progress = 2 / 2f,
            onBackClick = {},
            onSaveClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedRecordAddDetailsScreenSuggestionsPreview() {
    PayLoopTheme {
        ReceivedRecordAddDetailsScreen(
            personQuery = "박",
            onPersonQueryChange = {},
            suggestions = sampleReceivedPeople().filter { it.name.contains("박") },
            showDropdown = true,
            onSuggestionSelect = {},
            selectedPerson = null,
            isAddingNewPerson = false,
            onAddNewPersonClick = {},
            newPersonRelationship = "",
            onNewPersonRelationshipChange = {},
            memo = "",
            onMemoChange = {},
            isSaveEnabled = false,
            progress = 2 / 2f,
            onBackClick = {},
            onSaveClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedRecordAddDetailsScreenManySuggestionsPreview() {
    PayLoopTheme {
        ReceivedRecordAddDetailsScreen(
            personQuery = "김민수",
            onPersonQueryChange = {},
            suggestions =
                List(6) { index ->
                    ReceivedPersonUiModel(
                        id = "dup-$index",
                        name = "김민수",
                        relationship = "회사 동료",
                        recentRecordText = "2025.0${index + 1} 돌잔치 ₩100,000",
                        recommendedAmount = 100_000,
                    )
                },
            showDropdown = true,
            onSuggestionSelect = {},
            selectedPerson = null,
            isAddingNewPerson = false,
            onAddNewPersonClick = {},
            newPersonRelationship = "",
            onNewPersonRelationshipChange = {},
            memo = "",
            onMemoChange = {},
            isSaveEnabled = false,
            progress = 2 / 2f,
            onBackClick = {},
            onSaveClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedRecordAddDetailsScreenSelectedPreview() {
    PayLoopTheme {
        val person = sampleReceivedPeople().first()
        ReceivedRecordAddDetailsScreen(
            personQuery = person.name,
            onPersonQueryChange = {},
            suggestions = emptyList(),
            showDropdown = false,
            onSuggestionSelect = {},
            selectedPerson = person,
            isAddingNewPerson = false,
            onAddNewPersonClick = {},
            newPersonRelationship = "",
            onNewPersonRelationshipChange = {},
            memo = "",
            onMemoChange = {},
            isSaveEnabled = true,
            progress = 2 / 2f,
            onBackClick = {},
            onSaveClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedRecordAddDetailsScreenNewPersonPreview() {
    PayLoopTheme {
        ReceivedRecordAddDetailsScreen(
            personQuery = "박서준",
            onPersonQueryChange = {},
            suggestions = emptyList(),
            showDropdown = false,
            onSuggestionSelect = {},
            selectedPerson = null,
            isAddingNewPerson = true,
            onAddNewPersonClick = {},
            newPersonRelationship = "",
            onNewPersonRelationshipChange = {},
            memo = "",
            onMemoChange = {},
            isSaveEnabled = false,
            progress = 2 / 2f,
            onBackClick = {},
            onSaveClick = {},
        )
    }
}
