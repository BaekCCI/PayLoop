package com.hunnit.payloop.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.hunnit.payloop.R

private data class PayLoopTab(
    val key: PayLoopKey,
    val labelRes: Int,
    val iconRes: Int,
)

private val tabs =
    listOf(
        PayLoopTab(PayLoopKey.All, R.string.tab_all, R.drawable.ic_all),
        PayLoopTab(PayLoopKey.ReceivedHistory, R.string.tab_received_history, R.drawable.ic_income),
        PayLoopTab(PayLoopKey.SentHistory, R.string.tab_sent_history, R.drawable.ic_expense),
        PayLoopTab(PayLoopKey.Setting, R.string.tab_setting, R.drawable.ic_setting),
    )

@Composable
fun PayLoopBottomBar(
    currentKey: PayLoopKey,
    onTabSelected: (PayLoopKey) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationBar(modifier = modifier) {
        tabs.forEach { tab ->
            val selected = currentKey == tab.key
            NavigationBarItem(
                selected = currentKey == tab.key,
                onClick = { onTabSelected(tab.key) },
                icon = {
                    Icon(
                        painter = painterResource(tab.iconRes),
                        contentDescription = null,
                        tint =
                            if (selected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                    )
                },
                label = { Text(text = stringResource(tab.labelRes)) },
                colors =
                    NavigationBarItemDefaults.colors(
                        indicatorColor = Color.Transparent,
                    ),
            )
        }
    }
}
