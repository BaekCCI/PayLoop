package com.hunnit.payloop.presentation.sent.recordadd

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.hunnit.payloop.presentation.sent.SentEventCategory
import com.hunnit.payloop.presentation.sent.toDisplayWithWeekday
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset

private val DateFieldIconSize = 16.dp
private val MemoFieldMinHeight = 60.dp

@Composable
internal fun SentAddRecordDetailsScreen(
    selectedDate: LocalDate,
    onDateFieldClick: () -> Unit,
    category: SentEventCategory,
    onCategoryChange: (SentEventCategory) -> Unit,
    customCategory: String,
    onCustomCategoryChange: (String) -> Unit,
    memo: String,
    onMemoChange: (String) -> Unit,
    isSaveEnabled: Boolean,
    progress: Float,
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SentAddRecordStepScaffold(
        progress = progress,
        onLeadingClick = onBackClick,
        leadingIconRes = R.drawable.ic_arrow_back,
        leadingContentDescription = stringResource(R.string.cd_back),
        ctaLabel = stringResource(R.string.sent_add_save),
        ctaEnabled = isSaveEnabled,
        onCtaClick = onSaveClick,
        modifier = modifier,
    ) {
        SentAddRecordStepTitle(stringResource(R.string.sent_add_step_details_title))
        SentAddRecordDateField(
            label = stringResource(R.string.sent_add_date_label),
            date = selectedDate,
            onClick = onDateFieldClick,
        )
        Column(verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing)) {
            SentAddRecordCategoryField(
                label = stringResource(R.string.sent_add_category_label),
                selected = category,
                onSelect = onCategoryChange,
            )
            if (category == SentEventCategory.CUSTOM) {
                LabeledTextField(
                    value = customCategory,
                    onValueChange = onCustomCategoryChange,
                    placeholder = stringResource(R.string.sent_add_category_custom_placeholder),
                    label = null,
                )
            }
        }
        LabeledTextField(
            value = memo,
            onValueChange = onMemoChange,
            placeholder = stringResource(R.string.sent_add_memo_placeholder),
            label = stringResource(R.string.sent_add_memo_label),
            minHeight = MemoFieldMinHeight,
            singleLine = false,
        )
    }
}

@Composable
private fun SentAddRecordDateField(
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
                text = date.toDisplayWithWeekday(),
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

@Composable
private fun SentAddRecordCategoryField(
    label: String,
    selected: SentEventCategory,
    onSelect: (SentEventCategory) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing)) {
        FieldLabel(label)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
            verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
        ) {
            SentEventCategory.entries.forEach { category ->
                SentAddRecordChip(
                    label = stringResource(category.labelRes),
                    selected = category == selected,
                    onClick = { onSelect(category) },
                    role = Role.RadioButton,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SentAddRecordDatePickerDialog(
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
private fun SentAddRecordDetailsScreenPreview() {
    PayLoopTheme {
        SentAddRecordDetailsScreen(
            selectedDate = LocalDate.now(),
            onDateFieldClick = {},
            category = SentEventCategory.WEDDING,
            onCategoryChange = {},
            customCategory = "",
            onCustomCategoryChange = {},
            memo = "",
            onMemoChange = {},
            isSaveEnabled = true,
            progress = 1f,
            onBackClick = {},
            onSaveClick = {},
        )
    }
}
