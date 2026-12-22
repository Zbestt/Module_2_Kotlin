package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todolist.presentation.viewmodel.CounterViewModel

@Composable
fun CounterScreen(model: CounterViewModel = viewModel()) {
    val value by model.count.collectAsStateWithLifecycle()
    CounterContent(value, model::increment)
}

@Composable
fun CounterContent(value: Int, onIncrement: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("Счётчик", style = MaterialTheme.typography.headlineLarge)
        Text(value.toString(), style = MaterialTheme.typography.displayLarge)
        Button(onClick = onIncrement) { Text("Увеличить") }
        Text("Поверните экран: значение остаётся в ViewModel.")
    }
}

@Composable
fun DetailsScreen() {
    InfoScreen("Details", "Второй экран приложения. Переход выполнен через NavController и NavHost. Для возврата нажмите «Назад».")
}

@Composable
fun InfoScreen(title: String, description: String) {
    Column(Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(title, style = MaterialTheme.typography.headlineLarge)
        Text(description, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun AdaptiveScreen(width: WindowWidthSizeClass) {
    var selected by rememberSaveable { mutableIntStateOf(0) }
    val steps = listOf("Планирование", "Разработка", "Проверка")
    val notes = listOf(
        "Определить требования и подготовить проект.",
        "Создать экраны списка и карточки задачи.",
        "Запустить тесты и сравнить статусы до и после нажатия."
    )
    val list: @Composable (Modifier) -> Unit = { modifier ->
        Card(modifier) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Список", style = MaterialTheme.typography.titleLarge)
                steps.forEachIndexed { index, step ->
                    val click = { selected = index }
                    if (index == selected) {
                        Button(onClick = click) { Text(step) }
                    } else {
                        TextButton(onClick = click) { Text(step) }
                    }
                }
            }
        }
    }
    val detail: @Composable (Modifier) -> Unit = { modifier ->
        Card(modifier) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Детали", style = MaterialTheme.typography.titleLarge)
                Text(steps[selected], style = MaterialTheme.typography.titleMedium)
                Text(notes[selected])
            }
        }
    }
    when (width) {
        WindowWidthSizeClass.Compact -> Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            list(Modifier.fillMaxWidth()); detail(Modifier.fillMaxWidth())
        }
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> Row(
            Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) { list(Modifier.weight(1f)); detail(Modifier.weight(1f)) }
        else -> Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            list(Modifier.fillMaxWidth()); detail(Modifier.fillMaxWidth())
        }
    }
}
