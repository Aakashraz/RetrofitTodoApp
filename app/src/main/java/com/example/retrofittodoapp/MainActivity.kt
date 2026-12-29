package com.example.retrofittodoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.retrofittodoapp.ui.theme.RetrofitTodoAppTheme
import com.example.retrofittodoapp.uicomponent.TodoScreen
import com.example.retrofittodoapp.uicomponent.TodoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RetrofitTodoAppTheme {

                val vm: TodoViewModel = viewModel()
                Box(Modifier.safeDrawingPadding()) {
                    val error = vm.errorMessage
                    if (error !=null) Text(error)
                    else Column {
                        Button(
                            onClick = { vm.addTodo("Learn new new POST")},
                            enabled = !vm.isLoading         // no double taps while busy
                        ) {
                            Text("Add Todo")
                        }
                        vm.postError?.let { Text(it) }
                        // ?. means "continue only if not null".
                        // let { } runs the block with that value, called it.

                        TodoScreen(
                            vm.todos, vm.isLoading, vm::onTodoChecked
                        )
                    }
                }
            }
        }
    }
}

