package com.example.expensedashboard

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

/**
 * Holds the expense list. A ViewModel survives rotation, so the list
 * (and the ids the Detail and Form screens look up) stays the same.
 */
class ExpenseViewModel : ViewModel() {

    val expenses = mutableStateListOf<Expense>().apply { addAll(sampleExpenses()) }

    fun find(id: String): Expense? = expenses.firstOrNull { it.id == id }

    /** A new id is added at the top. An existing id is replaced in place (edit keeps its id). */
    fun save(expense: Expense) {
        val index = expenses.indexOfFirst { it.id == expense.id }
        if (index >= 0) {
            expenses[index] = expense
            Log.d(TAG, "Edited expense ${expense.id}: ${expense.amount} ${expense.currency} (${expense.category})")
        } else {
            expenses.add(0, expense)
            Log.d(TAG, "Added expense ${expense.id}: ${expense.amount} ${expense.currency} (${expense.category})")
        }
    }

    /** Returns the old position so Undo can put it back there, or -1 if it was not found. */
    fun delete(expense: Expense): Int {
        val index = expenses.indexOfFirst { it.id == expense.id }
        if (index >= 0) {
            expenses.removeAt(index)
            Log.d(TAG, "Deleted expense ${expense.id}: ${expense.amount} ${expense.currency} (${expense.category})")
        }
        return index
    }

    fun restore(index: Int, expense: Expense) {
        if (expenses.none { it.id == expense.id }) {
            expenses.add(index.coerceIn(0, expenses.size), expense)
            Log.d(TAG, "Undo delete ${expense.id}")
        }
    }
}
