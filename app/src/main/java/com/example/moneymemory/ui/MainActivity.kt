package com.example.moneymemory.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.moneymemory.databinding.ActivityMainBinding
import com.example.moneymemory.viewmodel.HomeViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.totalGiven.observe(this) {
            binding.tvTotalGiven.text = "Total Given: ₹$it"
        }
        viewModel.totalTaken.observe(this) {
            binding.tvTotalTaken.text = "Total Taken: ₹$it"
        }
        viewModel.fatherNet.observe(this) {
            binding.tvFather.text = "Father Net: ₹$it"
        }
        viewModel.motherNet.observe(this) {
            binding.tvMother.text = "Mother Net: ₹$it"
        }
        viewModel.todayExpense.observe(this) {
            binding.tvTodayExpense.text = "Today Expense: ₹$it"
        }
        viewModel.monthExpense.observe(this) {
            binding.tvMonthExpense.text = "Month Expense: ₹$it"
        }

        binding.btnPeople.setOnClickListener {
            startActivity(Intent(this, PeopleActivity::class.java))
        }

        binding.btnAddExpense.setOnClickListener {
            startActivity(Intent(this, AddExpenseActivity::class.java))
        }

        binding.btnStats.setOnClickListener {
            startActivity(Intent(this, StatsActivity::class.java))
        }
    }
}
