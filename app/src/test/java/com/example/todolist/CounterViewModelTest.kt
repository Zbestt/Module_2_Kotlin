package com.example.todolist

import com.example.todolist.presentation.viewmodel.CounterViewModel
import org.junit.Assert.assertEquals
import org.junit.Test

class CounterViewModelTest {
    @Test fun startsAtZeroAndIncrements() {
        val model = CounterViewModel()
        assertEquals(0, model.count.value)
        repeat(3) { model.increment() }
        assertEquals(3, model.count.value)
    }
}
