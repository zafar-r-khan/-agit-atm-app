package com.agit.atm.ui.atms

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.agit.atm.api.models.AtmData
import com.agit.atm.databinding.ItemAtmBinding

class AtmAdapter(private val onClick: (AtmData) -> Unit) : ListAdapter<AtmData, AtmAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAtmBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemAtmBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: AtmData) {
            binding.tvName.text = item.atm_name ?: item.atm_id ?: "Unknown"
            binding.tvLocation.text = item.location ?: item.client_name ?: ""
            binding.tvStatus.text = item.status ?: ""
            binding.root.setOnClickListener { onClick(item) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<AtmData>() {
        override fun areItemsTheSame(a: AtmData, b: AtmData) = a.id == b.id
        override fun areContentsTheSame(a: AtmData, b: AtmData) = a == b
    }
}
