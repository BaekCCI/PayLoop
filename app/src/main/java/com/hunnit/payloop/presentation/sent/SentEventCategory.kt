package com.hunnit.payloop.presentation.sent

import com.hunnit.payloop.R

enum class SentEventCategory(
    val labelRes: Int,
) {
    WEDDING(R.string.sent_add_category_wedding),
    FIRST_BIRTHDAY(R.string.sent_add_category_first_birthday),
    SEVENTIETH_BIRTHDAY(R.string.sent_add_category_seventieth_birthday),
    FUNERAL(R.string.sent_add_category_funeral),
    OTHER(R.string.sent_add_category_other),
    CUSTOM(R.string.sent_add_category_custom),
}
