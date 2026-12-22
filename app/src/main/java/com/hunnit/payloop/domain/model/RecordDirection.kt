package com.hunnit.payloop.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class RecordDirection {
    RECEIVED,
    SENT,
}
