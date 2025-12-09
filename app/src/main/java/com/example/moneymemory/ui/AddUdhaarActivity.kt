package com.example.moneymemory.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.moneymemory.data.Udhaar
import com.example.moneymemory.databinding.ActivityAddUdhaarBinding
import com.example.moneymemory.viewmodel.UdhaarViewModel

class AddUdhaarActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddUdhaarBinding
    private val viewModel: UdhaarViewModel by viewModels()

    private var personId: Int = -1
    private var personName: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddUdhaarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        personId = intent.getIntExtra("personId", -1)
        personName = intent.getStringExtra("personName")

        title = "Udhaar - $personName"

        val types = listOf("I GAVE (they owe me)", "I TOOK (I owe them)")
        val typeAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, types)
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerType.adapter = typeAdapter

        val methods = listOf("Cash", "UPI", "Bank", "Other")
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

            val selectedType = binding.spinnerType.selectedItem.toString()
            val type = if (selectedType.startsWith("I GAVE")) "GAVE" else "TOOK"

            val udhaar = Udhaar(
                personId = personId,
                amount = amount,
                type = type,
                timestamp = System.currentTimeMillis(),
                paymentMethod = binding.spinnerMethod.selectedItem.toString(),
                note = binding.etNote.text.toString().trim().ifEmpty { null }
            )

            viewModel.addUdhaar(udhaar)
            Toast.makeText(this, "Udhaar saved", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
