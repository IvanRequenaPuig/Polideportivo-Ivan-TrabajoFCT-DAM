package com.netflix.trabajofct

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "https://general-runtime.voiceflow.com/"

    // Configuración de Retrofit para hacer solicitudes
    val retrofitInstance: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // Convierte JSON a objetos
            .build()
    }

    // Servicio de Voiceflow
    val voiceflowService: VoiceflowService by lazy {
        retrofitInstance.create(VoiceflowService::class.java)
    }
}
