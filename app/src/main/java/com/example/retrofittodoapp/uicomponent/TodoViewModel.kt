package com.example.retrofittodoapp.uicomponent

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofittodoapp.api.RetrofitInstance
import com.example.retrofittodoapp.model.NewTodo
import com.example.retrofittodoapp.model.Todo
import com.google.gson.JsonParseException
import kotlinx.coroutines.launch
import java.io.IOException


class TodoViewModel : ViewModel() {

    var todos by mutableStateOf<List<Todo>>(emptyList())    // the data
        private set                                                  // Only this class can replace it, the screen can't write
    var isLoading by mutableStateOf(false)                  // spinner on/off
        private set     // Outside code (your composables) can read viewModel.todos but cannot write viewModel.todos = ….
    var errorMessage by mutableStateOf<String?>(null)       // String? means "text or nothing", and null means no error.
        private set

    var postError by mutableStateOf<String?>(null)
        private set

    init {
        fetchTodos()        // runs on creation
    }

    private fun fetchTodos() {

        viewModelScope.launch {                                 // start a coroutine
            isLoading = true                                    // spinner on

            try {
                val response = RetrofitInstance.api.getTodos()  // wait here
                if (response.isSuccessful) {                // 200 - 299
                    todos = response.body() ?: emptyList()  // use the list, or empty if null
                } else {
                    errorMessage = "Server error ${response.code()}"
                }
            } catch (e: IOException) {                      // network problem
                errorMessage = "Check your connection"
            } catch (e: JsonParseException) {               // JSON couldn't be read
                errorMessage = "Unexpected data"
            } finally {
                isLoading = false                           // spinner off, success or failure
            }
        }
    }

    fun onTodoChecked(todo: Todo, isChecked: Boolean) {
        todos = todos.map{                                  // new list
            if (it.id == todo.id) it.copy(completed = isChecked) else it
        }
    }
    // map goes through every item and builds a new list.
    // it.id == todo.id asks "is this the tapped one?"
    // it.copy(completed = isChecked) makes a copy with only the tick changed.
    // else it keeps the others as they are.

    fun addTodo(title: String) {
        viewModelScope.launch {
            isLoading = true
            postError = null                // clear the old error

            try {
                val response = RetrofitInstance.api.createTodo(NewTodo(1, title, false))
                val created = response.body()

                if (response.isSuccessful && created != null) {
                    println("code = ${response.code()} id = ${created.id}")
                    val localId = (todos.maxOfOrNull { it.id } ?: 0) + 1
                    todos = listOf(created.copy(id = localId)) + todos      // put on top
                    // maxOfOrNull { it.id } finds the biggest id, or null if the list is empty.
                    //?: 0 means "if null, use 0".
                    //+ 1 gives an unused number.
                } else {
                    postError = "Could not add: ${response.code()}"
                }
            } catch (e: IOException) {
                postError = "Check your connection"
            } catch (e: JsonParseException) {
                postError = "Unexpected data"
            } finally {
                isLoading = false
            }
        }
    }

}