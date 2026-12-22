package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.presentation.ui.component.TodoCard
import com.example.todolist.presentation.viewmodel.TodoUiState

@Composable
fun TodoListScreen(state: TodoUiState, onOpen: (Int) -> Unit, onToggle: (Int) -> Unit, onRetry: () -> Unit) {
    LazyColumn(Modifier.fillMaxSize().testTag("tasks"), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Мои задачи", style = MaterialTheme.typography.headlineLarge)
            Text("Выполнено: ${state.tasks.count { it.isCompleted }} из ${state.tasks.size}")
        }
        if (state.loading) item { CircularProgressIndicator() }
        state.error?.let { error -> item { Text(error); Button(onClick = onRetry) { Text("Повторить") } } }
        if (!state.loading && state.error == null && state.tasks.isEmpty()) item { Text("Задач пока нет") }
        items(state.tasks, key = { it.id }) { task ->
            TodoCard(task, { onOpen(task.id) }, { onToggle(task.id) })
        }
    }
}
