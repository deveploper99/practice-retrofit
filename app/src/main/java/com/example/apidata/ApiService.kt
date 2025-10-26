package com.example.apidata

import android.telecom.Call
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    fun getPost(): Call<List<DataItemModel>>

}
