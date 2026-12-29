package com.hunnit.payloop.presentation.received.recordadd

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.core.designsystem.component.ActionButton
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing

private val TopAppBarLeadingSize = 48.dp
private val ProgressTrackHeight = 3.dp
private val ProgressTrackWidth = 100.dp

@Composable
internal fun ReceivedRecordAddStepScaffold(
    progress: Float,
    onLeadingClick: () -> Unit,
    leadingIconRes: Int,
    leadingContentDescription: String,
    ctaLabel: String,
    ctaEnabled: Boolean,
    onCtaClick: () -> Unit,
    modifier: Modifier = Modifier,
    footer: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surfaceContainerLow),
    ) {
        ReceivedRecordAddTopAppBar(
            onLeadingClick = onLeadingClick,
            leadingIconRes = leadingIconRes,
            leadingContentDescription = leadingContentDescription,
        )
        ReceivedRecordAddStepProgress(
            progress = progress,
            modifier =
                Modifier
                    .padding(horizontal = PayLoopSpacing.screenMargin)
                    .padding(top = PayLoopSpacing.itemSpacing, bottom = PayLoopSpacing.itemSpacing),
        )
        Column(
            modifier =
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = PayLoopSpacing.screenMargin)
                    .padding(top = PayLoopSpacing.cardPaddingMax, bottom = PayLoopSpacing.sectionSpacingMax),
            verticalArrangement = Arrangement.spacedBy(PayLoopSpacing.sectionSpacingMax),
            content = content,
        )
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.navigationBars),
        ) {
            Column(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = PayLoopSpacing.screenMargin)
                        .padding(top = PayLoopSpacing.sectionSpacingMin, bottom = PayLoopSpacing.sectionSpacingMin),
            ) {
                ActionButton(label = ctaLabel, onClick = onCtaClick, enabled = ctaEnabled)
            }
            footer?.invoke()
        }
    }
}

@Composable
private fun ReceivedRecordAddTopAppBar(
    onLeadingClick: () -> Unit,
    leadingIconRes: Int,
    leadingContentDescription: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                .windowInsetsPadding(WindowInsets.statusBars)
                .height(PayLoopSpacing.topAppBarHeight)
                .padding(horizontal = PayLoopSpacing.screenMarginModal),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(
            onClick = onLeadingClick,
            modifier = Modifier.size(TopAppBarLeadingSize),
        ) {
            Icon(
                painter = painterResource(leadingIconRes),
                contentDescription = leadingContentDescription,
                tint = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Composable
private fun ReceivedRecordAddStepProgress(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier =
            modifier
                .width(ProgressTrackWidth)
                .height(ProgressTrackHeight)
                .clip(PayLoopExtraShapes.pill)
                .background(MaterialTheme.colorScheme.outlineVariant),
    ) {
        Box(
            modifier =
                Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(progress)
                    .clip(PayLoopExtraShapes.pill)
                    .background(MaterialTheme.colorScheme.primary),
        )
    }
}

@Composable
internal fun ReceivedRecordAddStepTitle(
    title: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = title,
        modifier = modifier.fillMaxWidth(),
        style = MaterialTheme.typography.headlineSmall,
        color = MaterialTheme.colorScheme.onSurface,
    )
}
