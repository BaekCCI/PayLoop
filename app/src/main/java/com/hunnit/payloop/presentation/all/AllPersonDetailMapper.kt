package com.hunnit.payloop.presentation.all

import com.hunnit.payloop.domain.model.RecordDirection
import com.hunnit.payloop.presentation.common.persondetail.PersonDetailUiModel
import com.hunnit.payloop.presentation.common.persondetail.samplePersonDetailRecords

fun AllPersonUiModel.toPersonDetailUiModel(): PersonDetailUiModel =
    PersonDetailUiModel(
        id = id,
        name = name,
        relationship = relationship,
        receivedTotalText = if (balanceColor == RecordDirection.RECEIVED) totalAmountText else "₩0",
        sentTotalText = if (balanceColor == RecordDirection.SENT) totalAmountText else "₩0",
        records = samplePersonDetailRecords(),
    )
