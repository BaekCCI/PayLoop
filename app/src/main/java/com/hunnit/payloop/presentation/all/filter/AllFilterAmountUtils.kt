package com.hunnit.payloop.presentation.all.filter

import com.hunnit.payloop.R
import com.hunnit.payloop.domain.model.RecordDirection
import kotlin.math.roundToLong

internal const val AMOUNT_RANGE_MIN = 0f

internal fun Long?.toRangeStart(): Float = this?.toFloat() ?: AMOUNT_RANGE_MIN

internal fun Long?.toRangeEnd(amountRangeMax: Long): Float = this?.toFloat() ?: amountRangeMax.toFloat()

internal fun formatAmountRangeBound(
    value: Float,
    amountRangeMax: Long,
): String {
    val amount = value.roundToLong()
    val formatted = "%,d원".format(amount)
    return if (amount >= amountRangeMax) "$formatted+" else formatted
}

internal fun RecordDirection?.toDirectionLabelRes(): Int =
    when (this) {
        null -> R.string.all_filter_direction_all
        RecordDirection.RECEIVED -> R.string.all_filter_direction_received
        RecordDirection.SENT -> R.string.all_filter_direction_sent
    }
