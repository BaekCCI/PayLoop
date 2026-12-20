package com.hunnit.payloop.core.designsystem.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

/**
 * 하단에 쓰는 전체 너비 CTA 버튼.
 */
@Composable
fun ActionButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        shape = PayLoopExtraShapes.ctaButton,
        colors =
            ButtonDefaults.buttonColors(
                disabledContainerColor = MaterialTheme.colorScheme.outlineVariant,
                disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            ),
        contentPadding = PaddingValues(vertical = PayLoopSpacing.ctaButtonPaddingVertical),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleLarge,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ActionButtonPreview() {
    PayLoopTheme {
        ActionButton(label = "적용하기", onClick = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun ActionButtonDisabledPreview() {
    PayLoopTheme {
        ActionButton(label = "적용하기", onClick = {}, enabled = false)
    }
}
