package com.example.apidata

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    fun getPost(): Call<List<DataItemModel>>

}
