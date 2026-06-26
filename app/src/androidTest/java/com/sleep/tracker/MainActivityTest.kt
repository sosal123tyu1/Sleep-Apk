package com.sleep.tracker

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.assertIsDisplayed
import org.junit.Rule
import org.junit.Test

class MainActivityTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun greeting_displaysCorrectText_withNormalInput() {
        // Arrange
        val name = "Android"

        // Act
        composeTestRule.setContent {
            Greeting(name = name)
        }

        // Assert
        composeTestRule.onNodeWithText("Hello Android!").assertIsDisplayed()
    }

    @Test
    fun greeting_displaysCorrectText_withEmptyInput() {
        // Arrange
        val name = ""

        // Act
        composeTestRule.setContent {
            Greeting(name = name)
        }

        // Assert
        composeTestRule.onNodeWithText("Hello !").assertIsDisplayed()
    }

    @Test
    fun greeting_displaysCorrectText_withSpecialCharacters() {
        // Arrange
        val name = "@#\$%"

        // Act
        composeTestRule.setContent {
            Greeting(name = name)
        }

        // Assert
        composeTestRule.onNodeWithText("Hello @#\$%!").assertIsDisplayed()
    }
}
