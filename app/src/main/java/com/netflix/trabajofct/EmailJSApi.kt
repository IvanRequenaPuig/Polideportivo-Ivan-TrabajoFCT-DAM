package com.netflix.trabajofct

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST

// --- Data Classes ---
data class EmailRequest(
    val service_id: String,
    val template_id: String,
    val user_id: String,
    val template_params: Map<String, String>
)

data class EmailResponse(
    val status: String,
    val message: String
)

// --- Retrofit Interface ---
interface EmailJSApiService {
    @POST("api/v1.0/email/send")
    fun sendEmail(@Body request: EmailRequest): Call<EmailResponse>
}

// --- Singleton Retrofit Instance ---
object EmailJSApi {
    private const val BASE_URL = "https://api.emailjs.com/"

    val service: EmailJSApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(EmailJSApiService::class.java)
    }
}