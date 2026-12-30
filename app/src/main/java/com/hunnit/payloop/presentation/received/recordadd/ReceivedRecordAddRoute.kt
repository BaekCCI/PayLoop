package com.hunnit.payloop.presentation.received.recordadd

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.hunnit.payloop.presentation.received.ReceivedEventRecordUiModel

private enum class ReceivedRecordAddStep(
    val stepNumber: Int,
) {
    AMOUNT(1),
    DETAILS(2),
}

private const val RECEIVED_RECORD_ADD_TOTAL_STEPS = 2
private const val PROGRESS_ANIMATION_DURATION_MILLIS = 300

@Composable
fun ReceivedRecordAddRoute(
    onCloseClick: () -> Unit,
    onSaveClick: (ReceivedEventRecordUiModel) -> Unit,
) {
    val people = remember { sampleReceivedPeople() }
    var step by remember { mutableStateOf(ReceivedRecordAddStep.AMOUNT) }
    var amountText by remember { mutableStateOf("") }
    var personQuery by remember { mutableStateOf("") }
    var selectedPerson by remember { mutableStateOf<ReceivedPersonUiModel?>(null) }
    var isAddingNewPerson by remember { mutableStateOf(false) }
    var newPersonRelationship by remember { mutableStateOf("") }
    var memo by remember { mutableStateOf("") }

    val suggestions =
        remember(personQuery, selectedPerson, isAddingNewPerson) {
            if (isAddingNewPerson || selectedPerson != null || personQuery.isBlank()) {
                emptyList()
            } else {
                people.filter { it.name.contains(personQuery, ignoreCase = true) }
            }
        }
    val showDropdown = !isAddingNewPerson && selectedPerson == null && personQuery.isNotBlank()
    val personRelationship = if (isAddingNewPerson) newPersonRelationship else selectedPerson?.relationship.orEmpty()
    val isSaveEnabled = personQuery.isNotBlank()
    val progress by
        animateFloatAsState(
            targetValue = step.stepNumber / RECEIVED_RECORD_ADD_TOTAL_STEPS.toFloat(),
            animationSpec = tween(durationMillis = PROGRESS_ANIMATION_DURATION_MILLIS),
            label = "ReceivedRecordAddStepProgress",
        )

    when (step) {
        ReceivedRecordAddStep.AMOUNT ->
            ReceivedRecordAddAmountScreen(
                amountText = amountText,
                onAmountTextChange = { amountText = it.filter(Char::isDigit) },
                progress = progress,
                onCloseClick = onCloseClick,
                onNextClick = { step = ReceivedRecordAddStep.DETAILS },
            )
        ReceivedRecordAddStep.DETAILS ->
            ReceivedRecordAddDetailsScreen(
                personQuery = personQuery,
                onPersonQueryChange = {
                    personQuery = it
                    selectedPerson = null
                    isAddingNewPerson = false
                },
                suggestions = suggestions,
                showDropdown = showDropdown,
                onSuggestionSelect = { person ->
                    selectedPerson = person
                    personQuery = person.name
                },
                selectedPerson = selectedPerson,
                isAddingNewPerson = isAddingNewPerson,
                onAddNewPersonClick = { isAddingNewPerson = true },
                newPersonRelationship = newPersonRelationship,
                onNewPersonRelationshipChange = { newPersonRelationship = it },
                memo = memo,
                onMemoChange = { memo = it },
                isSaveEnabled = isSaveEnabled,
                progress = progress,
                onBackClick = { step = ReceivedRecordAddStep.AMOUNT },
                onSaveClick = {
                    onSaveClick(
                        ReceivedEventRecordUiModel(
                            id = System.currentTimeMillis().toString(),
                            name = personQuery,
                            relationship = personRelationship,
                            amount = amountText.toLongOrNull() ?: 0L,
                            memo = memo,
                        ),
                    )
                },
            )
    }
}
