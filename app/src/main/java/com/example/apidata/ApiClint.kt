package com.example.apidata

import kotlin.getValue

object ApiClint {
    private const val Base_URL = "https://fakestoreapi.com/"
    val retrofit by lazy {
        retrofit2.Retrofit.Builder()
            .baseUrl(Base_URL)
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()
    }

    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}