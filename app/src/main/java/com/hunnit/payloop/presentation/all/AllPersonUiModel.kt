package com.hunnit.payloop.presentation.all

import com.hunnit.payloop.domain.model.RecordDirection

data class AllPersonUiModel(
    val id: String,
    val name: String,
    val relationship: String,
    val totalAmountText: String,
    val balanceColor: RecordDirection,
    val duplicateCount: Int? = null,
)
