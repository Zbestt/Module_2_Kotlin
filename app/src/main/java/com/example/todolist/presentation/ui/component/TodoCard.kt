package com.example.todolist.presentation.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoCard(todo: TodoItem, onOpen: () -> Unit, onToggle: () -> Unit) {
    Card(onClick = onOpen, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = todo.isCompleted, onCheckedChange = { onToggle() },
                modifier = Modifier.semantics { contentDescription = "Статус: ${todo.title}" })
            Column(Modifier.weight(1f).padding(start = 8.dp)) {
                Text(todo.title, style = MaterialTheme.typography.titleMedium)
                Text(todo.description, style = MaterialTheme.typography.bodyMedium)
                Text(if (todo.isCompleted) "Выполнено" else "В работе", color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
