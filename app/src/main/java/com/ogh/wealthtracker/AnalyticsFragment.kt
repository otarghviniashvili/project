package com.ogh.wealthtracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResultListener

class AnalyticsFragment : Fragment() {

    private lateinit var tvIncome: TextView
    private lateinit var tvExpenses: TextView
    private lateinit var tvNetBalance: TextView
    private lateinit var tvSavings: TextView
    private lateinit var tvSavingsRate: TextView
    private lateinit var tvKCoeff: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_analytics, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tvIncome      = view.findViewById(R.id.ogh_li_tv_income_result)
        tvExpenses    = view.findViewById(R.id.ogh_li_tv_expenses_result)
        tvNetBalance  = view.findViewById(R.id.ogh_li_tv_net_balance)
        tvSavings     = view.findViewById(R.id.ogh_li_tv_savings)
        tvSavingsRate = view.findViewById(R.id.ogh_li_tv_savings_rate)
        tvKCoeff      = view.findViewById(R.id.ogh_li_tv_k_coeff)

        tvKCoeff.text = "K კოეფიციენტი: ${WealthManager.formatK()}"

        setFragmentResultListener("wealth_data") { _, bundle ->
            val income   = bundle.getDouble("income")
            val expenses = bundle.getDouble("expenses")
            updateUI(income, expenses)
        }
    }

    private fun updateUI(income: Double, expenses: Double) {
        val netBalance  = WealthManager.getNetBalance(income, expenses)
        val savings     = WealthManager.calculateSavings(income, expenses)
        val savingsRate = WealthManager.getSavingsRate(income, savings)

        tvIncome.text      = "შემოსავალი: %.2f ₾".format(income)
        tvExpenses.text    = "ხარჯები: %.2f ₾".format(expenses)
        tvNetBalance.text  = "სუფთა ბალანსი: %.2f ₾".format(netBalance)
        tvSavings.text     = "დანაზოგი (×K): %.2f ₾".format(savings)
        tvSavingsRate.text = "დანაზოგის პროცენტი: %.1f%%".format(savingsRate)
    }
}