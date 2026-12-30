package com.hunnit.payloop.presentation.received.eventcreate

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.component.FieldLabel
import com.hunnit.payloop.core.designsystem.component.LabeledTextField
import com.hunnit.payloop.core.designsystem.theme.PayLoopShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.presentation.received.ReceivedEventCategory
import com.hunnit.payloop.presentation.received.ReceivedEventUiModel
import com.hunnit.payloop.presentation.received.recordadd.ReceivedRecordAddStepScaffold
import com.hunnit.payloop.presentation.received.recordadd.ReceivedRecordAddStepTitle
import com.hunnit.payloop.presentation.received.toReceivedDisplayWithWeekday
import com.hunnit.payloop.presentation.received.toReceivedListDateText
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset

private val DateFieldIconSize = 16.dp

private enum class ReceivedEventCreateStep(
    val stepNumber: Int,
) {
    CATEGORY(1),
    DETAILS(2),
}

private const val RECEIVED_EVENT_CREATE_TOTAL_STEPS = 2
private const val PROGRESS_ANIMATION_DURATION_MILLIS = 300

@Composable
fun ReceivedEventCreateRoute(
    onCloseClick: () -> Unit,
    onCreateClick: (ReceivedEventUiModel) -> Unit,
) {
    var step by remember { mutableStateOf(ReceivedEventCreateStep.CATEGORY) }
    var category by remember { mutableStateOf(ReceivedEventCategory.WEDDING) }
    var customCategory by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf(LocalDate.now()) }
    var showDatePicker by remember { mutableStateOf(false) }

    val categoryLabel =
        if (category == ReceivedEventCategory.CUSTOM) customCategory else stringResource(category.labelRes)
    val isCategoryStepValid = category != ReceivedEventCategory.CUSTOM || customCategory.isNotBlank()
    val isDetailsStepValid = title.isNotBlank()
    val progress by
        animateFloatAsState(
            targetValue = step.stepNumber / RECEIVED_EVENT_CREATE_TOTAL_STEPS.toFloat(),
            animationSpec = tween(durationMillis = PROGRESS_ANIMATION_DURATION_MILLIS),
            label = "ReceivedEventCreateStepProgress",
        )

    when (step) {
        ReceivedEventCreateStep.CATEGORY ->
            ReceivedEventCreateCategoryScreen(
                category = category,
                onCategoryChange = { category = it },
                customCategory = customCategory,
                onCustomCategoryChange = { customCategory = it },
                progress = progress,
                isNextEnabled = isCategoryStepValid,
                onCloseClick = onCloseClick,
                onNextClick = { step = ReceivedEventCreateStep.DETAILS },
            )
        ReceivedEventCreateStep.DETAILS ->
            ReceivedEventCreateDetailsScreen(
                title = title,
                onTitleChange = { title = it },
                selectedDate = selectedDate,
                onDateFieldClick = { showDatePicker = true },
                progress = progress,
                isCreateEnabled = isDetailsStepValid,
                onBackClick = { step = ReceivedEventCreateStep.CATEGORY },
                onCreateClick = {
                    onCreateClick(
                        ReceivedEventUiModel(
                            id = System.currentTimeMillis().toString(),
                            categoryLabel = categoryLabel,
                            title = title,
                            dateText = selectedDate.toReceivedListDateText(),
                        ),
                    )
                },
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
internal fun ReceivedEventCreateCategoryScreen(
    category: ReceivedEventCategory,
    onCategoryChange: (ReceivedEventCategory) -> Unit,
    customCategory: String,
    onCustomCategoryChange: (String) -> Unit,
    progress: Float,
    isNextEnabled: Boolean,
    onCloseClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ReceivedRecordAddStepScaffold(
        progress = progress,
        onLeadingClick = onCloseClick,
        leadingIconRes = R.drawable.ic_close,
        leadingContentDescription = stringResource(R.string.cd_close),
        ctaLabel = stringResource(R.string.received_event_create_next),
        ctaEnabled = isNextEnabled,
        onCtaClick = onNextClick,
        modifier = modifier,
    ) {
        ReceivedRecordAddStepTitle(stringResource(R.string.received_event_create_step_category_title))
        Column(verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.compactButtonPaddingVertical)) {
            ReceivedEventCategory.entries.forEach { entry ->
                if (entry == ReceivedEventCategory.CUSTOM) {
                    ReceivedEventCustomCategoryCard(
                        value = customCategory,
                        onValueChange = onCustomCategoryChange,
                        selected = entry == category,
                        onSelectClick = { onCategoryChange(entry) },
                    )
                } else {
                    ReceivedEventCategoryCard(
                        label = stringResource(entry.labelRes),
                        selected = entry == category,
                        onClick = { onCategoryChange(entry) },
                    )
                }
            }
        }
    }
}

@Composable
internal fun ReceivedEventCreateDetailsScreen(
    title: String,
    onTitleChange: (String) -> Unit,
    selectedDate: LocalDate,
    onDateFieldClick: () -> Unit,
    progress: Float,
    isCreateEnabled: Boolean,
    onBackClick: () -> Unit,
    onCreateClick: () -> Unit,
    modifier: Modifier = Modifier,
    ctaLabel: String = stringResource(R.string.received_event_create_cta),
) {
    ReceivedRecordAddStepScaffold(
        progress = progress,
        onLeadingClick = onBackClick,
        leadingIconRes = R.drawable.ic_arrow_back,
        leadingContentDescription = stringResource(R.string.cd_back),
        ctaLabel = ctaLabel,
        ctaEnabled = isCreateEnabled,
        onCtaClick = onCreateClick,
        modifier = modifier,
    ) {
        ReceivedRecordAddStepTitle(stringResource(R.string.received_event_create_step_details_title))
        LabeledTextField(
            value = title,
            onValueChange = onTitleChange,
            placeholder = stringResource(R.string.received_event_create_title_placeholder),
            label = stringResource(R.string.received_event_create_title_label),
        )
        ReceivedEventDateField(
            label = stringResource(R.string.received_event_create_date_label),
            date = selectedDate,
            onClick = onDateFieldClick,
        )
    }
}

internal val CategoryCardCheckIconSize = 20.dp

@Composable
internal fun ReceivedEventCategoryCard(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .clip(PayLoopShapes.small)
                .background(
                    color =
                        if (selected) {
                            MaterialTheme.colorScheme.inverseSurface
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerLow
                        },
                ).selectable(selected = selected, onClick = onClick, role = Role.RadioButton)
                .padding(
                    horizontal = PayLoopSpacing.inputFieldPaddingHorizontal,
                    vertical = PayLoopSpacing.inputFieldPaddingVertical,
                ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            color =
                if (selected) {
                    MaterialTheme.colorScheme.inverseOnSurface
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
        )
        if (selected) {
            Icon(
                painter = painterResource(R.drawable.ic_check),
                contentDescription = null,
                modifier = Modifier.size(CategoryCardCheckIconSize),
                tint = MaterialTheme.colorScheme.inverseOnSurface,
            )
        }
    }
}

internal val CustomCategoryBorderWidth = 2.dp

@Composable
internal fun ReceivedEventCustomCategoryCard(
    value: String,
    onValueChange: (String) -> Unit,
    selected: Boolean,
    onSelectClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    if (!selected) {
        ReceivedEventCategoryCard(
            label = stringResource(R.string.received_event_category_custom),
            selected = false,
            onClick = onSelectClick,
            modifier = modifier,
        )
        return
    }

    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
        keyboardController?.show()
    }
    val fieldMinHeight =
        with(LocalDensity.current) {
            MaterialTheme.typography.titleMedium.lineHeight
                .toDp()
        }

    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .clip(PayLoopShapes.small)
                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                .border(
                    width = CustomCategoryBorderWidth,
                    color = MaterialTheme.colorScheme.inverseSurface,
                    shape = PayLoopShapes.small,
                ).padding(
                    horizontal = PayLoopSpacing.inputFieldPaddingHorizontal,
                    vertical = PayLoopSpacing.inputFieldPaddingVertical,
                ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier =
                Modifier
                    .weight(1f)
                    .heightIn(min = fieldMinHeight),
            contentAlignment = Alignment.CenterStart,
        ) {
            Text(
                text = stringResource(R.string.received_event_category_custom),
                modifier = Modifier.alpha(if (value.isEmpty()) 1f else 0f),
                style = MaterialTheme.typography.titleMedium,
                color = PayLoopTheme.extendedColors.placeholder,
            )
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth().focusRequester(focusRequester),
                textStyle =
                    MaterialTheme.typography.titleMedium.copy(
                        color = MaterialTheme.colorScheme.onSurface,
                    ),
                singleLine = true,
            )
        }
    }
}

