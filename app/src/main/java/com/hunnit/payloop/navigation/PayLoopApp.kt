package com.hunnit.payloop.navigation

import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.hunnit.payloop.presentation.all.AllRoute
import com.hunnit.payloop.presentation.received.ReceivedHistoryRoute
import com.hunnit.payloop.presentation.sent.SentHistoryRoute
import com.hunnit.payloop.presentation.setting.SettingRoute
import kotlinx.serialization.serializer

@Composable
private fun rememberPayLoopBackStack(vararg elements: PayLoopKey): NavBackStack<PayLoopKey> =
    rememberSerializable(serializer = serializer()) {
        NavBackStack(*elements)
    }

@Composable
fun PayLoopApp() {
    var currentTab by rememberSerializable { mutableStateOf<PayLoopKey>(PayLoopKey.All) }

    val allBackStack = rememberPayLoopBackStack(PayLoopKey.All)
    val receivedBackStack = rememberPayLoopBackStack(PayLoopKey.ReceivedHistory)
    val sentBackStack = rememberPayLoopBackStack(PayLoopKey.SentHistory)
    val settingBackStack = rememberPayLoopBackStack(PayLoopKey.Setting)

    val currentBackStack =
        when (currentTab) {
            PayLoopKey.All -> allBackStack
            PayLoopKey.ReceivedHistory -> receivedBackStack
            PayLoopKey.SentHistory -> sentBackStack
            PayLoopKey.Setting -> settingBackStack
        }

    Scaffold(
        bottomBar = {
            PayLoopBottomBar(
                currentKey = currentTab,
                onTabSelected = { currentTab = it },
            )
        },
    ) { innerPadding ->
        val layoutDirection = LocalLayoutDirection.current
        NavDisplay(
            backStack = currentBackStack,
            modifier =
                Modifier.padding(
                    start = innerPadding.calculateStartPadding(layoutDirection),
                    end = innerPadding.calculateEndPadding(layoutDirection),
                    bottom = innerPadding.calculateBottomPadding(),
                ),
            onBack = { currentBackStack.removeLastOrNull() },
            entryProvider =
                entryProvider {
                    entry<PayLoopKey.All> { AllRoute() }
                    entry<PayLoopKey.ReceivedHistory> { ReceivedHistoryRoute() }
                    entry<PayLoopKey.SentHistory> { SentHistoryRoute() }
                    entry<PayLoopKey.Setting> { SettingRoute() }
                },
        )
    }
}
