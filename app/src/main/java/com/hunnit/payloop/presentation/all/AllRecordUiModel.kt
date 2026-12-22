package com.hunnit.payloop.presentation.all

import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.presentation.common.persondetail.RecordDetailUiModel

data class AllRecordUiModel(
    val id: String,
    val name: String,
    val subtitle: String,
    val amountText: String,
    val direction: RecordDirection,
    val memo: String = "",
)

fun AllRecordUiModel.toRecordDetailUiModel(): RecordDetailUiModel =
    RecordDetailUiModel(
        recordId = id,
        personName = name,
        personRelationship = "",
        direction = direction,
        amountText = amountText,
        dateText = subtitle,
        eventLabel = "",
        memo = memo,
        personReceivedTotalText = "₩0",
        personSentTotalText = "₩0",
        personRecordCount = 0,
    )
