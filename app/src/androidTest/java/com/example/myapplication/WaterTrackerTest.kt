package com.example.myapplication

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testAddWaterButtonExistsAndWorks() {
        composeTestRule.setContent { WaterTracker() }

        // 1) Проверяем наличие кнопки
        composeTestRule.onNodeWithText("+250 мл").assertIsDisplayed()

        // 2) Нажимаем 1 раз
        composeTestRule.onNodeWithText("+250 мл").performClick()

        // 3) Проверяем, что счётчик показал 250 мл
        composeTestRule.onNodeWithText("250 мл").assertIsDisplayed()

        // 4) Нажимаем ещё раз
        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("500 мл").assertIsDisplayed()
    }

    @Test
    fun testEndDayButtonExistsAndWorks() {
        composeTestRule.setContent { WaterTracker() }

        // Проверяем наличие кнопки "Завершить день"
        composeTestRule.onNodeWithText("Завершить день").assertIsDisplayed()

        // Нажимаем её
        composeTestRule.onNodeWithText("Завершить день").performClick()

        // Счётчик воды сбросился в 0
        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
    }

    @Test
    fun testStreakDaysCounter() {
        composeTestRule.setContent { WaterTracker() }

        // Проверяем начальное значение дней
        composeTestRule.onNodeWithText("Дней подряд: 0").assertIsDisplayed()

        // Пьём 1500 мл (6 раз по 250)
        repeat(6) {
            composeTestRule.onNodeWithText("+250 мл").performClick()
        }
        composeTestRule.onNodeWithText("1500 мл").assertIsDisplayed()

        // Завершаем день
        composeTestRule.onNodeWithText("Завершить день").performClick()

        // Счётчик дней вырос до 1
        composeTestRule.onNodeWithText("Дней подряд: 1").assertIsDisplayed()
    }

    @Test
    fun testStreakResetsWhenUnder1500() {
        composeTestRule.setContent { WaterTracker() }

        // Делаем "хороший" день (1500 мл)
        repeat(6) {
            composeTestRule.onNodeWithText("+250 мл").performClick()
        }
        composeTestRule.onNodeWithText("Завершить день").performClick()
        composeTestRule.onNodeWithText("Дней подряд: 1").assertIsDisplayed()

        // Делаем "плохой" день (только 250 мл)
        composeTestRule.onNodeWithText("+250 мл").performClick()
        composeTestRule.onNodeWithText("Завершить день").performClick()

        // Счётчик обнулился
        composeTestRule.onNodeWithText("Дней подряд: 0").assertIsDisplayed()
    }
}
