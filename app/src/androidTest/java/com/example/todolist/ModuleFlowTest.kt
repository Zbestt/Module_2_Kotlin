package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ModuleFlowTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()

    private fun openCard(name: String) {
        compose.onNodeWithTag("homeList").performScrollToNode(hasText(name))
        compose.onNodeWithText(name).performClick()
    }

    private fun openTasks() {
        openCard("TodoList")
        compose.waitUntil(5_000) {
            compose.onAllNodesWithText("Выполнено: 1 из 3").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test fun allThreeJsonTasksAreVisible() {
        openTasks()
        val titles = listOf("Купить молоко", "Позвонить маме", "Сделать ДЗ по Android")
        titles.forEach { title ->
            compose.onNodeWithTag("tasks").performScrollToNode(hasText(title))
            compose.onNodeWithText(title).assertIsDisplayed()
        }
    }

    @Test fun checkboxChangesStatusInBothDirections() {
        openTasks()
        val box = compose.onNodeWithContentDescription("Статус: Купить молоко", useUnmergedTree = true)
        box.assertIsOff().performClick()
        box.assertIsOn()
        compose.onNodeWithText("Выполнено: 2 из 3").assertIsDisplayed()
        box.performClick()
        box.assertIsOff()
        compose.onNodeWithText("Выполнено: 1 из 3").assertIsDisplayed()
    }

    @Test fun listToDetailAndBack() {
        openTasks()
        compose.onNodeWithText("Купить молоко").performClick()
        compose.onNodeWithText("Описание").assertIsDisplayed()
        compose.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        compose.onNodeWithText("Статус: В работе").assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithText("Мои задачи").assertIsDisplayed()
        compose.onNodeWithText("Купить молоко").assertIsDisplayed()
    }

    @Test fun homeNavigatesToDetailsAndBack() {
        compose.onNodeWithText("Перейти в Details").performClick()
        compose.onNodeWithText("Details").assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithText("Практические задания").assertIsDisplayed()
    }

    @Test fun counterSurvivesActivityRecreation() {
        openCard("Счётчик")
        repeat(3) { compose.onNodeWithText("Увеличить").performClick() }
        compose.onNodeWithText("3").assertIsDisplayed()
        compose.activityRule.scenario.recreate()
        compose.onNodeWithText("3").assertIsDisplayed()
    }
}
