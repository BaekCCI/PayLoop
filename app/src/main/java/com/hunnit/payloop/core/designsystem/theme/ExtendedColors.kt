package com.hunnit.payloop.core.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class PayLoopExtendedColors(
    val income: Color,
    val incomeContainer: Color,
    val expense: Color,
    val expenseContainer: Color,
    val placeholder: Color,
    val onOutlineVariant: Color,
    val primaryPressed: Color,
)

val DefaultExtendedColors =
    PayLoopExtendedColors(
        income = Income,
        incomeContainer = IncomeContainer,
        expense = Expense,
        expenseContainer = ExpenseContainer,
        placeholder = Placeholder,
        onOutlineVariant = OnOutlineVariant,
        primaryPressed = PrimaryPressed,
    )

val LocalPayLoopExtendedColors = staticCompositionLocalOf { DefaultExtendedColors }
