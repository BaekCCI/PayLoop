package com.hunnit.payloop.presentation.received

import com.hunnit.payloop.R

enum class ReceivedEventCategory(
    val labelRes: Int,
) {
    WEDDING(R.string.received_event_category_wedding),
    FIRST_BIRTHDAY(R.string.received_event_category_first_birthday),
    SEVENTIETH_BIRTHDAY(R.string.received_event_category_seventieth_birthday),
    FUNERAL(R.string.received_event_category_funeral),
    OTHER(R.string.received_event_category_other),
    CUSTOM(R.string.received_event_category_custom),
}
