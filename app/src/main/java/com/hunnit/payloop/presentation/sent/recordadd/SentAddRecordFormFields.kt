package com.hunnit.payloop.presentation.sent.recordadd

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing

@Composable
internal fun SentAddRecordChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    role: Role = Role.Button,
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
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) MaterialTheme.colorScheme.inverseOnSurface else MaterialTheme.colorScheme.onSurface,
            modifier =
                Modifier.padding(
                    horizontal = PayLoopSpacing.compactButtonPaddingHorizontal,
                    vertical = PayLoopSpacing.compactButtonPaddingVertical,
                ),
        )
    }
}
