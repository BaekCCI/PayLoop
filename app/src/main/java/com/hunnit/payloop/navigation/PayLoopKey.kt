package com.hunnit.payloop.navigation

import androidx.navigation3.runtime.NavKey
import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.presentation.common.persondetail.PersonDetailUiModel
import com.hunnit.payloop.presentation.common.persondetail.RecordDetailUiModel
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

    @Serializable
    data object AllSearch : PayLoopKey

    @Serializable
    data class PersonDetail(
        val person: PersonDetailUiModel,
    ) : PayLoopKey

    @Serializable
    data class PersonEdit(
        val person: PersonDetailUiModel,
    ) : PayLoopKey

    @Serializable
    data class RecordDetail(
        val record: RecordDetailUiModel,
        val showPersonSummary: Boolean = true,
    ) : PayLoopKey

    @Serializable
    data class RecordEdit(
        val recordId: String,
        val direction: RecordDirection,
        val eventId: String? = null,
    ) : PayLoopKey

    @Serializable
    data object SentAddRecord : PayLoopKey

    @Serializable
    data object ReceivedEventCreate : PayLoopKey

    @Serializable
    data class ReceivedEventDetail(
        val eventId: String,
    ) : PayLoopKey

    @Serializable
    data class ReceivedEventEdit(
        val eventId: String,
    ) : PayLoopKey

    @Serializable
    data class ReceivedRecordAdd(
        val eventId: String,
    ) : PayLoopKey

    @Serializable
    data class ReceivedGuestSearch(
        val eventId: String,
    ) : PayLoopKey
}
