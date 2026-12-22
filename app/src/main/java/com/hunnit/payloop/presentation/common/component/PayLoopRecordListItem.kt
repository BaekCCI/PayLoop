package com.hunnit.payloop.presentation.common.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme
import com.hunnit.payloop.domain.model.RecordDirection

private val DirectionIconSize = 16.dp

@Composable
fun PayLoopRecordListItem(
    name: String,
    subtitle: String,
    amountText: String,
    direction: RecordDirection,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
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
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                val directionColor =
                    when (direction) {
                        RecordDirection.RECEIVED -> PayLoopTheme.extendedColors.income
                        RecordDirection.SENT -> PayLoopTheme.extendedColors.expense
                    }
                Text(
                    text = amountText,
                    modifier = Modifier.padding(end = 4.dp),
                    style = MaterialTheme.typography.titleMedium,
                    color = directionColor,
                )
                Icon(
                    painter =
                        painterResource(
                            when (direction) {
                                RecordDirection.RECEIVED -> R.drawable.ic_arrow_down
                                RecordDirection.SENT -> R.drawable.ic_arrow_up
                            },
                        ),
                    contentDescription = null,
                    modifier = Modifier.size(DirectionIconSize),
                    tint = directionColor,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PayLoopRecordListItemReceivedPreview() {
    PayLoopTheme {
        PayLoopRecordListItem(
            name = "박지훈",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩100,000",
            direction = RecordDirection.RECEIVED,
            onClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PayLoopRecordListItemSentPreview() {
    PayLoopTheme {
        PayLoopRecordListItem(
            name = "정하율",
            subtitle = "결혼식 · 2026.12.14",
            amountText = "₩100,000",
            direction = RecordDirection.SENT,
            onClick = {},
        )
    }
}
