package com.hunnit.payloop.presentation.received.recordadd

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.presentation.received.toReceivedFormattedAmountInput
import com.hunnit.payloop.presentation.received.toReceivedKoreanAmountText

@Composable
internal fun ReceivedRecordAddAmountScreen(
    amountText: String,
    onAmountTextChange: (String) -> Unit,
    progress: Float,
    onCloseClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ReceivedRecordAddStepScaffold(
        progress = progress,
        onLeadingClick = onCloseClick,
        leadingIconRes = R.drawable.ic_close,
        leadingContentDescription = stringResource(R.string.cd_close),
        ctaLabel = stringResource(R.string.received_record_add_next),
        ctaEnabled = (amountText.toLongOrNull() ?: 0L) > 0,
        onCtaClick = onNextClick,
        modifier = modifier,
        footer = {
            ReceivedRecordAddNumberKeypad(
                onDigitClick = { digit -> onAmountTextChange(amountText + digit) },
                onBackspaceClick = { onAmountTextChange(amountText.dropLast(1)) },
            )
        },
    ) {
        ReceivedRecordAddStepTitle(stringResource(R.string.received_record_add_step_amount_title))
        ReceivedRecordAddAmountField(
            amountText = amountText,
            onAmountTextChange = onAmountTextChange,
        )
    }
}

private val AmountPresets = listOf(10_000L, 30_000L, 50_000L, 100_000L)
private val AmountPresetChipSpacing = 8.dp
private val KeypadKeyHeight = 64.dp

@Composable
private fun ReceivedRecordAddAmountField(
    amountText: String,
    onAmountTextChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMin),
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            if (amountText.isEmpty()) {
                Text(
                    text = stringResource(R.string.received_record_add_amount_big_placeholder),
                    style = MaterialTheme.typography.headlineSmall,
                    color = PayLoopTheme.extendedColors.placeholder,
                )
            } else {
                Text(
                    text = amountText.toReceivedFormattedAmountInput(),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
        val amount = amountText.toLongOrNull() ?: 0L
        if (amount > 0) {
            Text(
                text = amount.toReceivedKoreanAmountText(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(AmountPresetChipSpacing),
            verticalArrangement = Arrangement.spacedBy(AmountPresetChipSpacing),
        ) {
            val currentAmount = amountText.toLongOrNull() ?: 0L
            AmountPresets.forEach { preset ->
                ReceivedRecordAddAmountPresetChip(
                    label = "%,d원".format(preset),
                    onClick = { onAmountTextChange((currentAmount + preset).toString()) },
                )
            }
        }
    }
}

@Composable
private fun ReceivedRecordAddAmountPresetChip(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.clip(PayLoopExtraShapes.compactButton),
        onClick = onClick,
        shape = PayLoopExtraShapes.compactButton,
        color = MaterialTheme.colorScheme.outlineVariant,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier =
                Modifier.padding(
                    horizontal = PayLoopSpacing.compactButtonPaddingHorizontal,
                    vertical = PayLoopSpacing.compactButtonPaddingVertical,
                ),
        )
    }
}

@Composable
private fun ReceivedRecordAddNumberKeypad(
    onDigitClick: (String) -> Unit,
    onBackspaceClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        ReceivedRecordAddKeypadRow(labels = listOf("1", "2", "3"), onDigitClick = onDigitClick)
        ReceivedRecordAddKeypadRow(labels = listOf("4", "5", "6"), onDigitClick = onDigitClick)
        ReceivedRecordAddKeypadRow(labels = listOf("7", "8", "9"), onDigitClick = onDigitClick)
        Row(modifier = Modifier.fillMaxWidth()) {
            ReceivedRecordAddKeypadKey(
                label = "00",
                onClick = { onDigitClick("00") },
                modifier = Modifier.weight(1f),
            )
            ReceivedRecordAddKeypadKey(
                label = "0",
                onClick = { onDigitClick("0") },
                modifier = Modifier.weight(1f),
            )
            ReceivedRecordAddKeypadBackspaceKey(
                onClick = onBackspaceClick,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun ReceivedRecordAddKeypadRow(
    labels: List<String>,
    onDigitClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier.fillMaxWidth()) {
        labels.forEach { label ->
            ReceivedRecordAddKeypadKey(
                label = label,
                onClick = { onDigitClick(label) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun ReceivedRecordAddKeypadKey(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier =
            modifier
                .height(KeypadKeyHeight)
                .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun ReceivedRecordAddKeypadBackspaceKey(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier =
            modifier
                .height(KeypadKeyHeight)
                .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_backspace),
            contentDescription = stringResource(R.string.cd_backspace),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReceivedRecordAddAmountScreenPreview() {
    PayLoopTheme {
        ReceivedRecordAddAmountScreen(
            amountText = "100000",
            onAmountTextChange = {},
            progress = 1 / 2f,
            onCloseClick = {},
            onNextClick = {},
        )
    }
}
