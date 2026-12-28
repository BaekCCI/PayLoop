package com.hunnit.payloop.presentation.received.eventdetail

import com.hunnit.payloop.R
import com.hunnit.payloop.presentation.received.ReceivedEventRecordUiModel

enum class ReceivedGuestSortOption(
    val labelRes: Int,
) {
    DEFAULT(R.string.received_guest_sort_default),
    HIGHEST_AMOUNT(R.string.received_guest_sort_highest_amount),
    LOWEST_AMOUNT(R.string.received_guest_sort_lowest_amount),
    NAME_ASC(R.string.received_guest_sort_name_asc),
    NAME_DESC(R.string.received_guest_sort_name_desc),
}

internal fun List<ReceivedEventRecordUiModel>.sortedByGuestOption(
    option: ReceivedGuestSortOption,
): List<ReceivedEventRecordUiModel> =
    when (option) {
        ReceivedGuestSortOption.DEFAULT -> this
        ReceivedGuestSortOption.HIGHEST_AMOUNT -> sortedByDescending { it.amount }
        ReceivedGuestSortOption.LOWEST_AMOUNT -> sortedBy { it.amount }
        ReceivedGuestSortOption.NAME_ASC -> sortedBy { it.name }
        ReceivedGuestSortOption.NAME_DESC -> sortedByDescending { it.name }
    }
