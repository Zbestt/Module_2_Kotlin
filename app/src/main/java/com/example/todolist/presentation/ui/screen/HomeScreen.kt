package com.example.todolist.presentation.ui.screen

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.todolist.R

data class PracticeCard(val title: String, val description: String, @DrawableRes val imageRes: Int, val route: String)
private val cards = listOf(
    PracticeCard("Список и тема", "Задания 1–2: карточки, шрифты, формы", R.drawable.ic_task, "details"),
    PracticeCard("Жизненный цикл", "Задание 3: журнал Logcat", R.drawable.ic_task, "lifecycle"),
    PracticeCard("Счётчик", "Задание 4: состояние ViewModel", R.drawable.ic_counter, "counter"),
    PracticeCard("Навигация", "Задание 5: Home → Details", R.drawable.ic_navigation, "details"),
    PracticeCard("Адаптивный макет", "Задание 6: одна или две колонки", R.drawable.ic_layout, "adaptive"),
    PracticeCard("TodoList", "Задание 7: список задач и Clean Architecture", R.drawable.ic_task, "todos"),
    PracticeCard("Тесты и Git", "Задание 8: проверка приложения", R.drawable.ic_navigation, "git")
)

@Composable
fun HomeScreen(onOpen: (String) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("homeList"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Практические задания", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(8.dp))
            Button(onClick = { onOpen("details") }) { Text("Перейти в Details") }
        }
        items(cards, key = { it.title }) { item ->
            Card(onClick = { onOpen(item.route) }, modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Image(painterResource(item.imageRes), contentDescription = null, modifier = Modifier.size(48.dp))
                    Spacer(Modifier.width(16.dp))
                    Column(Modifier.weight(1f)) {
                        Text(item.title, style = MaterialTheme.typography.titleMedium)
                        Text(item.description, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
