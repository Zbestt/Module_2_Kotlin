package com.example.todolist.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.*
import com.example.todolist.presentation.viewmodel.TodoViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.todolist.presentation.ui.screen.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModuleNavHost(width: WindowWidthSizeClass) {
    val navController = rememberNavController()
    val context = LocalContext.current.applicationContext
    val factory = remember(context) {
        viewModelFactory {
            initializer {
                val source = TodoJsonDataSource(context)
                val repository = TodoRepositoryImpl { withContext(Dispatchers.IO) { source.getTodos() } }
                TodoViewModel(GetTodosUseCase(repository), ToggleTodoUseCase(repository))
            }
        }
    }
    val todoModel: TodoViewModel = viewModel(factory = factory)
    val todoState by todoModel.state.collectAsStateWithLifecycle()
    val entry by navController.currentBackStackEntryAsState()
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Модуль 3") },
            navigationIcon = {
                if (entry != null && entry?.destination?.route != "home") TextButton(onClick = { navController.popBackStack() }) { Text("Назад") }
            }
        )
    }) { padding ->
        NavHost(navController, startDestination = "home", modifier = Modifier.padding(padding)) {
            composable("home") { HomeScreen(onOpen = { navController.navigate(it) { launchSingleTop = true } }) }
            composable("details") { DetailsScreen() }
            composable("counter") { CounterScreen() }
            composable("adaptive") { AdaptiveScreen(width) }
            composable("lifecycle") { InfoScreen("Жизненный цикл", "Откройте Logcat и отфильтруйте Module3Lifecycle. Сверните, восстановите приложение и поверните экран.") }
            composable("git") { InfoScreen("Тесты и Git", "Модульные тесты проверяют данные и счётчик. UI-тесты проверяют список, отметки, переходы и пересоздание экрана.") }
            composable("todos") {
                TodoListScreen(todoState, { navController.navigate("todo/$it") }, { todoModel.toggle(it) }, { todoModel.refresh() })
            }
            composable("todo/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) { backStack ->
                val id = backStack.arguments?.getInt("id")
                TodoDetailScreen(todoState.tasks.firstOrNull { it.id == id }, todoState.loading) { navController.popBackStack() }
            }
        }
    }
}
