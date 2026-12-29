package com.example.retrofittodoapp.api

import com.example.retrofittodoapp.model.NewTodo
import com.example.retrofittodoapp.model.Todo
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST


interface TodoApi {

    @GET("todos")
    suspend fun getTodos() : Response<List<Todo>>

    @POST("todos")
    suspend fun createTodo(@Body todo: NewTodo) : Response<Todo>
}