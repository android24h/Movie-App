package com.example.myapplication.util

import com.example.myapplication.remote.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

object Retrofit_Instance {
    val api:ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(Base.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)

    }
}