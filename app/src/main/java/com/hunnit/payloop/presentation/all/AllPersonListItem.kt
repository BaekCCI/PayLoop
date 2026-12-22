package com.hunnit.payloop.presentation.all

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.domain.model.RecordDirection

@Composable
fun AllPersonListItem(
    name: String,
    relationship: String,
    totalAmountText: String,
    balanceColor: RecordDirection,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    duplicateCount: Int? = null,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.outline),
    ) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = PayLoopSpacing.cardPaddingMax,
                        vertical = PayLoopSpacing.cardPaddingMin,
                    ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = relationship,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                if (duplicateCount != null) {
                    Surface(
                        shape = PayLoopExtraShapes.pill,
                        color = MaterialTheme.colorScheme.outlineVariant,
                    ) {
                        Text(
                            text = stringResource(R.string.all_person_duplicate_badge, duplicateCount),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = PayLoopTheme.extendedColors.onOutlineVariant,
                        )
                    }
                } else {
                    Text(
                        text = stringResource(R.string.all_person_total_label),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                val amountColor =
                    when (balanceColor) {
                        RecordDirection.RECEIVED -> PayLoopTheme.extendedColors.income
                        RecordDirection.SENT -> PayLoopTheme.extendedColors.expense
                    }
                Text(
                    text = totalAmountText,
                    style = MaterialTheme.typography.titleMedium,
                    color = amountColor,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AllPersonListItemPreview() {
    PayLoopTheme {
        AllPersonListItem(
            name = "박지훈",
            relationship = "대학 동기",
            totalAmountText = "₩350,000",
            balanceColor = RecordDirection.RECEIVED,
            onClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AllPersonListItemDuplicatePreview() {
    PayLoopTheme {
        AllPersonListItem(
            name = "최민호",
            relationship = "고모부",
            totalAmountText = "₩200,000",
            balanceColor = RecordDirection.RECEIVED,
            duplicateCount = 2,
            onClick = {},
        )
    }
}
