package com.hunnit.payloop.presentation.all.filter

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.RangeSliderState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import kotlin.math.roundToLong

private const val AMOUNT_STEP = 10_000L
private val AmountSliderThumbSize = 24.dp
private val AmountSliderTrackHeight = 3.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AllFilterAmountRangeSlider(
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
