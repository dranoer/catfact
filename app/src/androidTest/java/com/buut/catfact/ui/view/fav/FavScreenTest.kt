package com.buut.catfact.ui.view.fav

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.buut.catfact.ui.model.FactUiModel
import com.buut.catfact.ui.theme.CatfactTheme
import org.junit.Rule
import org.junit.Test

class FavScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun given_favs_list_when_screen_is_displayed_then_all_facts_are_visible() {
        // given
        val favs = listOf(
            FactUiModel(fact = "Fact 1", length = 10, isFav = true),
            FactUiModel(fact = "Fact 2", length = 10, isFav = true)
        )

        // when
        composeTestRule.setContent {
            CatfactTheme {
                FavContent(favs = favs)
            }
        }

        // then
        composeTestRule.onNodeWithText("Fact 1").assertIsDisplayed()
        composeTestRule.onNodeWithText("Fact 2").assertIsDisplayed()
    }

    @Test
    fun given_empty_favs_list_when_screen_is_displayed_then_no_facts_are_visible() {
        // given
        val favs = emptyList<FactUiModel>()

        // when
        composeTestRule.setContent {
            CatfactTheme {
                FavContent(favs = favs)
            }
        }

        // then
        composeTestRule.onNodeWithText("Fact 1").assertDoesNotExist()
    }
}