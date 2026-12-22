package com.example.todolist.data.local

import android.content.Context
import com.example.todolist.data.model.TodoItemDto

class TodoJsonDataSource(private val context: Context) {
    fun getTodos(): List<TodoItemDto> =
        context.assets.open("todos.json").bufferedReader().use(TodoParser::parse)
}
