package com.agit.atm.ui.stock

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.agit.atm.api.models.StockData
import com.agit.atm.databinding.ItemStockBinding

class StockAdapter : ListAdapter<StockData, StockAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemStockBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemStockBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: StockData) {
            binding.tvName.text = item.item_name ?: item.part_name ?: "-"
            binding.tvDetail.text = item.part_number ?: item.serial_no ?: item.category ?: ""
            binding.tvQty.text = "Qty: ${item.quantity ?: 0}"
            binding.tvSupplier.text = item.supplier ?: item.location ?: ""
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<StockData>() {
        override fun areItemsTheSame(a: StockData, b: StockData) = a.id == b.id
        override fun areContentsTheSame(a: StockData, b: StockData) = a == b
    }
}
