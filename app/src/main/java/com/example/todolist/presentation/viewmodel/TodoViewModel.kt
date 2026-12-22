package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TodoUiState(val tasks: List<TodoItem> = emptyList(), val loading: Boolean = true, val error: String? = null)

class TodoViewModel(private val getTodos: GetTodosUseCase, private val toggleTodo: ToggleTodoUseCase) : ViewModel() {
    private val mutableState = MutableStateFlow(TodoUiState())
    val state = mutableState.asStateFlow()

    init { refresh() }

    fun refresh() = viewModelScope.launch { update() }
    fun toggle(id: Int) = viewModelScope.launch { update { toggleTodo(id) } }

    private suspend fun update(action: suspend () -> Unit = {}) {
        try {
            action()
            mutableState.value = TodoUiState(tasks = getTodos(), loading = false)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            mutableState.value = mutableState.value.copy(loading = false, error = "Не удалось получить задачи")
        }
    }
}
