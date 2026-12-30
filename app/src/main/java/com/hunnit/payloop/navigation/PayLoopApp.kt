package com.hunnit.payloop.navigation

import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.presentation.all.AllRoute
import com.hunnit.payloop.presentation.all.search.AllSearchRoute
import com.hunnit.payloop.presentation.common.persondetail.PersonDetailRoute
import com.hunnit.payloop.presentation.common.persondetail.PersonEditRoute
import com.hunnit.payloop.presentation.common.persondetail.RecordDetailRoute
import com.hunnit.payloop.presentation.common.persondetail.toRecordDetailUiModel
import com.hunnit.payloop.presentation.received.ReceivedHistoryRoute
import com.hunnit.payloop.presentation.received.eventcreate.ReceivedEventCreateRoute
import com.hunnit.payloop.presentation.received.eventcreate.ReceivedEventEditRoute
import com.hunnit.payloop.presentation.received.eventdetail.ReceivedEventDetailRoute
import com.hunnit.payloop.presentation.received.recordadd.ReceivedRecordAddRoute
import com.hunnit.payloop.presentation.received.recordadd.ReceivedRecordEditRoute
import com.hunnit.payloop.presentation.received.sampleReceivedEvents
import com.hunnit.payloop.presentation.received.search.ReceivedGuestSearchRoute
import com.hunnit.payloop.presentation.received.toListItemUiModel
import com.hunnit.payloop.presentation.received.toRecordDetailUiModel
import com.hunnit.payloop.presentation.sent.SentHistoryRoute
import com.hunnit.payloop.presentation.sent.recordadd.SentAddRecordRoute
import com.hunnit.payloop.presentation.sent.recordadd.SentRecordEditRoute
import com.hunnit.payloop.presentation.sent.sampleSentRecords
import com.hunnit.payloop.presentation.sent.toRecordDetailUiModel
import com.hunnit.payloop.presentation.setting.SettingRoute
import kotlinx.serialization.serializer

private const val BACK_TO_EXIT_INTERVAL_MS = 2000L

@Composable
private fun rememberPayLoopBackStack(vararg elements: PayLoopKey): NavBackStack<PayLoopKey> =
    rememberSerializable(serializer = serializer()) {
        NavBackStack(*elements)
    }

