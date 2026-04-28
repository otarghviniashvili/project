package com.ogh.wealthtracker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var tabLayout: TabLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewPager = findViewById(R.id.ogh_li_vp_main)
        tabLayout = findViewById(R.id.ogh_li_tl_main)

        // გვარი "ღვინიაშვილი" იწყება თანხმოვანით → VERTICAL
        viewPager.orientation = ViewPager2.ORIENTATION_VERTICAL

        val adapter = WealthPagerAdapter(this)
        viewPager.adapter = adapter

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "შეყვანა"
                1 -> "ანალიტიკა"
                2 -> "პროფილი"
                else -> ""
            }
        }.attach()
    }
}
