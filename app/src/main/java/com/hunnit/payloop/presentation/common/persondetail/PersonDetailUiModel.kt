package com.hunnit.payloop.presentation.common.persondetail

import com.hunnit.payloop.domain.model.RecordDirection

data class PersonDetailUiModel(
    val id: String,
    val name: String,
    val relationship: String,
    val receivedTotalText: String,
    val sentTotalText: String,
    val records: List<PersonRecordUiModel>,
)

data class PersonRecordUiModel(
    val id: String,
    val name: String,
    val subtitle: String,
    val amountText: String,
    val direction: RecordDirection,
    val memo: String = "",
)
