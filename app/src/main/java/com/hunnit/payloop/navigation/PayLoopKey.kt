package com.hunnit.payloop.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface PayLoopKey : NavKey {
    @Serializable
    data object All : PayLoopKey

    @Serializable
    data object ReceivedHistory : PayLoopKey

    @Serializable
    data object SentHistory : PayLoopKey

    @Serializable
    data object Setting : PayLoopKey
}
