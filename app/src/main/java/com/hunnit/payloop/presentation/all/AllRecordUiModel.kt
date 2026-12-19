package com.hunnit.payloop.presentation.all

data class AllRecordUiModel(
    val id: String,
    val name: String,
    val subtitle: String,
    val amountText: String,
    val direction: RecordDirection,
)

enum class RecordDirection {
    RECEIVED,
    SENT,
}
