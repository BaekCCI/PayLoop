package com.hunnit.payloop.navigation

enum class PayLoopTab(
    val rootKey: PayLoopKey,
) {
    ALL(PayLoopKey.All),
    RECEIVED_HISTORY(PayLoopKey.ReceivedHistory),
    SENT_HISTORY(PayLoopKey.SentHistory),
    SETTING(PayLoopKey.Setting),
}
