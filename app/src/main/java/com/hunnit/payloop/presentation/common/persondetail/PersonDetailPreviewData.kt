package com.hunnit.payloop.presentation.common.persondetail

import com.hunnit.payloop.domain.model.RecordDirection

fun samplePersonDetailRecords() =
    listOf(
        PersonRecordUiModel(
            id = "1",
            name = "민준 결혼식",
            subtitle = "2026.11.08",
            amountText = "₩100,000",
            direction = RecordDirection.RECEIVED,
            memo = "축하 전달 완료, 식사 같이 함",
        ),
        PersonRecordUiModel(
            id = "2",
            name = "지훈 모친상",
            subtitle = "2025.06.14",
            amountText = "₩100,000",
            direction = RecordDirection.SENT,
        ),
        PersonRecordUiModel(
            id = "3",
            name = "현우 돌잔치",
            subtitle = "2026.08.02",
            amountText = "₩50,000",
            direction = RecordDirection.RECEIVED,
        ),
        PersonRecordUiModel(
            id = "4",
            name = "아버지 칠순잔치",
            subtitle = "2026.09.20",
            amountText = "₩200,000",
            direction = RecordDirection.RECEIVED,
        ),
    )

internal fun samplePersonDetail() =
    PersonDetailUiModel(
        id = "1",
        name = "박지훈",
        relationship = "대학 동기",
        receivedTotalText = "₩350,000",
        sentTotalText = "₩100,000",
        records = samplePersonDetailRecords(),
    )
