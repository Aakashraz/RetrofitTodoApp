package com.example.retrofittodoapp.api

import com.example.retrofittodoapp.model.Todo
import retrofit2.Response
import retrofit2.http.GET


interface TodoApi {

    @GET("/todos")
    suspend fun getTodos() : Response<List<Todo>>
}