@Composable
internal fun ReceivedEventDateField(
    label: String,
    date: LocalDate,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        FieldLabel(label)
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onClick)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceContainerHighest,
                        shape = PayLoopShapes.small,
                    ).padding(
                        horizontal = PayLoopSpacing.inputFieldPaddingHorizontal,
                        vertical = PayLoopSpacing.inputFieldPaddingVertical,
                    ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = date.toReceivedDisplayWithWeekday(),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Icon(
                painter = painterResource(R.drawable.ic_calendar),
                contentDescription = stringResource(R.string.cd_calendar),
                modifier = Modifier.size(DateFieldIconSize),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ReceivedEventDatePickerDialog(
    initialDate: LocalDate,
    onDismissRequest: () -> Unit,
    onConfirm: (LocalDate) -> Unit,
    modifier: Modifier = Modifier,
) {
    val datePickerState =
        rememberDatePickerState(
            initialSelectedDateMillis = initialDate.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli(),
        )
    DatePickerDialog(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        confirmButton = {
            TextButton(
                onClick = {
                    val millis = datePickerState.selectedDateMillis
                    if (millis != null) {
                        onConfirm(Instant.ofEpochMilli(millis).atZone(ZoneOffset.UTC).toLocalDate())
                    } else {
                        onDismissRequest()
                    }
                },
            ) {
                Text(text = stringResource(R.string.action_confirm))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismissRequest) {
                Text(text = stringResource(R.string.action_cancel))
            }
        },
    ) {
        DatePicker(state = datePickerState)
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedEventCreateCategoryScreenPreview() {
    PayLoopTheme {
        ReceivedEventCreateCategoryScreen(
            category = ReceivedEventCategory.WEDDING,
            onCategoryChange = {},
            customCategory = "",
            onCustomCategoryChange = {},
            progress = 1 / 2f,
            isNextEnabled = true,
            onCloseClick = {},
            onNextClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedEventCreateCategoryScreenCustomPreview() {
    PayLoopTheme {
        ReceivedEventCreateCategoryScreen(
            category = ReceivedEventCategory.CUSTOM,
            onCategoryChange = {},
            customCategory = "",
            onCustomCategoryChange = {},
            progress = 1 / 2f,
            isNextEnabled = false,
            onCloseClick = {},
            onNextClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedEventCreateDetailsScreenPreview() {
    PayLoopTheme {
        ReceivedEventCreateDetailsScreen(
            title = "",
            onTitleChange = {},
            selectedDate = LocalDate.now(),
            onDateFieldClick = {},
            progress = 1f,
            isCreateEnabled = false,
            onBackClick = {},
            onCreateClick = {},
        )
    }
}
