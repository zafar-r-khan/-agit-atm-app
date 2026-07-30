package com.agit.atm.api.models

data class CreateComplaintRequest(
    val atm_id: Int,
    val client_id: Int,
    val description: String,
    val priority: String
)

data class ComplaintData(
    val id: Int,
    val ticket_number: String?,
    val atm_id: Int?,
    val client_id: Int?,
    val description: String?,
    val priority: String?,
    val status: String?,
    val assigned_engineer: Int?,
    val created_at: String?,
    val resolved_at: String?,
    val atm_code: String?,
    val atm_name: String?,
    val client_name: String?,
    val assigned_name: String?
)
