package com.hunnit.payloop.presentation.received.recordadd

data class ReceivedPersonUiModel(
    val id: String,
    val name: String,
    val relationship: String,
    val recentRecordText: String,
    val recommendedAmount: Long,
)

internal fun sampleReceivedPeople() =
    listOf(
        ReceivedPersonUiModel(
            id = "p1",
            name = "박지훈",
            relationship = "대학 동기",
            recentRecordText = "2025.03 돌잔치 ₩100,000",
            recommendedAmount = 100_000,
        ),
        ReceivedPersonUiModel(
            id = "p2",
            name = "이서연",
            relationship = "회사 동료",
            recentRecordText = "2025.06 결혼식 ₩50,000",
            recommendedAmount = 50_000,
        ),
        ReceivedPersonUiModel(
            id = "p3",
            name = "최민호",
            relationship = "고모부",
            recentRecordText = "2024.12 돌잔치 ₩100,000",
            recommendedAmount = 100_000,
        ),
    )
