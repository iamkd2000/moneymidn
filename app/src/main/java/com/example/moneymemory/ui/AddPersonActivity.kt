package com.example.moneymemory.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.moneymemory.data.Person
import com.example.moneymemory.databinding.ActivityAddPersonBinding
import com.example.moneymemory.viewmodel.PeopleViewModel

class AddPersonActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPersonBinding
    private val viewModel: PeopleViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPersonBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val relations = listOf("Friend", "Father", "Mother", "Other")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, relations)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerRelation.adapter = adapter

        binding.btnSave.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "Name required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val person = Person(
                name = name,
                phone = binding.etPhone.text.toString().trim().ifEmpty { null },
                relation = binding.spinnerRelation.selectedItem.toString(),
                note = binding.etNote.text.toString().trim().ifEmpty { null }
            )

            viewModel.addPerson(person)
            Toast.makeText(this, "Person saved", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
