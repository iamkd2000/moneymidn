package com.example.moneymemory.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.moneymemory.databinding.ActivityStatsBinding
import com.example.moneymemory.viewmodel.ExpenseViewModel
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

class StatsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStatsBinding
    private val viewModel: ExpenseViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStatsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val now = System.currentTimeMillis()
        val thirtyDaysAgo = now - 30L * 24L * 60L * 60L * 1000L

        viewModel.getDailySums(thirtyDaysAgo, now).observe(this) { list ->
            val entries = list.mapIndexed { index, daily ->
                BarEntry(index.toFloat(), daily.total.toFloat())
            }
            val dataSet = BarDataSet(entries, "Daily Expense (last 30 days)")
            val barData = BarData(dataSet)
            binding.barChart.data = barData
            binding.barChart.invalidate()
        }

        viewModel.getCategorySums(thirtyDaysAgo, now).observe(this) { list ->
            val entries = list.map { cat ->
                PieEntry(cat.total.toFloat(), cat.category)
            }
            val dataSet = PieDataSet(entries, "Category-wise")
            val pieData = PieData(dataSet)
            binding.pieChart.data = pieData
            binding.pieChart.invalidate()
        }
    }
}
