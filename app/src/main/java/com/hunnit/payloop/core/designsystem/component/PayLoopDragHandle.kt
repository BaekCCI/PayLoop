package com.hunnit.payloop.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSheetSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

/**
 * 바텀시트 상단에 쓰는 드래그 핸들.
 */
@Composable
fun PayLoopDragHandle(modifier: Modifier = Modifier) {
    Box(
        modifier =
            modifier
                .padding(vertical = PayLoopSheetSpacing.dragHandleVerticalMargin)
                .size(width = PayLoopSheetSpacing.dragHandleWidth, height = PayLoopSheetSpacing.dragHandleHeight)
                .background(color = MaterialTheme.colorScheme.outlineVariant, shape = PayLoopExtraShapes.pill),
    )
}

@Preview(showBackground = true)
@Composable
private fun PayLoopDragHandlePreview() {
    PayLoopTheme {
        PayLoopDragHandle()
    }
}
