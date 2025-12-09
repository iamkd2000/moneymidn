package com.example.moneymemory.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.moneymemory.data.Expense
import com.example.moneymemory.databinding.ActivityAddExpenseBinding
import com.example.moneymemory.viewmodel.ExpenseViewModel

class AddExpenseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddExpenseBinding
    private val viewModel: ExpenseViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddExpenseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val categories = listOf("Food", "Travel", "Recharge", "Shopping", "Health", "Other")
        val catAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = catAdapter

        val methods = listOf("Cash", "UPI", "Card", "Other")
        val methodAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, methods)
        methodAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerMethod.adapter = methodAdapter

        binding.btnSave.setOnClickListener {
            val amountStr = binding.etAmount.text.toString().trim()
            val amount = amountStr.toDoubleOrNull()
            if (amount == null || amount <= 0) {
                Toast.makeText(this, "Enter valid amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val expense = Expense(
                amount = amount,
                category = binding.spinnerCategory.selectedItem.toString(),
                timestamp = System.currentTimeMillis(),
                paymentMethod = binding.spinnerMethod.selectedItem.toString(),
                note = binding.etNote.text.toString().trim().ifEmpty { null }
            )

            viewModel.addExpense(expense)
            Toast.makeText(this, "Expense saved", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
