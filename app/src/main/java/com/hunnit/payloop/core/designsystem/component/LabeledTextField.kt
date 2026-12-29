package com.hunnit.payloop.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.core.designsystem.theme.PayLoopShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

private val FieldLabelSpacing = 8.dp
private val TextFieldBorderWidth = 1.dp

/**
 * 라벨 + 보더가 있는 입력 필드. 포커스되면 보더 색상이 primary로 바뀐다.
 */
@Composable
fun LabeledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    label: String?,
    modifier: Modifier = Modifier,
    minHeight: Dp = 0.dp,
    singleLine: Boolean = true,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val borderColor = if (isFocused) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline

    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(FieldLabelSpacing)) {
        if (label != null) {
            FieldLabel(label)
        }
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .heightIn(min = minHeight)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceContainerHighest,
                        shape = PayLoopShapes.small,
                    ).border(
                        width = TextFieldBorderWidth,
                        color = borderColor,
                        shape = PayLoopShapes.small,
                    ).padding(
                        horizontal = PayLoopSpacing.inputFieldPaddingHorizontal,
                        vertical = PayLoopSpacing.inputFieldPaddingVertical,
                    ),
            contentAlignment = if (singleLine) Alignment.CenterStart else Alignment.TopStart,
        ) {
            Text(
                text = placeholder,
                modifier = Modifier.alpha(if (value.isEmpty()) 1f else 0f),
                style = MaterialTheme.typography.bodyLarge,
                color = PayLoopTheme.extendedColors.placeholder,
            )
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                textStyle =
                    MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onSurface,
                    ),
                singleLine = singleLine,
                interactionSource = interactionSource,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LabeledTextFieldPreview() {
    PayLoopTheme {
        LabeledTextField(
            value = "",
            onValueChange = {},
            placeholder = "이름을 입력하세요",
            label = "이름",
        )
    }
}
