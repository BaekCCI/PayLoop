package com.hunnit.payloop.presentation.all.persondetail

import com.hunnit.payloop.presentation.all.AllPersonUiModel
import com.hunnit.payloop.presentation.all.AllRecordUiModel
import com.hunnit.payloop.presentation.all.RecordDirection

data class PersonDetailUiModel(
    val id: String,
    val name: String,
    val relationship: String,
    val receivedTotalText: String,
    val sentTotalText: String,
    val recommendedAmountText: String,
    val records: List<AllRecordUiModel>,
)

fun AllPersonUiModel.toPersonDetailUiModel(): PersonDetailUiModel =
    PersonDetailUiModel(
        id = id,
        name = name,
        relationship = relationship,
        receivedTotalText = if (balanceColor == RecordDirection.RECEIVED) totalAmountText else "₩0",
        sentTotalText = if (balanceColor == RecordDirection.SENT) totalAmountText else "₩0",
        recommendedAmountText = totalAmountText,
        records = samplePersonDetailRecords(),
    )
