package com.agit.atm.api.models

data class MaintenanceDetailData(
    val id: Int,
    val visit_date: String?,
    val atm_id: Int?,
    val atm_code: String?,
    val atm_name: String?,
    val client_name: String?,
    val service_type: String?,
    val engineer_name: String?,
    val status: String?,
    val findings: String?,
    val action_taken: String?,
    val recommendations: String?,
    val next_pm_date: String?,
    val created_at: String?,
    val created_by_name: String?
)
