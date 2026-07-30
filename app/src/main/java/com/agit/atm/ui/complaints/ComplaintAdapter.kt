package com.agit.atm.ui.complaints

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.agit.atm.api.models.ComplaintData
import com.agit.atm.databinding.ItemComplaintBinding

class ComplaintAdapter(private val onClick: (ComplaintData) -> Unit) : ListAdapter<ComplaintData, ComplaintAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemComplaintBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemComplaintBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ComplaintData) {
            binding.tvTicket.text = item.ticket_number ?: "#${item.id}"
            binding.tvDescription.text = item.description ?: ""
            binding.tvStatus.text = item.status ?: ""
            binding.tvPriority.text = item.priority ?: ""
            binding.root.setOnClickListener { onClick(item) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ComplaintData>() {
        override fun areItemsTheSame(a: ComplaintData, b: ComplaintData) = a.id == b.id
        override fun areContentsTheSame(a: ComplaintData, b: ComplaintData) = a == b
    }
}
