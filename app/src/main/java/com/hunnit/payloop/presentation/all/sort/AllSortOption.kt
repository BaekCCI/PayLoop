package com.hunnit.payloop.presentation.all.sort

import com.hunnit.payloop.R

enum class AllSortOption(
    val labelRes: Int,
) {
    LATEST(R.string.all_sort_latest),
    OLDEST(R.string.all_sort_oldest),
    HIGHEST_AMOUNT(R.string.all_sort_highest_amount),
    LOWEST_AMOUNT(R.string.all_sort_lowest_amount),
}
