package com.example.todolist.data.repository

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class TodoRepositoryImpl(private val load: suspend () -> List<TodoItemDto>) : TodoRepository {
    private val mutex = Mutex()
    private var cache: List<TodoItem>? = null
    private suspend fun initialized(): List<TodoItem> =
        cache ?: load().map { it.toDomain() }.also { cache = it }

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock { initialized().toList() }
    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            cache = initialized().map { if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it }
        }
    }
}
