package com.hunnit.payloop.presentation.received

data class ReceivedEventUiModel(
    val id: String,
    val categoryLabel: String,
    val title: String,
    val dateText: String,
    val records: List<ReceivedEventRecordUiModel> = emptyList(),
)

data class ReceivedEventRecordUiModel(
    val id: String,
    val name: String,
    val relationship: String,
    val amount: Long,
    val memo: String = "",
)

val ReceivedEventUiModel.totalAmount: Long
    get() = records.sumOf { it.amount }

val ReceivedEventUiModel.guestCount: Int
    get() = records.size
