package com.example.retrofittodoapp.uicomponent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.retrofittodoapp.model.Todo



@Composable
fun TodoScreen(
    todos: List<Todo>,                          // what to show
    isLoading: Boolean,                         // show spinner?
    onTodoChecked: (Todo, Boolean) -> Unit      // whom to tell on tap
) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(todos, key = { it.id }) { todo ->
                TodoItem(todo) { isChecked -> onTodoChecked(todo, isChecked) }
            }
        }
        if (isLoading) {
            CircularProgressIndicator(Modifier.align(Alignment.Center))
        }
    }
}

@Composable
fun TodoItem(todo: Todo, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
        .toggleable(
            value = todo.completed,
            onValueChange = onCheckedChange,
            role = Role.Checkbox
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = todo.title, modifier = Modifier.weight(1f))
        Checkbox(checked = todo.completed, onCheckedChange = onCheckedChange)
    }
}
