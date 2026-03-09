package com.netflix.trabajofct

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

// Modelo de mensaje que se envía a Voiceflow
data class MessageRequest(val userMessage: String)

// Respuesta de la API de Voiceflow
data class VoiceflowResponse(val response: String)

interface VoiceflowService {

    // Aquí va la API Key de Voiceflow en el header
    @Headers("Authorization: Bearer VF.DM.680766f076401b492794d1c8.xUCWTETwzPy4kZ3E")
    @POST("v1/ai/YOUR_PROJECT_ID/interact")
    fun sendMessageToBot(@Body messageRequest: MessageRequest): Call<VoiceflowResponse>
}
