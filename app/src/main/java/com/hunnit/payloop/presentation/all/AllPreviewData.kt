package com.hunnit.payloop.presentation.all

import com.hunnit.payloop.domain.model.RecordDirection

internal fun sampleAllRecords() =
    listOf(
        AllRecordUiModel(
            id = "1",
            name = "박지훈",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩100,000",
            direction = RecordDirection.RECEIVED,
        ),
        AllRecordUiModel(
            id = "2",
            name = "정하율",
            subtitle = "결혼식 · 2026.12.14",
            amountText = "₩100,000",
            direction = RecordDirection.SENT,
        ),
        AllRecordUiModel(
            id = "3",
            name = "이서연",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩50,000",
            direction = RecordDirection.RECEIVED,
        ),
        AllRecordUiModel(
            id = "4",
            name = "윤서아",
            subtitle = "돌잔치 · 2026.11.30",
            amountText = "₩50,000",
            direction = RecordDirection.SENT,
        ),
        AllRecordUiModel(
            id = "5",
            name = "최민호 · 수진",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩200,000",
            direction = RecordDirection.RECEIVED,
        ),
        AllRecordUiModel(
            id = "6",
            name = "박지훈",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩100,000",
            direction = RecordDirection.RECEIVED,
        ),
        AllRecordUiModel(
            id = "7",
            name = "정하율",
            subtitle = "결혼식 · 2026.12.14",
            amountText = "₩100,000",
            direction = RecordDirection.SENT,
        ),
        AllRecordUiModel(
            id = "8",
            name = "이서연",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩50,000",
            direction = RecordDirection.RECEIVED,
        ),
        AllRecordUiModel(
            id = "9",
            name = "윤서아",
            subtitle = "돌잔치 · 2026.11.30",
            amountText = "₩50,000",
            direction = RecordDirection.SENT,
        ),
        AllRecordUiModel(
            id = "10",
            name = "최민호 · 수진",
            subtitle = "민준 결혼식 · 2026.11.08",
            amountText = "₩200,000",
            direction = RecordDirection.RECEIVED,
        ),
    )

internal fun sampleAllPeople() =
    listOf(
        AllPersonUiModel(
            id = "1",
            name = "박지훈",
            relationship = "대학 동기",
            totalAmountText = "₩350,000",
            balanceColor = RecordDirection.RECEIVED,
        ),
        AllPersonUiModel(
            id = "2",
            name = "이서연",
            relationship = "회사 동료",
            totalAmountText = "₩50,000",
            balanceColor = RecordDirection.SENT,
        ),
        AllPersonUiModel(
            id = "3",
            name = "최민호",
            relationship = "고모부",
            totalAmountText = "₩200,000",
            balanceColor = RecordDirection.RECEIVED,
            duplicateCount = 2,
        ),
        AllPersonUiModel(
            id = "4",
            name = "김하은",
            relationship = "사촌",
            totalAmountText = "₩100,000",
            balanceColor = RecordDirection.RECEIVED,
        ),
        AllPersonUiModel(
            id = "5",
            name = "정하율",
            relationship = "친구",
            totalAmountText = "₩100,000",
            balanceColor = RecordDirection.RECEIVED,
        ),
    )