@Composable
fun PayLoopApp() {
    var currentTab by rememberSaveable { mutableStateOf(PayLoopTab.ALL) }
    var sentRecords by remember { mutableStateOf(sampleSentRecords()) }
    var receivedEvents by remember { mutableStateOf(sampleReceivedEvents()) }

    val allBackStack = rememberPayLoopBackStack(PayLoopKey.All)
    val receivedBackStack = rememberPayLoopBackStack(PayLoopKey.ReceivedHistory)
    val sentBackStack = rememberPayLoopBackStack(PayLoopKey.SentHistory)
    val settingBackStack = rememberPayLoopBackStack(PayLoopKey.Setting)

    val currentBackStack =
        when (currentTab) {
            PayLoopTab.ALL -> allBackStack
            PayLoopTab.RECEIVED_HISTORY -> receivedBackStack
            PayLoopTab.SENT_HISTORY -> sentBackStack
            PayLoopTab.SETTING -> settingBackStack
        }
    val isRootScreen = currentBackStack.lastOrNull() == currentTab.rootKey

    val activity = LocalActivity.current
    var lastBackPressedAt by remember { mutableLongStateOf(0L) }
    BackHandler(enabled = isRootScreen) {
        val now = System.currentTimeMillis()
        if (now - lastBackPressedAt <= BACK_TO_EXIT_INTERVAL_MS) {
            activity?.finish()
        } else {
            lastBackPressedAt = now
        }
    }

    Scaffold(
        bottomBar = {
            if (isRootScreen) {
                PayLoopBottomBar(
                    currentTab = currentTab,
                    onTabSelected = { currentTab = it },
                )
            }
        },
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
    ) { innerPadding ->
        NavDisplay(
            backStack = currentBackStack,
            modifier = Modifier.padding(innerPadding),
            onBack = { currentBackStack.removeLastOrNull() },
            entryProvider =
                entryProvider {
                    entry<PayLoopKey.All> { AllRoute(backStack = currentBackStack) }
                    entry<PayLoopKey.ReceivedHistory> {
                        ReceivedHistoryRoute(
                            events = receivedEvents.map { it.toListItemUiModel() },
                            onAddClick = { currentBackStack.add(PayLoopKey.ReceivedEventCreate) },
                            onEventClick = { currentBackStack.add(PayLoopKey.ReceivedEventDetail(it.id)) },
                        )
                    }
                    entry<PayLoopKey.SentHistory> {
                        SentHistoryRoute(
                            records = sentRecords,
                            onAddClick = { currentBackStack.add(PayLoopKey.SentAddRecord) },
                            onRecordClick = {
                                currentBackStack.add(
                                    PayLoopKey.RecordDetail(it.toRecordDetailUiModel(), showPersonSummary = false),
                                )
                            },
                        )
                    }
                    entry<PayLoopKey.Setting> { SettingRoute() }
                    entry<PayLoopKey.AllSearch> {
                        AllSearchRoute(onBackClick = { currentBackStack.removeLastOrNull() })
                    }
                    entry<PayLoopKey.PersonDetail> { key ->
                        PersonDetailRoute(
                            person = key.person,
                            onBackClick = { currentBackStack.removeLastOrNull() },
                            onEditClick = { currentBackStack.add(PayLoopKey.PersonEdit(key.person)) },
                            onRecordClick = { record ->
                                currentBackStack.add(
                                    PayLoopKey.RecordDetail(
                                        record = key.person.toRecordDetailUiModel(record),
                                        showPersonSummary = false,
                                    ),
                                )
                            },
                        )
                    }
                    entry<PayLoopKey.PersonEdit> { key ->
                        PersonEditRoute(
                            person = key.person,
                            onCloseClick = { currentBackStack.removeLastOrNull() },
                            onSaveClick = { currentBackStack.removeLastOrNull() },
                            onDeleteClick = {},
                        )
                    }
                    entry<PayLoopKey.RecordDetail> { key ->
                        RecordDetailRoute(
                            record = key.record,
                            onBackClick = { currentBackStack.removeLastOrNull() },
                            onEditClick = {
                                currentBackStack.add(
                                    PayLoopKey.RecordEdit(
                                        recordId = key.record.recordId,
                                        direction = key.record.direction,
                                        eventId = key.record.eventId,
                                    ),
                                )
                            },
                            onDeleteClick = { currentBackStack.removeLastOrNull() },
                            showPersonSummary = key.showPersonSummary,
                        )
                    }
                    entry<PayLoopKey.RecordEdit> { key ->
                        when (key.direction) {
                            RecordDirection.SENT -> {
                                val record = sentRecords.firstOrNull { it.id == key.recordId }
                                if (record != null) {
                                    SentRecordEditRoute(
                                        record = record,
                                        onCloseClick = { currentBackStack.removeLastOrNull() },
                                        onSaveClick = { updated ->
                                            sentRecords =
                                                sentRecords.map { if (it.id == updated.id) updated else it }
                                            repeat(2) { currentBackStack.removeLastOrNull() }
                                        },
                                    )
                                }
                            }
                            RecordDirection.RECEIVED -> {
                                val event = receivedEvents.firstOrNull { it.id == key.eventId }
                                val record = event?.records?.firstOrNull { it.id == key.recordId }
                                if (event != null && record != null) {
                                    ReceivedRecordEditRoute(
                                        record = record,
                                        onCloseClick = { currentBackStack.removeLastOrNull() },
                                        onSaveClick = { updated ->
                                            receivedEvents =
                                                receivedEvents.map { current ->
                                                    if (current.id == event.id) {
                                                        current.copy(
                                                            records =
                                                                current.records.map {
                                                                    if (it.id == updated.id) updated else it
                                                                },
                                                        )
                                                    } else {
                                                        current
                                                    }
                                                }
                                            repeat(2) { currentBackStack.removeLastOrNull() }
                                        },
                                    )
                                }
                            }
                        }
                    }
                    entry<PayLoopKey.SentAddRecord> {
                        SentAddRecordRoute(
                            onCloseClick = { currentBackStack.removeLastOrNull() },
                            onSaveClick = { newRecord ->
                                sentRecords = listOf(newRecord) + sentRecords
                                currentBackStack.removeLastOrNull()
                            },
                        )
                    }
                    entry<PayLoopKey.ReceivedEventCreate> {
                        ReceivedEventCreateRoute(
                            onCloseClick = { currentBackStack.removeLastOrNull() },
                            onCreateClick = { newEvent ->
                                receivedEvents = listOf(newEvent) + receivedEvents
                                currentBackStack.removeLastOrNull()
                            },
                        )
                    }
                    entry<PayLoopKey.ReceivedEventDetail> { key ->
                        val event = receivedEvents.firstOrNull { it.id == key.eventId }
                        if (event != null) {
                            ReceivedEventDetailRoute(
                                event = event,
                                onBackClick = { currentBackStack.removeLastOrNull() },
                                onAddRecordClick = { currentBackStack.add(PayLoopKey.ReceivedRecordAdd(event.id)) },
                                onRecordClick = { record ->
                                    currentBackStack.add(
                                        PayLoopKey.RecordDetail(
                                            record = record.toRecordDetailUiModel(event),
                                            showPersonSummary = false,
                                        ),
                                    )
                                },
                                onSearchClick = { currentBackStack.add(PayLoopKey.ReceivedGuestSearch(event.id)) },
                                onEditClick = { currentBackStack.add(PayLoopKey.ReceivedEventEdit(event.id)) },
                                onDeleteClick = {
                                    receivedEvents = receivedEvents.filterNot { it.id == event.id }
                                    currentBackStack.removeLastOrNull()
                                },
                            )
                        }
                    }
                    entry<PayLoopKey.ReceivedEventEdit> { key ->
                        val event = receivedEvents.firstOrNull { it.id == key.eventId }
                        if (event != null) {
                            ReceivedEventEditRoute(
                                event = event,
                                onCloseClick = { currentBackStack.removeLastOrNull() },
                                onSaveClick = { updatedEvent ->
                                    receivedEvents =
                                        receivedEvents.map {
                                            if (it.id == updatedEvent.id) updatedEvent else it
                                        }
                                    currentBackStack.removeLastOrNull()
                                },
                            )
                        }
                    }
                    entry<PayLoopKey.ReceivedGuestSearch> { key ->
                        val event = receivedEvents.firstOrNull { it.id == key.eventId }
                        if (event != null) {
                            ReceivedGuestSearchRoute(
                                records = event.records,
                                onBackClick = { currentBackStack.removeLastOrNull() },
                                onRecordClick = { record ->
                                    currentBackStack.add(
                                        PayLoopKey.RecordDetail(
                                            record = record.toRecordDetailUiModel(event),
                                            showPersonSummary = false,
                                        ),
                                    )
                                },
                            )
                        }
                    }
                    entry<PayLoopKey.ReceivedRecordAdd> { key ->
                        ReceivedRecordAddRoute(
                            onCloseClick = { currentBackStack.removeLastOrNull() },
                            onSaveClick = { newRecord ->
                                receivedEvents =
                                    receivedEvents.map { event ->
                                        if (event.id == key.eventId) {
                                            event.copy(records = listOf(newRecord) + event.records)
                                        } else {
                                            event
                                        }
                                    }
                                currentBackStack.removeLastOrNull()
                            },
                        )
                    }
                },
        )
    }
}
