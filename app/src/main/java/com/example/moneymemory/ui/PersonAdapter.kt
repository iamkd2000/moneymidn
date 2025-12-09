package com.example.moneymemory.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.moneymemory.data.PersonWithBalance
import com.example.moneymemory.databinding.ItemPersonBinding

class PersonAdapter(
    private val onClick: (PersonWithBalance) -> Unit
) : ListAdapter<PersonWithBalance, PersonAdapter.PersonViewHolder>(DiffCallback) {

    object DiffCallback : DiffUtil.ItemCallback<PersonWithBalance>() {
        override fun areItemsTheSame(oldItem: PersonWithBalance, newItem: PersonWithBalance) =
            oldItem.personId == newItem.personId

        override fun areContentsTheSame(oldItem: PersonWithBalance, newItem: PersonWithBalance) =
            oldItem == newItem
    }

    inner class PersonViewHolder(private val binding: ItemPersonBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: PersonWithBalance) {
            binding.tvName.text = item.name
            binding.tvRelation.text = item.relation
            binding.tvGiven.text = "Given: ₹${item.totalGiven}"
            binding.tvTaken.text = "Taken: ₹${item.totalTaken}"
            binding.tvNet.text = "Net: ₹${item.netBalance}"

            itemView.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PersonViewHolder {
        val binding = ItemPersonBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PersonViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PersonViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
