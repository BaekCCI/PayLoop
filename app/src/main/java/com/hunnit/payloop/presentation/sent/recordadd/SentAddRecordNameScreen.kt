package com.hunnit.payloop.presentation.sent.recordadd

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.component.LabeledTextField
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

@Composable
internal fun SentAddRecordNameScreen(
    name: String,
    onNameChange: (String) -> Unit,
    relationship: String,
    onRelationshipChange: (String) -> Unit,
    progress: Float,
    onCloseClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SentAddRecordStepScaffold(
        progress = progress,
        onLeadingClick = onCloseClick,
        leadingIconRes = R.drawable.ic_close,
        leadingContentDescription = stringResource(R.string.cd_close),
        ctaLabel = stringResource(R.string.sent_add_next),
        ctaEnabled = name.isNotBlank(),
        onCtaClick = onNextClick,
        modifier = modifier,
    ) {
        SentAddRecordStepTitle(stringResource(R.string.sent_add_step_name_title))
        LabeledTextField(
            value = name,
            onValueChange = onNameChange,
            placeholder = stringResource(R.string.sent_add_name_placeholder),
            label = stringResource(R.string.sent_add_name_label),
        )
        LabeledTextField(
            value = relationship,
            onValueChange = onRelationshipChange,
            placeholder = stringResource(R.string.sent_add_relationship_placeholder),
            label = stringResource(R.string.sent_add_relationship_label),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SentAddRecordNameScreenPreview() {
    PayLoopTheme {
        SentAddRecordNameScreen(
            name = "",
            onNameChange = {},
            relationship = "",
            onRelationshipChange = {},
            progress = 1 / 3f,
            onCloseClick = {},
            onNextClick = {},
        )
    }
}
