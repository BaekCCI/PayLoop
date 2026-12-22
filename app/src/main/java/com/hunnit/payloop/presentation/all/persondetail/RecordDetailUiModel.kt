package com.hunnit.payloop.presentation.all.persondetail

import com.hunnit.payloop.presentation.all.AllRecordUiModel
import com.hunnit.payloop.presentation.all.RecordDirection

data class RecordDetailUiModel(
    val recordId: String,
    val personName: String,
    val personRelationship: String,
    val direction: RecordDirection,
    val amountText: String,
    val dateText: String,
    val eventLabel: String,
    val memo: String,
    val personReceivedTotalText: String,
    val personSentTotalText: String,
    val personRecordCount: Int,
)

fun PersonDetailUiModel.toRecordDetailUiModel(record: AllRecordUiModel): RecordDetailUiModel =
    RecordDetailUiModel(
        recordId = record.id,
        personName = name,
        personRelationship = relationship,
        direction = record.direction,
        amountText = record.amountText,
        dateText = record.subtitle,
        eventLabel = record.name,
        memo = record.memo,
        personReceivedTotalText = receivedTotalText,
        personSentTotalText = sentTotalText,
        personRecordCount = records.size,
    )
