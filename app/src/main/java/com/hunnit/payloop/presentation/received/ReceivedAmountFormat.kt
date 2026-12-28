package com.hunnit.payloop.presentation.received

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.hunnit.payloop.R

internal fun String.toReceivedFormattedAmountInput(): String = toLongOrNull()?.let { "%,d원".format(it) } ?: ""

@Composable
internal fun Long.toReceivedKoreanAmountText(): String {
    val eok = this / 100_000_000
    val man = (this % 100_000_000) / 10_000
    val won = this % 10_000
    val wonText = "%,d".format(won)

    return when {
        eok == 0L && man == 0L -> stringResource(R.string.received_record_add_amount_won, wonText)
        eok == 0L && won == 0L -> stringResource(R.string.received_record_add_amount_man_won, man)
        eok == 0L -> stringResource(R.string.received_record_add_amount_man_and_won, man, wonText)
        man == 0L && won == 0L -> stringResource(R.string.received_record_add_amount_eok_won, eok)
        won == 0L -> stringResource(R.string.received_record_add_amount_eok_and_man_won, eok, man)
        man == 0L -> stringResource(R.string.received_record_add_amount_eok_and_won, eok, wonText)
        else -> stringResource(R.string.received_record_add_amount_eok_man_won, eok, man, wonText)
    }
}
