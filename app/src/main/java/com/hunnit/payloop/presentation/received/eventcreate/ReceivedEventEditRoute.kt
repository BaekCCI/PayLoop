package com.hunnit.payloop.presentation.received.eventcreate

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.presentation.received.ReceivedEventCategory
import com.hunnit.payloop.presentation.received.ReceivedEventUiModel
import com.hunnit.payloop.presentation.received.toReceivedEventDate
import com.hunnit.payloop.presentation.received.toReceivedListDateText
import java.time.LocalDate

private enum class ReceivedEventEditStep(
    val stepNumber: Int,
) {
    CATEGORY(1),
    DETAILS(2),
}

private const val RECEIVED_EVENT_EDIT_TOTAL_STEPS = 2
private const val PROGRESS_ANIMATION_DURATION_MILLIS = 300

/**
 * 모임(행사) 수정 화면 진입점. 생성 화면(ReceivedEventCreateRoute)과 동일한 2단계 폼을 재사용한다.
 *
 * 삭제는 이 화면이 아니라 상세 화면(ReceivedEventDetailRoute)의 상단바 메뉴에서 처리한다.
 * 진입점(상세 화면 상단바 메뉴 아이콘)에서 이 Route로 연결하는 작업은 #27에서 처리한다.
 */
@Composable
fun ReceivedEventEditRoute(
    event: ReceivedEventUiModel,
    onCloseClick: () -> Unit,
    onSaveClick: (ReceivedEventUiModel) -> Unit,
) {
    ReceivedEventEditScreen(
        event = event,
        onCloseClick = onCloseClick,
        onSaveClick = onSaveClick,
    )
}

@Composable
internal fun ReceivedEventEditScreen(
    event: ReceivedEventUiModel,
    onCloseClick: () -> Unit,
    onSaveClick: (ReceivedEventUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    val categoryLabels = ReceivedEventCategory.entries.associateWith { stringResource(it.labelRes) }
    val matchedCategory = categoryLabels.entries.firstOrNull { it.value == event.categoryLabel }?.key

    var step by remember(event) { mutableStateOf(ReceivedEventEditStep.CATEGORY) }
    var category by remember(event) { mutableStateOf(matchedCategory ?: ReceivedEventCategory.CUSTOM) }
    var customCategory by
        remember(event) { mutableStateOf(if (matchedCategory == null) event.categoryLabel else "") }
    var title by remember(event) { mutableStateOf(event.title) }
    var selectedDate by remember(event) { mutableStateOf(event.dateText.toReceivedEventDate()) }
    var showDatePicker by remember { mutableStateOf(false) }

    val categoryLabel =
        if (category == ReceivedEventCategory.CUSTOM) customCategory else categoryLabels.getValue(category)
    val isCategoryStepValid = category != ReceivedEventCategory.CUSTOM || customCategory.isNotBlank()
    val isDetailsStepValid = title.isNotBlank()
    val progress by
        animateFloatAsState(
            targetValue = step.stepNumber / RECEIVED_EVENT_EDIT_TOTAL_STEPS.toFloat(),
            animationSpec = tween(durationMillis = PROGRESS_ANIMATION_DURATION_MILLIS),
            label = "ReceivedEventEditStepProgress",
        )

    when (step) {
        ReceivedEventEditStep.CATEGORY ->
            ReceivedEventCreateCategoryScreen(
                category = category,
                onCategoryChange = { category = it },
                customCategory = customCategory,
                onCustomCategoryChange = { customCategory = it },
                progress = progress,
                isNextEnabled = isCategoryStepValid,
                onCloseClick = onCloseClick,
                onNextClick = { step = ReceivedEventEditStep.DETAILS },
                modifier = modifier,
            )
        ReceivedEventEditStep.DETAILS ->
            ReceivedEventCreateDetailsScreen(
                title = title,
                onTitleChange = { title = it },
                selectedDate = selectedDate,
                onDateFieldClick = { showDatePicker = true },
                progress = progress,
                isCreateEnabled = isDetailsStepValid,
                onBackClick = { step = ReceivedEventEditStep.CATEGORY },
                onCreateClick = {
                    onSaveClick(
                        event.copy(
                            categoryLabel = categoryLabel,
                            title = title,
                            dateText = selectedDate.toReceivedListDateText(),
                        ),
                    )
                },
                ctaLabel = stringResource(R.string.received_event_edit_save),
                modifier = modifier,
            )
    }

    if (showDatePicker) {
        ReceivedEventDatePickerDialog(
            initialDate = selectedDate,
            onDismissRequest = { showDatePicker = false },
            onConfirm = { date ->
                selectedDate = date
                showDatePicker = false
            },
        )
    }
}

@Composable
internal fun ReceivedEventDeleteConfirmDialog(
    onDismissRequest: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        title = { Text(text = stringResource(R.string.received_event_edit_delete_dialog_title)) },
        text = { Text(text = stringResource(R.string.received_event_edit_delete_dialog_message)) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(text = stringResource(R.string.person_edit_delete))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismissRequest) {
                Text(text = stringResource(R.string.action_cancel))
            }
        },
    )
}

private fun sampleEditEvent() =
    ReceivedEventUiModel(
        id = "1",
        categoryLabel = "결혼식",
        title = "민준 결혼식",
        dateText = LocalDate.now().toReceivedListDateText(),
    )

@Preview(showBackground = true)
@Composable
private fun ReceivedEventEditScreenPreview() {
    PayLoopTheme {
        ReceivedEventEditScreen(
            event = sampleEditEvent(),
            onCloseClick = {},
            onSaveClick = {},
        )
    }
}
