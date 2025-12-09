package com.example.moneymemory.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.moneymemory.databinding.ActivityPeopleBinding
import com.example.moneymemory.viewmodel.PeopleViewModel

class PeopleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPeopleBinding
    private val viewModel: PeopleViewModel by viewModels()
    private lateinit var adapter: PersonAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPeopleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = PersonAdapter { personWithBalance ->
            val intent = Intent(this, AddUdhaarActivity::class.java)
            intent.putExtra("personId", personWithBalance.personId)
            intent.putExtra("personName", personWithBalance.name)
            startActivity(intent)
        }

        binding.recyclerPersons.layoutManager = LinearLayoutManager(this)
        binding.recyclerPersons.adapter = adapter

        viewModel.personsWithBalance.observe(this) {
            adapter.submitList(it)
        }

        binding.fabAddPerson.setOnClickListener {
            startActivity(Intent(this, AddPersonActivity::class.java))
        }
    }
}
