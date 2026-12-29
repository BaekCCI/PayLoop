package com.hunnit.payloop.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopSpacing
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

private val TopAppBarEdgePadding = 6.dp

@Composable
fun PayLoopBackTopAppBar(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    backgroundColor: Color = MaterialTheme.colorScheme.surfaceContainerLow,
    trailingContent: @Composable () -> Unit = {},
) {
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .background(backgroundColor)
                .windowInsetsPadding(WindowInsets.statusBars)
                .height(PayLoopSpacing.topAppBarHeight)
                .padding(horizontal = TopAppBarEdgePadding),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                painter = painterResource(R.drawable.ic_chevron_left),
                contentDescription = stringResource(R.string.cd_back),
                tint = MaterialTheme.colorScheme.onSurface,
            )
        }
        if (title != null) {
            Text(
                text = title,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        trailingContent()
    }
}

@Preview(showBackground = true)
@Composable
private fun PayLoopBackTopAppBarPreview() {
    PayLoopTheme {
        PayLoopBackTopAppBar(onBackClick = {}, title = "제목")
    }
}

@Preview(showBackground = true)
@Composable
private fun PayLoopBackTopAppBarNoTitlePreview() {
    PayLoopTheme {
        PayLoopBackTopAppBar(onBackClick = {})
    }
}
