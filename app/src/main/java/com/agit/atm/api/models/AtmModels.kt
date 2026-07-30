package com.agit.atm.api.models

data class AtmData(
    val id: Int,
    val atm_id: String?,
    val atm_name: String?,
    val client_id: Int?,
    val client_name: String?,
    val location: String?,
    val latitude: String?,
    val longitude: String?,
    val type: String?,
    val model: String?,
    val status: String?,
    val serial_no: String?,
    val ip_address: String?,
    val port: Int?,
    val connection_type: String?,
    val install_date: String?,
    val warranty_expiry: String?,
    val contact_person: String?,
    val contact_phone: String?,
    val category: String?
)
