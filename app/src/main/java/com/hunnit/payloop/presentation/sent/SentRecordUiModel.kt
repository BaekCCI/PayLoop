package com.hunnit.payloop.presentation.sent

import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.presentation.common.persondetail.RecordDetailUiModel

data class SentRecordUiModel(
    val id: String,
    val name: String,
    val subtitle: String,
    val amountText: String,
)

fun SentRecordUiModel.toRecordDetailUiModel(): RecordDetailUiModel =
    RecordDetailUiModel(
        recordId = id,
        personName = name,
        personRelationship = "",
        direction = RecordDirection.SENT,
        amountText = amountText,
        dateText = subtitle,
        eventLabel = "",
        memo = "",
        personReceivedTotalText = "₩0",
        personSentTotalText = "₩0",
        personRecordCount = 0,
    )
