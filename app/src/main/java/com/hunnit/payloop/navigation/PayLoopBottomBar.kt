package com.hunnit.payloop.navigation

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.hunnit.payloop.R
import com.hunnit.payloop.core.designsystem.theme.PayLoopExtraShapes
import com.hunnit.payloop.core.designsystem.theme.PayLoopTheme

private val TabIconSize = 24.dp

private data class PayLoopTabItem(
    val tab: PayLoopTab,
    val labelRes: Int,
    val iconRes: Int,
)

private val tabs =
    listOf(
        PayLoopTabItem(PayLoopTab.ALL, R.string.tab_all, R.drawable.ic_all),
        PayLoopTabItem(PayLoopTab.RECEIVED_HISTORY, R.string.tab_received_history, R.drawable.ic_income),
        PayLoopTabItem(PayLoopTab.SENT_HISTORY, R.string.tab_sent_history, R.drawable.ic_expense),
        PayLoopTabItem(PayLoopTab.SETTING, R.string.tab_setting, R.drawable.ic_setting),
    )

@Composable
fun PayLoopBottomBar(
    currentTab: PayLoopTab,
    onTabSelected: (PayLoopTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationBar(
        modifier = modifier.clip(PayLoopExtraShapes.bottomSheetTop),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        tabs.forEach { tabItem ->
            val selected = currentTab == tabItem.tab
            val tabContentColor =
                if (selected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            NavigationBarItem(
                selected = selected,
                onClick = { onTabSelected(tabItem.tab) },
                icon = {
                    Icon(
                        painter = painterResource(tabItem.iconRes),
                        contentDescription = null,
                        modifier = Modifier.size(TabIconSize),
                        tint = tabContentColor,
                    )
                },
                label = {
                    Text(
                        text = stringResource(tabItem.labelRes),
                        color = tabContentColor,
                    )
                },
                colors =
                    NavigationBarItemDefaults.colors(
                        indicatorColor = Color.Transparent,
                    ),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PayLoopBottomBarPreview() {
    PayLoopTheme {
        PayLoopBottomBar(
            currentTab = PayLoopTab.ALL,
            onTabSelected = {},
        )
    }
}
