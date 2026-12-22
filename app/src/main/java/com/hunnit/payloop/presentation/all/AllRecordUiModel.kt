package com.hunnit.payloop.presentation.all

import com.hunnit.payloop.domain.model.RecordDirection

data class AllRecordUiModel(
    val id: String,
    val name: String,
    val subtitle: String,
    val amountText: String,
    val direction: RecordDirection,
    val memo: String = "",
)
