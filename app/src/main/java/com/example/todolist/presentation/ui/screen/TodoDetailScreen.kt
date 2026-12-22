package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(task: TodoItem?, loading: Boolean, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        when {
            loading -> CircularProgressIndicator()
            task == null -> Text("Задача не найдена")
            else -> {
                Text(task.title, style = MaterialTheme.typography.headlineLarge)
                Text("Описание", style = MaterialTheme.typography.titleMedium)
                Text(task.description)
                Text("Статус: " + if (task.isCompleted) "Выполнено" else "В работе")
            }
        }
        Button(onClick = onBack) { Text("К списку") }
    }
}
