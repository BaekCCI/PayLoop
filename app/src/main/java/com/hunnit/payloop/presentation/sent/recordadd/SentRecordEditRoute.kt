package com.hunnit.payloop.presentation.sent.recordadd

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.hunnit.payloop.presentation.sent.SentEventCategory
import com.hunnit.payloop.presentation.sent.SentRecordUiModel
import com.hunnit.payloop.presentation.sent.toListSubtitleDate

private enum class SentRecordEditStep(
    val stepNumber: Int,
) {
    NAME(1),
    AMOUNT(2),
    DETAILS(3),
}

private const val SENT_EDIT_RECORD_TOTAL_STEPS = 3
private const val PROGRESS_ANIMATION_DURATION_MILLIS = 300

@Composable
fun SentRecordEditRoute(
    record: SentRecordUiModel,
    onCloseClick: () -> Unit,
    onSaveClick: (SentRecordUiModel) -> Unit,
) {
    var step by remember { mutableStateOf(SentRecordEditStep.NAME) }
    var name by remember { mutableStateOf(record.name) }
    var relationship by remember { mutableStateOf(record.relationship) }
    var amountText by remember { mutableStateOf(if (record.amount > 0) record.amount.toString() else "") }
    var selectedDate by remember { mutableStateOf(record.date) }
    var showDatePicker by remember { mutableStateOf(false) }
    var category by remember { mutableStateOf(record.category) }
    var customCategory by remember { mutableStateOf(record.customCategory) }
    var memo by remember { mutableStateOf(record.memo) }

    val amount = amountText.toLongOrNull() ?: 0L
    val categoryLabel =
        if (category == SentEventCategory.CUSTOM) customCategory else stringResource(category.labelRes)
    val isDetailsValid = category != SentEventCategory.CUSTOM || customCategory.isNotBlank()
    val progress by
        animateFloatAsState(
            targetValue = step.stepNumber / SENT_EDIT_RECORD_TOTAL_STEPS.toFloat(),
            animationSpec = tween(durationMillis = PROGRESS_ANIMATION_DURATION_MILLIS),
            label = "SentRecordEditStepProgress",
        )

    when (step) {
        SentRecordEditStep.NAME ->
            SentAddRecordNameScreen(
                name = name,
                onNameChange = { name = it },
                relationship = relationship,
                onRelationshipChange = { relationship = it },
                progress = progress,
                onCloseClick = onCloseClick,
                onNextClick = { step = SentRecordEditStep.AMOUNT },
            )
        SentRecordEditStep.AMOUNT ->
            SentAddRecordAmountScreen(
                amountText = amountText,
                onAmountTextChange = { amountText = it.filter(Char::isDigit) },
                progress = progress,
                onBackClick = { step = SentRecordEditStep.NAME },
                onNextClick = { step = SentRecordEditStep.DETAILS },
            )
        SentRecordEditStep.DETAILS ->
            SentAddRecordDetailsScreen(
                selectedDate = selectedDate,
                onDateFieldClick = { showDatePicker = true },
                category = category,
                onCategoryChange = { category = it },
                customCategory = customCategory,
                onCustomCategoryChange = { customCategory = it },
                memo = memo,
                onMemoChange = { memo = it },
                isSaveEnabled = isDetailsValid,
                progress = progress,
                onBackClick = { step = SentRecordEditStep.AMOUNT },
                onSaveClick = {
                    onSaveClick(
                        record.copy(
                            name = name,
                            subtitle = "$categoryLabel · ${selectedDate.toListSubtitleDate()}",
                            amountText = "₩%,d".format(amount),
                            relationship = relationship,
                            amount = amount,
                            date = selectedDate,
                            category = category,
                            customCategory = customCategory,
                            memo = memo,
                        ),
                    )
                },
            )
    }

    if (showDatePicker) {
        SentAddRecordDatePickerDialog(
            initialDate = selectedDate,
            onDismissRequest = { showDatePicker = false },
            onConfirm = { date ->
                selectedDate = date
                showDatePicker = false
            },
        )
    }
}
