package com.hunnit.payloop.core.designsystem.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

/**
 * 입력 필드 위에 붙는 라벨 텍스트.
 */
@Composable
fun FieldLabel(
    label: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = label,
        modifier = modifier,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontWeight = FontWeight.Bold,
    )
}

@Preview(showBackground = true)
@Composable
private fun FieldLabelPreview() {
    PayLoopTheme {
        FieldLabel(label = "이름")
    }
}
