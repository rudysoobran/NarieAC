package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("NarieAC", appName)
    }

    @Test
    fun `remote controls and code scanner work end to end`() {
        composeRule.waitUntil(timeoutMillis = 5000) {
            composeRule.onAllNodesWithTag("power_toggle_button").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithTag("power_toggle_button").assertIsDisplayed()
        composeRule.onNodeWithTag("temp_up_button").assertIsDisplayed().performClick()
        composeRule.waitForIdle()

        // Open step-by-step code scanner and try next code
        composeRule.onNodeWithTag("open_scanner_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("scan_next_code_button").assertIsDisplayed().performClick()
        composeRule.waitForIdle()

        // Navigate to Brands tab and verify search field
        composeRule.onNodeWithTag("nav_brands").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("brand_search_input").assertIsDisplayed()
    }

    @Test
    fun `full screen qr code renders for github repository`() {
        composeRule.waitUntil(timeoutMillis = 5000) {
            composeRule.onAllNodesWithTag("power_toggle_button").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithTag("nav_units").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("units_qr_button").assertIsDisplayed().performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("full_screen_qr_root").assertIsDisplayed()
        composeRule.onNodeWithTag("qr_repo_input")
            .performScrollTo()
            .assertIsDisplayed()
            .performTextInput("octocat/NarieAC")
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("qr_apply_url_button")
            .performScrollTo()
            .performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("qr_code_canvas", useUnmergedTree = true)
            .performScrollTo()
            .assertIsDisplayed()

        composeRule.onNodeWithTag("qr_code_card")
            .performScrollTo()
            .performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("pure_qr_code_canvas", useUnmergedTree = true).assertIsDisplayed()
    }
}
