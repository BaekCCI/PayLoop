package com.hunnit.payloop.presentation.received

data class ReceivedEventListItemUiModel(
    val id: String,
    val categoryLabel: String,
    val title: String,
    val totalAmount: Long,
    val guestCount: Int,
)

fun ReceivedEventUiModel.toListItemUiModel(): ReceivedEventListItemUiModel =
    ReceivedEventListItemUiModel(
        id = id,
        categoryLabel = categoryLabel,
        title = title,
        totalAmount = totalAmount,
        guestCount = guestCount,
    )
