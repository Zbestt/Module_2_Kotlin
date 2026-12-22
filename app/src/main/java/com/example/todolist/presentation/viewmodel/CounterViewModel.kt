package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CounterViewModel : ViewModel() {
    private val current = MutableStateFlow(0)
    val count = current.asStateFlow()

    fun increment() = current.update { it + 1 }
}
