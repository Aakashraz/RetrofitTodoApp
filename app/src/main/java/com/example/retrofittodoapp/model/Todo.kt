package com.example.retrofittodoapp.model

data class Todo(
    val completed: Boolean,
    val id: Int,
    val title: String,
    val userId: Int
)


data class NewTodo(
    val userId: Int,
    val title: String,
    val completed: Boolean
)