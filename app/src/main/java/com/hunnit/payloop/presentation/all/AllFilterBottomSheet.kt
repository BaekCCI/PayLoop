package com.hunnit.payloop.presentation.all

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.RangeSliderState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.component.PayLoopDragHandle
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSheetSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.domain.model.RecordDirection
import kotlin.math.roundToLong

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllFilterBottomSheet(
    selectedCategories: Set<AllFilterCategory>,
    selectedDirection: RecordDirection?,
    selectedMinAmount: Long?,
    selectedMaxAmount: Long?,
    amountRangeMax: Long,
    onApply: (
        categories: Set<AllFilterCategory>,
        direction: RecordDirection?,
        minAmount: Long?,
        maxAmount: Long?,
    ) -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
        shape = PayLoopExtraShapes.bottomSheetTop,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        dragHandle = { PayLoopDragHandle() },
    ) {
        AllFilterSheetContent(
            selectedCategories = selectedCategories,
            selectedDirection = selectedDirection,
            selectedMinAmount = selectedMinAmount,
            selectedMaxAmount = selectedMaxAmount,
            amountRangeMax = amountRangeMax,
            onApply = onApply,
        )
    }
}

private val DirectionOptions: List<RecordDirection?> = listOf(null) + RecordDirection.entries

private const val AMOUNT_RANGE_MIN = 0f
private const val AMOUNT_STEP = 10_000L
private val AmountSliderThumbSize = 24.dp
private val AmountSliderTrackHeight = 3.dp

private fun Long?.toRangeStart(): Float = this?.toFloat() ?: AMOUNT_RANGE_MIN

private fun Long?.toRangeEnd(amountRangeMax: Long): Float = this?.toFloat() ?: amountRangeMax.toFloat()

