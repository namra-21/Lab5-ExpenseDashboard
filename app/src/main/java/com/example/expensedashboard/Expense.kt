package com.example.expensedashboard

import java.time.LocalDate
import java.util.UUID

const val TAG = "SreypovExpense"

/** Part 5: the fixed rate, written once. 1 USD = 4,000 KHR. */
const val KHR_PER_USD = 4000.0

/** Remark rule from the form table. */
const val MAX_REMARK_LENGTH = 60

const val CURRENCY_KHR = "KHR"
const val CURRENCY_USD = "USD"

/** My own categories. The keys are stored; the labels shown come from strings.xml. */
val CATEGORIES = listOf("Food", "Drink", "Transport", "Shopping", "Entertainment", "Study")

data class Expense(
    val id: String,          // UUID.randomUUID().toString()
    val amount: Double,
    val currency: String,    // "KHR" or "USD"
    val category: String,
    val date: LocalDate,
    val remark: String? = null
)

/** Every total is in KHR. A USD expense counts at the fixed rate. */
fun Expense.amountInKhr(): Double =
    if (currency == CURRENCY_USD) amount * KHR_PER_USD else amount

/** n days ago, but never before the 1st of this month, so the samples count in this month's total. */
private fun daysAgo(n: Long): LocalDate {
    val today = LocalDate.now()
    val monthStart = today.withDayOfMonth(1)
    val date = today.minusDays(n)
    return if (date.isBefore(monthStart)) monthStart else date
}

/** My sample expenses from Lab 3 and Lab 4. */
fun sampleExpenses(): List<Expense> = listOf(
    Expense(UUID.randomUUID().toString(), 3.50, CURRENCY_USD, "Food", daysAgo(0), "Hot Pot with Friends"),
    Expense(UUID.randomUUID().toString(), 8.00, CURRENCY_USD, "Study", daysAgo(1), "Android Programming Book"),
    Expense(UUID.randomUUID().toString(), 2.75, CURRENCY_USD, "Transport", daysAgo(2), "PassApp Tuk Tuk"),
    Expense(UUID.randomUUID().toString(), 1.25, CURRENCY_USD, "Drink", daysAgo(3), "Brown Coffee"),
    Expense(UUID.randomUUID().toString(), 4.00, CURRENCY_USD, "Entertainment", daysAgo(4), "Cinema Ticket"),
    Expense(UUID.randomUUID().toString(), 8000.0, CURRENCY_KHR, "Food", daysAgo(5), "Num Pang"),
    Expense(UUID.randomUUID().toString(), 6.50, CURRENCY_USD, "Shopping", daysAgo(6), "AEON Mall"),
    Expense(UUID.randomUUID().toString(), 3.00, CURRENCY_USD, "Transport", daysAgo(7), "Grab Ride"),
    Expense(UUID.randomUUID().toString(), 4000.0, CURRENCY_KHR, "Drink", daysAgo(8), "Iced Coffee"),
    Expense(UUID.randomUUID().toString(), 2.50, CURRENCY_USD, "Food", daysAgo(9), "Bay Sach Chrouk")
)
