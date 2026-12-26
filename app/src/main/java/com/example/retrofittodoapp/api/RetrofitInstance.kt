package com.example.retrofittodoapp.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    val api: TodoApi by lazy {
        println("Building .................")
        Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())     // JSON to Todo
            .build()
            .create(TodoApi::class.java)        // makes a working TodoApi
    }
}