package com.calc.simplecalc

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.calc.simplecalc.databinding.ActivityMainBinding
import com.calc.simplecalc.ui.fragments.CalculatorFragment
import com.calc.simplecalc.ui.fragments.HistoryFragment
import com.calc.simplecalc.ui.util.ViewPagerAdapter
import com.google.android.material.tabs.TabLayoutMediator
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewPager()
        setupTabLayout()
    }

    private fun setupViewPager() {
        val fragments = listOf(
            CalculatorFragment(),
            HistoryFragment()
        )

        val adapter = ViewPagerAdapter(this, fragments)
        binding.viewPager.adapter = adapter
    }

    private fun setupTabLayout() {
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Калькулятор"
                1 -> "История"
                else -> null
            }
        }.attach()
    }
}

