package com.example.todolist.presentation.ui.screen

import androidx.compose.material3.Surface
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.theme.Module3Theme
import com.example.todolist.presentation.viewmodel.TodoUiState

private val sample = listOf(
    TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
    TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
    TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
)

@Preview(widthDp = 360, heightDp = 740, name = "Главная")
@Composable private fun HomePreview() {
    Module3Theme { Surface { HomeScreen(onOpen = {}) } }
}

@Preview(widthDp = 360, heightDp = 560, name = "Список задач")
@Composable private fun ListPreview() {
    Module3Theme { Surface { TodoListScreen(TodoUiState(sample, false), {}, {}, {}) } }
}

@Preview(widthDp = 360, heightDp = 440, name = "Карточка ночью")
@Composable private fun DetailPreview() {
    Module3Theme(dark = true) { Surface { TodoDetailScreen(sample.first(), false) {} } }
}

@Preview(widthDp = 360, heightDp = 480, name = "Счётчик")
@Composable private fun CountPreview() {
    Module3Theme { Surface { CounterContent(3) {} } }
}

@Preview(widthDp = 390, heightDp = 650, name = "Телефон")
@Composable private fun CompactPreview() {
    Module3Theme { Surface { AdaptiveScreen(WindowWidthSizeClass.Compact) } }
}

@Preview(widthDp = 720, heightDp = 420, name = "Среднее окно")
@Composable private fun MediumPreview() {
    Module3Theme { Surface { AdaptiveScreen(WindowWidthSizeClass.Medium) } }
}

@Preview(widthDp = 960, heightDp = 520, name = "Планшет")
@Composable private fun ExpandedPreview() {
    Module3Theme { Surface { AdaptiveScreen(WindowWidthSizeClass.Expanded) } }
}
