package com.example.ksheerasagara.ui

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import java.util.Calendar

// 🥛 INCOME MODEL
data class Income(
    val litres: Double,
    val pricePerLitre: Double,
    val timestamp: Long = System.currentTimeMillis()
)

// 💸 EXPENSE MODEL
data class Expense(
    val amount: Double,
    val category: String,
    val timestamp: Long = System.currentTimeMillis()
)

class DairyViewModel : ViewModel() {

    // 📌 STORAGE
    val incomeList = mutableStateListOf<Income>()
    val expenseList = mutableStateListOf<Expense>()

    // 🥛 ADD MULTIPLE INCOME
    fun addIncome(litres: Double, pricePerLitre: Double) {
        if (litres > 0 && pricePerLitre > 0) {
            incomeList.add(
                Income(litres, pricePerLitre)
            )
        }
    }

    // 💸 ADD MULTIPLE EXPENSE
    fun addExpense(amount: Double, category: String) {
        if (amount > 0) {
            expenseList.add(
                Expense(amount, category)
            )
        }
    }

    // 💰 TOTAL INCOME (ALL TIME OR FILTERED)
    fun totalIncomeForMonth(month: Int, year: Int): Double {
        return incomeList
            .filter { isSameMonth(it.timestamp, month, year) }
            .sumOf { it.litres * it.pricePerLitre }
    }

    // 💸 TOTAL EXPENSE (MONTHLY)
    fun totalExpenseForMonth(month: Int, year: Int): Double {
        return expenseList
            .filter { isSameMonth(it.timestamp, month, year) }
            .sumOf { it.amount }
    }

    // 📊 PROFIT (MONTHLY)
    fun profitForMonth(month: Int, year: Int): Double {
        return totalIncomeForMonth(month, year) -
                totalExpenseForMonth(month, year)
    }

    // 📅 CHECK MONTH MATCH
    private fun isSameMonth(timestamp: Long, month: Int, year: Int): Boolean {
        val cal = Calendar.getInstance()
        cal.timeInMillis = timestamp

        val itemMonth = cal.get(Calendar.MONTH)
        val itemYear = cal.get(Calendar.YEAR)

        return itemMonth == month && itemYear == year
    }

    // 📊 CURRENT MONTH SHORTCUT
    fun currentMonth(): Int {
        return Calendar.getInstance().get(Calendar.MONTH)
    }

    fun currentYear(): Int {
        return Calendar.getInstance().get(Calendar.YEAR)
    }
}