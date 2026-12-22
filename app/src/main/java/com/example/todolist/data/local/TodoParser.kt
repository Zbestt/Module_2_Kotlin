package com.example.todolist.data.local

import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.Reader

object TodoParser {
    private val type = object : TypeToken<List<TodoItemDto>>() {}.type
    fun parse(input: Reader): List<TodoItemDto> {
        val tasks = requireNotNull(Gson().fromJson<List<TodoItemDto>>(input, type))
        require(tasks.map { it.id }.distinct().size == tasks.size) { "Повтор id" }
        require(tasks.all { it.title.isNotBlank() && it.description.isNotBlank() })
        return tasks
    }
}