@Composable
private fun AllFilterSheetContent(
    selectedCategories: Set<AllFilterCategory>,
    selectedDirection: RecordDirection?,
    selectedMinAmount: Long?,
    selectedMaxAmount: Long?,
    amountRangeMax: Long,
    onApply: (
        categories: Set<AllFilterCategory>,
        direction: RecordDirection?,
        minAmount: Long?,
        maxAmount: Long?,
    ) -> Unit,
    modifier: Modifier = Modifier,
) {
    var pendingCategories by remember(selectedCategories) { mutableStateOf(selectedCategories) }
    var pendingDirection by remember(selectedDirection) { mutableStateOf(selectedDirection) }
    var pendingAmountRange by
        remember(selectedMinAmount, selectedMaxAmount, amountRangeMax) {
            mutableStateOf(selectedMinAmount.toRangeStart()..selectedMaxAmount.toRangeEnd(amountRangeMax))
        }

    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .padding(
                    top = PayLoopSheetSpacing.contentPaddingTop,
                    bottom = PayLoopSheetSpacing.contentPaddingBottom,
                ),
        verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMax),
    ) {
        Text(
            text = stringResource(R.string.all_filter_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier =
                Modifier
                    .padding(horizontal = PayLoopSpacing.screenMargin)
                    .padding(
                        start = PayLoopSheetSpacing.titlePaddingHorizontal,
                        end = PayLoopSheetSpacing.titlePaddingHorizontal,
                        top = PayLoopSheetSpacing.titlePaddingTop,
                        bottom = PayLoopSheetSpacing.titlePaddingBottom,
                    ),
        )
        AllFilterSection(
            label = stringResource(R.string.all_filter_category_label),
            modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin),
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
                verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
            ) {
                AllFilterCategory.entries.forEach { category ->
                    val selected = category in pendingCategories
                    AllFilterOptionChip(
                        label = stringResource(category.labelRes),
                        selected = selected,
                        role = Role.Checkbox,
                        onClick = {
                            pendingCategories =
                                if (selected) pendingCategories - category else pendingCategories + category
                        },
                        contentPadding =
                            PaddingValues(
                                horizontal = PayLoopSpacing.compactButtonPaddingHorizontal,
                                vertical = PayLoopSpacing.compactButtonPaddingVertical,
                            ),
                    )
                }
            }
        }
        AllFilterSection(
            label = stringResource(R.string.all_filter_direction_label),
            modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing)) {
                DirectionOptions.forEach { direction ->
                    val selected = direction == pendingDirection
                    AllFilterOptionChip(
                        label = stringResource(direction.toDirectionLabelRes()),
                        selected = selected,
                        role = Role.RadioButton,
                        onClick = { pendingDirection = direction },
                        contentPadding = PaddingValues(vertical = PayLoopSpacing.segmentOptionPaddingVertical),
                        fillWidth = true,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
        AllFilterSection(
            label = stringResource(R.string.all_filter_amount_label),
            modifier = Modifier.padding(horizontal = PayLoopSpacing.screenMargin),
        ) {
            AllFilterAmountRangeSlider(
                range = pendingAmountRange,
                amountRangeMax = amountRangeMax,
                onRangeChange = { pendingAmountRange = it },
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
            modifier =
                Modifier
                    .padding(horizontal = PayLoopSpacing.screenMargin)
                    .padding(top = PayLoopSpacing.sectionSpacingMin),
        ) {
            Button(
                onClick = {
                    pendingCategories = emptySet()
                    pendingDirection = null
                    pendingAmountRange = AMOUNT_RANGE_MIN..amountRangeMax.toFloat()
                },
                modifier = Modifier.weight(1f),
                shape = PayLoopShapes.small,
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.outlineVariant,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                    ),
                contentPadding = PaddingValues(vertical = PayLoopSpacing.cardPaddingMin),
            ) {
                Text(text = stringResource(R.string.all_filter_reset), style = MaterialTheme.typography.titleMedium)
            }
            Button(
                onClick = {
                    val minAmount =
                        pendingAmountRange.start.roundToLong().takeIf { it > AMOUNT_RANGE_MIN.toLong() }
                    val maxAmount =
                        pendingAmountRange.endInclusive.roundToLong().takeIf { it < amountRangeMax }
                    onApply(pendingCategories, pendingDirection, minAmount, maxAmount)
                },
                modifier = Modifier.weight(1f),
                shape = PayLoopShapes.small,
                contentPadding = PaddingValues(vertical = PayLoopSpacing.cardPaddingMin),
            ) {
                Text(text = stringResource(R.string.all_filter_apply), style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

@Composable
private fun AllFilterSection(
    label: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        content()
    }
}

@Composable
private fun AllFilterOptionChip(
    label: String,
    selected: Boolean,
    role: Role,
    onClick: () -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
    fillWidth: Boolean = false,
) {
    Surface(
        modifier =
            modifier
                .clip(PayLoopExtraShapes.compactButton)
                .selectable(selected = selected, onClick = onClick, role = role),
        shape = PayLoopExtraShapes.compactButton,
        color =
            if (selected) {
                MaterialTheme.colorScheme.inverseSurface
            } else {
                MaterialTheme.colorScheme.surfaceContainerLow
            },
        border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = if (selected) MaterialTheme.colorScheme.inverseOnSurface else MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            modifier =
                Modifier
                    .then(if (fillWidth) Modifier.fillMaxWidth() else Modifier)
                    .padding(contentPadding),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AllFilterAmountRangeSlider(
    range: ClosedFloatingPointRange<Float>,
    amountRangeMax: Long,
    onRangeChange: (ClosedFloatingPointRange<Float>) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing)) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(),
        ) {
            val startAmount = range.start.roundToLong()
            val endAmount = range.endInclusive.roundToLong()
            AllFilterAmountBoundField(
                amount = startAmount,
                amountRangeMax = amountRangeMax,
                onAmountCommit = { newStart ->
                    onRangeChange(newStart.coerceIn(0L, endAmount).toFloat()..range.endInclusive)
                },
                modifier = Modifier.weight(1f),
            )
            Text(
                text = stringResource(R.string.all_filter_amount_separator),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            AllFilterAmountBoundField(
                amount = endAmount,
                amountRangeMax = amountRangeMax,
                onAmountCommit = { newEnd ->
                    onRangeChange(range.start..newEnd.coerceIn(startAmount, amountRangeMax).toFloat())
                },
                modifier = Modifier.weight(1f),
            )
        }
        val startInteractionSource = remember { MutableInteractionSource() }
        val endInteractionSource = remember { MutableInteractionSource() }
        val steps = ((amountRangeMax / AMOUNT_STEP) - 1).coerceAtLeast(0).toInt()
        RangeSlider(
            value = range,
            onValueChange = onRangeChange,
            valueRange = AMOUNT_RANGE_MIN..amountRangeMax.toFloat(),
            steps = steps,
            startInteractionSource = startInteractionSource,
            endInteractionSource = endInteractionSource,
            startThumb = { AllFilterAmountThumb() },
            endThumb = { AllFilterAmountThumb() },
            track = { rangeSliderState -> AllFilterAmountTrack(rangeSliderState = rangeSliderState) },
        )
    }
}

@Composable
private fun AllFilterAmountThumb(modifier: Modifier = Modifier) {
    Box(
        modifier =
            modifier
                .size(AmountSliderThumbSize)
                .shadow(elevation = 2.dp, shape = CircleShape, clip = false)
                .background(color = MaterialTheme.colorScheme.surface, shape = CircleShape),
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AllFilterAmountTrack(
    rangeSliderState: RangeSliderState,
    modifier: Modifier = Modifier,
) {
    val activeColor = MaterialTheme.colorScheme.primary
    val inactiveColor = MaterialTheme.colorScheme.outlineVariant
    Canvas(modifier = modifier.fillMaxWidth().height(AmountSliderTrackHeight)) {
        val y = size.height / 2f
        val valueSpan = rangeSliderState.valueRange.endInclusive - rangeSliderState.valueRange.start
        val startFraction = (rangeSliderState.activeRangeStart - rangeSliderState.valueRange.start) / valueSpan
        val endFraction = (rangeSliderState.activeRangeEnd - rangeSliderState.valueRange.start) / valueSpan
        drawLine(
            color = inactiveColor,
            start = Offset(0f, y),
            end = Offset(size.width, y),
            strokeWidth = size.height,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = activeColor,
            start = Offset(size.width * startFraction, y),
            end = Offset(size.width * endFraction, y),
            strokeWidth = size.height,
            cap = StrokeCap.Round,
        )
    }
}

@Composable
private fun AllFilterAmountBoundField(
    amount: Long,
    amountRangeMax: Long,
    onAmountCommit: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current
    var isFocused by remember { mutableStateOf(false) }
    var text by remember { mutableStateOf(formatAmountRangeBound(amount.toFloat(), amountRangeMax)) }
    LaunchedEffect(amount, amountRangeMax, isFocused) {
        if (!isFocused) text = formatAmountRangeBound(amount.toFloat(), amountRangeMax)
    }
    Box(
        modifier =
            modifier
                .background(color = MaterialTheme.colorScheme.surfaceContainerHighest, shape = PayLoopShapes.small)
                .padding(
                    horizontal = PayLoopSpacing.inputFieldPaddingHorizontal,
                    vertical = PayLoopSpacing.inputFieldPaddingVertical,
                ),
        contentAlignment = Alignment.Center,
    ) {
        BasicTextField(
            value = text,
            onValueChange = { input -> text = input.filter(Char::isDigit) },
            modifier =
                Modifier
                    .fillMaxWidth()
                    .onFocusChanged { focusState ->
                        val wasFocused = isFocused
                        isFocused = focusState.isFocused
                        if (wasFocused && !focusState.isFocused) {
                            onAmountCommit(text.toLongOrNull() ?: amount)
                        } else if (!wasFocused && focusState.isFocused) {
                            text = amount.toString()
                        }
                    },
            singleLine = true,
            textStyle =
                MaterialTheme.typography.bodyLarge.copy(
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                ),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.onSurface),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
        )
    }
}

private fun formatAmountRangeBound(
    value: Float,
    amountRangeMax: Long,
): String {
    val amount = value.roundToLong()
    val formatted = "%,d원".format(amount)
    return if (amount >= amountRangeMax) "$formatted+" else formatted
}

private fun RecordDirection?.toDirectionLabelRes(): Int =
    when (this) {
        null -> R.string.all_filter_direction_all
        RecordDirection.RECEIVED -> R.string.all_filter_direction_received
        RecordDirection.SENT -> R.string.all_filter_direction_sent
    }

@Preview(showBackground = true)
@Composable
private fun AllFilterSheetContentPreview() {
    PayLoopTheme {
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow) {
            AllFilterSheetContent(
                selectedCategories = setOf(AllFilterCategory.WEDDING),
                selectedDirection = RecordDirection.RECEIVED,
                selectedMinAmount = 100_000L,
                selectedMaxAmount = 500_000L,
                amountRangeMax = 1_000_000L,
                onApply = { _, _, _, _ -> },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AllFilterSheetContentEmptyPreview() {
    PayLoopTheme {
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLow) {
            AllFilterSheetContent(
                selectedCategories = emptySet(),
                selectedDirection = null,
                selectedMinAmount = null,
                selectedMaxAmount = null,
                amountRangeMax = 1_000_000L,
                onApply = { _, _, _, _ -> },
            )
        }
    }
}
