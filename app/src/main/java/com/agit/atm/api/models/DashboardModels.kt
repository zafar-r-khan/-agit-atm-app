package com.agit.atm.api.models

data class DashboardData(
    val total_atms: Int?,
    val active_atms: Int?,
    val inactive_atms: Int?,
    val total_maintenance: Int?,
    val pending_maintenance: Int?,
    val completed_maintenance: Int?,
    val open_complaints: Int?,
    val critical_complaints: Int?,
    val low_stock_parts: Int?,
    val recent_complaints: List<ComplaintItem>?,
    val upcoming_maintenance: List<MaintenanceItem>?
)

data class ComplaintItem(
    val id: Int,
    val ticket_number: String?,
    val description: String?,
    val priority: String?,
    val status: String?,
    val created_at: String?,
    val atm_name: String?,
    val client_name: String?
)

data class MaintenanceItem(
    val id: Int,
    val visit_date: String?,
    val service_type: String?,
    val status: String?,
    val atm_name: String?,
    val client_name: String?,
    val assigned_name: String?
)
