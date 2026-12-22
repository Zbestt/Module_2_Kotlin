package com.example.todolist

import com.example.todolist.data.local.TodoParser
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.*
import org.junit.Assert.*
import org.junit.Test

class TodoRepositoryTest {
    private fun readAsset() = requireNotNull(javaClass.getResourceAsStream("/todos.json"))
        .bufferedReader().use(TodoParser::parse)

    @Test fun getTodosReturnsThreeTasks() = runBlocking {
        val get = GetTodosUseCase(TodoRepositoryImpl { readAsset() })
        val tasks = get()
        assertEquals(3, tasks.size)
        assertEquals(listOf(1, 2, 3), tasks.map { it.id })
        assertEquals(listOf("Купить молоко", "Позвонить маме", "Сделать ДЗ по Android"),
            tasks.map { it.title })
        assertEquals(listOf(false, true, false), tasks.map { it.isCompleted })
    }

    @Test fun toggleChangesOnlySelectedTask() = runBlocking {
        var reads = 0
        val repository = TodoRepositoryImpl { reads++; readAsset() }
        val get = GetTodosUseCase(repository)
        val toggle = ToggleTodoUseCase(repository)
        val before = get()
        toggle(1)
        val after = get()
        assertTrue(after.first().isCompleted)
        assertEquals(before.drop(1), after.drop(1))
        assertEquals(2, after.count { it.isCompleted })
        toggle(1)
        assertEquals(before, get())
        assertEquals(1, reads)
    }

    @Test fun unknownIdLeavesListUnchanged() = runBlocking {
        val repo = TodoRepositoryImpl { readAsset() }
        val before = repo.getTodos()
        repo.toggleTodo(999)
        assertEquals(before, repo.getTodos())
    }

    @Test fun emptySourceRemainsEmpty() = runBlocking {
        val repo = TodoRepositoryImpl { emptyList() }
        repo.toggleTodo(1)
        assertTrue(repo.getTodos().isEmpty())
    }

    @Test fun parallelTogglesAreSerialized() = runBlocking {
        val repo = TodoRepositoryImpl { readAsset() }
        val before = repo.getTodos()
        coroutineScope { repeat(100) { launch(Dispatchers.Default) { repo.toggleTodo(1) } } }
        assertEquals(before, repo.getTodos())
    }

    @Test(expected = IllegalArgumentException::class)
    fun duplicateIdsAreRejected() {
        val item = """{"id":1,"title":"А","description":"Б","isCompleted":false}"""
        TodoParser.parse("[$item,$item]".reader())
    }
}
