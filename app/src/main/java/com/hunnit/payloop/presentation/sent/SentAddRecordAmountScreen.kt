package com.hunnit.payloop.presentation.sent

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

@Composable
internal fun SentAddRecordAmountScreen(
    amountText: String,
    onAmountTextChange: (String) -> Unit,
    progress: Float,
    onBackClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SentAddRecordStepScaffold(
        progress = progress,
        onLeadingClick = onBackClick,
        leadingIconRes = R.drawable.ic_arrow_back,
        leadingContentDescription = stringResource(R.string.cd_back),
        ctaLabel = stringResource(R.string.sent_add_next),
        ctaEnabled = (amountText.toLongOrNull() ?: 0L) > 0,
        onCtaClick = onNextClick,
        modifier = modifier,
        footer = {
            SentAddRecordNumberKeypad(
                onDigitClick = { digit -> onAmountTextChange(amountText + digit) },
                onBackspaceClick = { onAmountTextChange(amountText.dropLast(1)) },
            )
        },
    ) {
        SentAddRecordStepTitle(stringResource(R.string.sent_add_step_amount_title))
        SentAddRecordAmountField(
            amountText = amountText,
            onAmountTextChange = onAmountTextChange,
        )
    }
}

private val AmountPresets = listOf(10_000L, 30_000L, 50_000L, 100_000L)
private val AmountPresetChipSpacing = 8.dp
private val KeypadKeyHeight = 64.dp

private fun String.toFormattedAmountInput(): String = toLongOrNull()?.let { "%,d원".format(it) } ?: ""

@Composable
private fun Long.toKoreanAmountText(): String {
    val eok = this / 100_000_000
    val man = (this % 100_000_000) / 10_000
    val won = this % 10_000
    val wonText = "%,d".format(won)

    return when {
        eok == 0L && man == 0L -> stringResource(R.string.sent_add_amount_won, wonText)
        eok == 0L && won == 0L -> stringResource(R.string.sent_add_amount_man_won, man)
        eok == 0L -> stringResource(R.string.sent_add_amount_man_and_won, man, wonText)
        man == 0L && won == 0L -> stringResource(R.string.sent_add_amount_eok_won, eok)
        won == 0L -> stringResource(R.string.sent_add_amount_eok_and_man_won, eok, man)
        man == 0L -> stringResource(R.string.sent_add_amount_eok_and_won, eok, wonText)
        else -> stringResource(R.string.sent_add_amount_eok_man_won, eok, man, wonText)
    }
}

@Composable
private fun SentAddRecordAmountField(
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
                    text = stringResource(R.string.sent_add_amount_placeholder),
                    style = MaterialTheme.typography.headlineSmall,
                    color = PayLoopTheme.extendedColors.placeholder,
                )
            } else {
                Text(
                    text = amountText.toFormattedAmountInput(),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
        val amount = amountText.toLongOrNull() ?: 0L
        if (amount > 0) {
            Text(
                text = amount.toKoreanAmountText(),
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
                SentAddRecordAmountPresetChip(
                    label = "%,d원".format(preset),
                    onClick = { onAmountTextChange((currentAmount + preset).toString()) },
                )
            }
        }
    }
}

@Composable
private fun SentAddRecordAmountPresetChip(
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
private fun SentAddRecordNumberKeypad(
    onDigitClick: (String) -> Unit,
    onBackspaceClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        SentAddRecordKeypadRow(labels = listOf("1", "2", "3"), onDigitClick = onDigitClick)
        SentAddRecordKeypadRow(labels = listOf("4", "5", "6"), onDigitClick = onDigitClick)
        SentAddRecordKeypadRow(labels = listOf("7", "8", "9"), onDigitClick = onDigitClick)
        Row(modifier = Modifier.fillMaxWidth()) {
            SentAddRecordKeypadKey(
                label = "00",
                onClick = { onDigitClick("00") },
                modifier = Modifier.weight(1f),
            )
            SentAddRecordKeypadKey(
                label = "0",
                onClick = { onDigitClick("0") },
                modifier = Modifier.weight(1f),
            )
            SentAddRecordKeypadBackspaceKey(
                onClick = onBackspaceClick,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun SentAddRecordKeypadRow(
    labels: List<String>,
    onDigitClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier.fillMaxWidth()) {
        labels.forEach { label ->
            SentAddRecordKeypadKey(
                label = label,
                onClick = { onDigitClick(label) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun SentAddRecordKeypadKey(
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
private fun SentAddRecordKeypadBackspaceKey(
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
private fun SentAddRecordAmountScreenPreview() {
    PayLoopTheme {
        SentAddRecordAmountScreen(
            amountText = "100000",
            onAmountTextChange = {},
            progress = 2 / 3f,
            onBackClick = {},
            onNextClick = {},
        )
    }
}
