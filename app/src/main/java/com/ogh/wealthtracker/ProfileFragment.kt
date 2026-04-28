package com.ogh.wealthtracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvName        = view.findViewById<TextView>(R.id.ogh_li_tv_profile_name)
        val tvAge         = view.findViewById<TextView>(R.id.ogh_li_tv_profile_age)
        val tvFormula     = view.findViewById<TextView>(R.id.ogh_li_tv_profile_formula)
        val tvOrientation = view.findViewById<TextView>(R.id.ogh_li_tv_profile_orientation)

        tvName.text        = "სახელი: ოთარ ღვინიაშვილი"
        tvAge.text         = "ასაკი: 21"
        tvFormula.text     = "K = (4 + 10) / 15 = ${WealthManager.formatK()}\n" +
                "Final Savings = (Income - Expenses) × K"
        tvOrientation.text = "ViewPager2 ორიენტაცია: Vertical\n(გვარი იწყება თანხმოვანით — ღ)"
    }
}