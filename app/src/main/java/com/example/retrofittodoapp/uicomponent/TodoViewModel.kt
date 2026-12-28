package com.example.retrofittodoapp.uicomponent

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofittodoapp.api.RetrofitInstance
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

}