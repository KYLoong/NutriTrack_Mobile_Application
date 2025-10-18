package com.example.a1fit208134260080loongkangyew.data.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface APIService {
    @GET("api/fruit/{name}")
    suspend fun getFruitByName(@Path("name") name: String):ResponseModel


    companion object {
        var BASE_URL = "https://www.fruityvice.com/"

        fun create(): APIService {
            val retrofit = Retrofit.Builder()
                .addConverterFactory(GsonConverterFactory.create())
                .baseUrl(BASE_URL)
                .build()
            return retrofit.create(APIService::class.java)
        }
    }
}