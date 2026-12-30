package com.hunnit.payloop.presentation.received

import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.presentation.common.persondetail.RecordDetailUiModel

fun ReceivedEventRecordUiModel.toRecordDetailUiModel(event: ReceivedEventUiModel): RecordDetailUiModel =
    RecordDetailUiModel(
        recordId = id,
        personName = name,
        personRelationship = relationship,
        direction = RecordDirection.RECEIVED,
        amountText = "₩%,d".format(amount),
        dateText = event.dateText,
        eventLabel = event.title,
        memo = "",
        personReceivedTotalText = "₩0",
        personSentTotalText = "₩0",
        personRecordCount = 0,
        eventId = event.id,
    )
