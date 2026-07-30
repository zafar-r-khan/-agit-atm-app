package com.agit.atm.api

import com.agit.atm.api.models.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<LoginData>>

    @POST("auth/logout")
    suspend fun logout(@Query("token") token: String): Response<ApiResponse<Any>>

    @GET("auth/profile")
    suspend fun getProfile(@Query("token") token: String): Response<ApiResponse<UserData>>

    @GET("dashboard")
    suspend fun getDashboard(@Query("token") token: String): Response<ApiResponse<DashboardData>>

    @GET("atms")
    suspend fun getAtms(
        @Query("token") token: String,
        @Query("client_id") clientId: Int? = null,
        @Query("status") status: String? = null,
        @Query("search") search: String? = null
    ): Response<ApiResponse<List<AtmData>>>

    @GET("atms/{id}")
    suspend fun getAtmDetail(
        @Path("id") id: Int,
        @Query("token") token: String
    ): Response<ApiResponse<AtmData>>

    @GET("complaints")
    suspend fun getComplaints(
        @Query("token") token: String,
        @Query("status") status: String? = null,
        @Query("priority") priority: String? = null,
        @Query("client_id") clientId: Int? = null,
        @Query("engineer_id") engineerId: Int? = null,
        @Query("search") search: String? = null,
        @Query("date_from") dateFrom: String? = null,
        @Query("date_to") dateTo: String? = null
    ): Response<ApiResponse<List<ComplaintData>>>

    @GET("complaints/{id}")
    suspend fun getComplaintDetail(
        @Path("id") id: Int,
        @Query("token") token: String
    ): Response<ApiResponse<ComplaintData>>

    @POST("complaints")
    suspend fun createComplaint(
        @Query("token") token: String,
        @Body request: CreateComplaintRequest
    ): Response<ApiResponse<ComplaintData>>

    @GET("maintenance")
    suspend fun getMaintenanceList(
        @Query("token") token: String,
        @Query("status") status: String? = null,
        @Query("atm_id") atmId: Int? = null,
        @Query("client_id") clientId: Int? = null,
        @Query("engineer_id") engineerId: Int? = null,
        @Query("date_from") dateFrom: String? = null,
        @Query("date_to") dateTo: String? = null
    ): Response<ApiResponse<List<MaintenanceDetailData>>>

    @GET("maintenance/{id}")
    suspend fun getMaintenanceDetail(
        @Path("id") id: Int,
        @Query("token") token: String
    ): Response<ApiResponse<MaintenanceDetailData>>

    @GET("stock")
    suspend fun getStock(
        @Query("token") token: String,
        @Query("type") type: String? = null
    ): Response<ApiResponse<List<StockData>>>

    @GET("stock/{id}")
    suspend fun getStockDetail(
        @Path("id") id: Int,
        @Query("token") token: String
    ): Response<ApiResponse<StockData>>

    @GET("clients")
    suspend fun getClients(@Query("token") token: String): Response<ApiResponse<List<ClientData>>>
}
