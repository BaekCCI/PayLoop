package com.hunnit.payloop.presentation.received.recordadd

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.hunnit.payloop.presentation.received.ReceivedEventRecordUiModel

private enum class ReceivedRecordEditStep(
    val stepNumber: Int,
) {
    AMOUNT(1),
    DETAILS(2),
}

private const val RECEIVED_RECORD_EDIT_TOTAL_STEPS = 2
private const val PROGRESS_ANIMATION_DURATION_MILLIS = 300

@Composable
fun ReceivedRecordEditRoute(
    record: ReceivedEventRecordUiModel,
    onCloseClick: () -> Unit,
    onSaveClick: (ReceivedEventRecordUiModel) -> Unit,
) {
    var step by remember { mutableStateOf(ReceivedRecordEditStep.AMOUNT) }
    var amountText by remember { mutableStateOf(if (record.amount > 0) record.amount.toString() else "") }
    var name by remember { mutableStateOf(record.name) }
    var relationship by remember { mutableStateOf(record.relationship) }
    var memo by remember { mutableStateOf(record.memo) }

    val isSaveEnabled = name.isNotBlank()
    val progress by
        animateFloatAsState(
            targetValue = step.stepNumber / RECEIVED_RECORD_EDIT_TOTAL_STEPS.toFloat(),
            animationSpec = tween(durationMillis = PROGRESS_ANIMATION_DURATION_MILLIS),
            label = "ReceivedRecordEditStepProgress",
        )

    when (step) {
        ReceivedRecordEditStep.AMOUNT ->
            ReceivedRecordAddAmountScreen(
                amountText = amountText,
                onAmountTextChange = { amountText = it.filter(Char::isDigit) },
                progress = progress,
                onCloseClick = onCloseClick,
                onNextClick = { step = ReceivedRecordEditStep.DETAILS },
            )
        ReceivedRecordEditStep.DETAILS ->
            ReceivedRecordAddDetailsScreen(
                personQuery = name,
                onPersonQueryChange = { name = it },
                suggestions = emptyList(),
                showDropdown = false,
                onSuggestionSelect = {},
                selectedPerson = null,
                isAddingNewPerson = true,
                onAddNewPersonClick = {},
                newPersonRelationship = relationship,
                onNewPersonRelationshipChange = { relationship = it },
                memo = memo,
                onMemoChange = { memo = it },
                isSaveEnabled = isSaveEnabled,
                progress = progress,
                onBackClick = { step = ReceivedRecordEditStep.AMOUNT },
                onSaveClick = {
                    onSaveClick(
                        record.copy(
                            name = name,
                            relationship = relationship,
                            amount = amountText.toLongOrNull() ?: 0L,
                            memo = memo,
                        ),
                    )
                },
            )
    }
}
