package com.hunnit.payloop.presentation.common.persondetail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.component.ActionButton
import com.hunnit.payloop.core.designsystem.theme.PayLoopShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

private val FieldLabelSpacing = 8.dp
private val TopAppBarTrailingSpacerSize = 48.dp

@Composable
fun PersonEditRoute(
    person: PersonDetailUiModel,
    onCloseClick: () -> Unit,
    onSaveClick: () -> Unit,
    onDeleteClick: () -> Unit,
) {
    PersonEditScreen(
        person = person,
        onCloseClick = onCloseClick,
        onSaveClick = onSaveClick,
        onDeleteClick = onDeleteClick,
    )
}

@Composable
fun PersonEditScreen(
    person: PersonDetailUiModel,
    onCloseClick: () -> Unit,
    onSaveClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var name by remember(person) { mutableStateOf(person.name) }
    var relationship by remember(person) { mutableStateOf(person.relationship) }

    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surfaceContainerLow),
    ) {
        PersonEditTopAppBar(onCloseClick = onCloseClick)
        Column(
            modifier =
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = PayLoopSpacing.screenMargin)
                    .padding(top = PayLoopSpacing.cardPaddingMin),
            verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMax),
        ) {
            PersonEditField(
                label = stringResource(R.string.person_edit_name_label),
                value = name,
                onValueChange = { name = it },
                placeholder = stringResource(R.string.person_edit_name_placeholder),
            )
            PersonEditField(
                label = stringResource(R.string.person_edit_relationship_label),
                value = relationship,
                onValueChange = { relationship = it },
                placeholder = stringResource(R.string.person_edit_relationship_placeholder),
            )
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .padding(horizontal = PayLoopSpacing.screenMargin)
                    .padding(top = PayLoopSpacing.sectionSpacingMin, bottom = PayLoopSpacing.sectionSpacingMin),
            verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.itemSpacing),
        ) {
            ActionButton(label = stringResource(R.string.person_edit_save), onClick = onSaveClick)
            Text(
                text = stringResource(R.string.person_edit_delete),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.error,
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onDeleteClick)
                        .padding(vertical = PayLoopSpacing.cardPaddingMin),
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun PersonEditTopAppBar(
    onCloseClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars)
                .height(PayLoopSpacing.topAppBarHeight)
                .padding(horizontal = PayLoopSpacing.screenMarginModal),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onCloseClick) {
            Icon(
                painter = painterResource(R.drawable.ic_close),
                contentDescription = stringResource(R.string.cd_close),
                tint = MaterialTheme.colorScheme.onSurface,
            )
        }
        Text(
            text = stringResource(R.string.person_edit_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center,
        )
        Box(modifier = Modifier.size(TopAppBarTrailingSpacerSize))
    }
}

@Composable
private fun PersonEditField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(FieldLabelSpacing),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Bold,
        )
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.surfaceContainerHighest,
                        shape = PayLoopShapes.small,
                    ).padding(
                        horizontal = PayLoopSpacing.inputFieldPaddingHorizontal,
                        vertical = PayLoopSpacing.inputFieldPaddingVertical,
                    ),
        ) {
            if (value.isEmpty()) {
                Text(
                    text = placeholder,
                    style = MaterialTheme.typography.bodyLarge,
                    color = PayLoopTheme.extendedColors.placeholder,
                )
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                textStyle =
                    MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onSurface,
                    ),
                singleLine = true,
            )
        }
    }
}

private fun sampleEditPerson() =
    PersonDetailUiModel(
        id = "1",
        name = "최민호",
        relationship = "",
        receivedTotalText = "₩0",
        sentTotalText = "₩0",
        records = emptyList(),
    )

@Preview(showBackground = true)
@Composable
private fun PersonEditScreenPreview() {
    PayLoopTheme {
        PersonEditScreen(
            person = sampleEditPerson(),
            onCloseClick = {},
            onSaveClick = {},
            onDeleteClick = {},
        )
    }
}
