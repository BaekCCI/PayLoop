package com.hunnit.payloop.presentation.all.persondetail

import com.hunnit.payloop.R
import com.hunnit.payloop.presentation.all.RecordDirection

enum class PersonHistoryFilter(
    val labelRes: Int,
) {
    ALL(R.string.all_filter_direction_all),
    RECEIVED(R.string.all_filter_direction_received),
    SENT(R.string.all_filter_direction_sent),
    ;

    fun matches(direction: RecordDirection): Boolean =
        when (this) {
            ALL -> true
            RECEIVED -> direction == RecordDirection.RECEIVED
            SENT -> direction == RecordDirection.SENT
        }
}
