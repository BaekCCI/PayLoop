package com.hunnit.payloop.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

@Composable
fun PayLoopSegmentedControl(
    segments: List<String>,
    selectedIndex: Int,
    onSegmentSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                    shape = PayLoopExtraShapes.pill,
                ).padding(4.dp)
                .selectableGroup(),
    ) {
        segments.forEachIndexed { index, segment ->
            val selected = index == selectedIndex
            Box(
                modifier =
                    Modifier
                        .weight(1f)
                        .background(
                            color =
                                if (selected) {
                                    MaterialTheme.colorScheme.inverseSurface
                                } else {
                                    MaterialTheme.colorScheme.surfaceContainerHighest
                                },
                            shape = PayLoopExtraShapes.pill,
                        ).clip(PayLoopExtraShapes.pill)
                        .selectable(
                            selected = selected,
                            onClick = { onSegmentSelected(index) },
                            role = Role.Tab,
                        ).padding(vertical = 10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = segment,
                    style = MaterialTheme.typography.titleMedium,
                    color =
                        if (selected) {
                            MaterialTheme.colorScheme.inverseOnSurface
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PayLoopSegmentedControlPreview() {
    PayLoopTheme {
        PayLoopSegmentedControl(
            segments = listOf("전체 기록", "사람별"),
            selectedIndex = 0,
            onSegmentSelected = {},
        )
    }
}
