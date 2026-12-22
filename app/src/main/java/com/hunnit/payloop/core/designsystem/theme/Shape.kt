package com.hunnit.payloop.core.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val PayLoopShapes =
    Shapes(
        extraSmall = RoundedCornerShape(10.dp),
        small = RoundedCornerShape(12.dp),
        medium = RoundedCornerShape(14.dp),
        large = RoundedCornerShape(18.dp),
        extraLarge = RoundedCornerShape(20.dp),
    )

object PayLoopExtraShapes {
    val pill = RoundedCornerShape(percent = 50)
    val bottomSheetTop = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    val ctaButton = RoundedCornerShape(16.dp)
    val compactButton = RoundedCornerShape(10.dp)
}
