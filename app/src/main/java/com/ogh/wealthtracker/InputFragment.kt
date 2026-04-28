package com.ogh.wealthtracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResult

class InputFragment : Fragment() {

    private lateinit var etIncome: EditText
    private lateinit var etExpenses: EditText
    private lateinit var btnSave: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_input, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etIncome   = view.findViewById(R.id.ogh_li_et_income)
        etExpenses = view.findViewById(R.id.ogh_li_et_expenses)
        btnSave    = view.findViewById(R.id.ogh_li_btn_save)

        btnSave.setOnClickListener {
            if (validate()) {
                sendData()
            }
        }
    }

    private fun validate(): Boolean {
        var isValid = true

        val incomeText = etIncome.text.toString().trim()
        if (incomeText.isEmpty()) {
            etIncome.error = "შემოსავლის შეყვანა სავალდებულოა"
            isValid = false
        } else if (incomeText.toDoubleOrNull() == null) {
            etIncome.error = "გთხოვთ შეიყვანოთ სწორი რიცხვი"
            isValid = false
        } else {
            etIncome.error = null
        }

        val expensesText = etExpenses.text.toString().trim()
        if (expensesText.isEmpty()) {
            etExpenses.error = "ხარჯების შეყვანა სავალდებულოა"
            isValid = false
        } else if (expensesText.toDoubleOrNull() == null) {
            etExpenses.error = "გთხოვთ შეიყვანოთ სწორი რიცხვი"
            isValid = false
        } else {
            etExpenses.error = null
        }

        return isValid
    }

    private fun sendData() {
        val income   = etIncome.text.toString().trim().toDouble()
        val expenses = etExpenses.text.toString().trim().toDouble()

        val bundle = Bundle().apply {
            putDouble("income", income)
            putDouble("expenses", expenses)
        }

        setFragmentResult("wealth_data", bundle)
    }
}