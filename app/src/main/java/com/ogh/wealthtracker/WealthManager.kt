package com.ogh.wealthtracker

object WealthManager {

    private const val K = 14.0 / 15.0 // ≈ 0.9333

    fun calculateSavings(income: Double, expenses: Double): Double {
        return (income - expenses) * K
    }

    fun getNetBalance(income: Double, expenses: Double): Double {
        return income - expenses
    }

    fun getSavingsRate(income: Double, savings: Double): Double {
        if (income == 0.0) return 0.0
        return (savings / income) * 100
    }

    fun getKCoefficient(): Double = K

    fun formatK(): String = String.format("%.4f", K)
}