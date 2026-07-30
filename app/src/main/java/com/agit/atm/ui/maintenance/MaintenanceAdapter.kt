package com.agit.atm.ui.maintenance

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.agit.atm.api.models.MaintenanceDetailData
import com.agit.atm.databinding.ItemMaintenanceBinding

class MaintenanceAdapter(private val onClick: (MaintenanceDetailData) -> Unit) : ListAdapter<MaintenanceDetailData, MaintenanceAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMaintenanceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemMaintenanceBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: MaintenanceDetailData) {
            binding.tvAtm.text = item.atm_name ?: item.atm_code ?: "-"
            binding.tvDate.text = item.visit_date ?: "-"
            binding.tvType.text = item.service_type ?: "-"
            binding.tvStatus.text = item.status ?: ""
            binding.root.setOnClickListener { onClick(item) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<MaintenanceDetailData>() {
        override fun areItemsTheSame(a: MaintenanceDetailData, b: MaintenanceDetailData) = a.id == b.id
        override fun areContentsTheSame(a: MaintenanceDetailData, b: MaintenanceDetailData) = a == b
    }
}
