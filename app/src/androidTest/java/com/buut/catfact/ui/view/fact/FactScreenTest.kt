package com.buut.catfact.ui.view.fact

import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.buut.catfact.ui.theme.CatfactTheme
import org.junit.Rule
import org.junit.Test

class FactScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun given_fact_is_displayed_when_see_favs_is_clicked_then_navigates_to_favs() {
        // given
        var navigateToFavsCalled = false

        composeTestRule.setContent {
            CatfactTheme {
                FactActions(
                    isFavsEmpty = false,
                    onNewFactClick = {},
                    onSeeFavsClick = { navigateToFavsCalled = true }
                )
            }
        }

        // when
        composeTestRule.onNodeWithText("Favorites").performClick()

        // then
        assert(navigateToFavsCalled)
    }

    @Test
    fun givenNoFavorites_thenSeeFavsButtonIsDisabled() {
        // given
        composeTestRule.setContent {
            CatfactTheme {
                FactActions(
                    isFavsEmpty = true,
                    onNewFactClick = {},
                    onSeeFavsClick = {}
                )
            }
        }

        // then
        composeTestRule.onNodeWithText("Favorites").assertIsNotEnabled()
    }

    @Test
    fun given_favorites_exist_then_see_favs_button_is_enabled() {
        // given
        composeTestRule.setContent {
            CatfactTheme {
                FactActions(
                    isFavsEmpty = false,
                    onNewFactClick = {},
                    onSeeFavsClick = {}
                )
            }
        }

        // then
        composeTestRule.onNodeWithText("Favorites").assertIsEnabled()
    }
}