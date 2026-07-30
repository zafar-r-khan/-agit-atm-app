package com.agit.atm.api.models

data class StockData(
    val id: Int,
    val item_name: String?,
    val category: String?,
    val part_no: String?,
    val serial_no: String?,
    val quantity: Int?,
    val location: String?,
    val status: String?,
    val notes: String?,
    val part_name: String?,
    val part_number: String?,
    val min_stock_level: Int?,
    val unit_price: String?,
    val supplier: String?
)
