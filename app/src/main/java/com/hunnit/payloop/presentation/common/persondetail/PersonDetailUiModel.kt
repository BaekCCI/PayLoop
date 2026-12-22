package com.hunnit.payloop.presentation.common.persondetail

import com.hunnit.payloop.domain.model.RecordDirection
import kotlinx.serialization.Serializable

@Serializable
data class PersonDetailUiModel(
    val id: String,
    val name: String,
    val relationship: String,
    val receivedTotalText: String,
    val sentTotalText: String,
    val records: List<PersonRecordUiModel>,
)

@Serializable
data class PersonRecordUiModel(
    val id: String,
    val name: String,
    val subtitle: String,
    val amountText: String,
    val direction: RecordDirection,
    val memo: String = "",
)
