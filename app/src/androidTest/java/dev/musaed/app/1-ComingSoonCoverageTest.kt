package dev.musaed.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dev.musaed.app.ui.ComingSoonScreen
import dev.musaed.app.ui.theme.MusaedTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

/** This composable has no navigation route on coverage, so mount the real component directly. */
class ComingSoonCoverageTest {
    @get:Rule val compose = createComposeRule()

    @Test
    fun placeholderDisplaysTheProvidedCopyAndInvokesBackExactlyOnce() {
        var backCount = 0
        compose.setContent {
            MusaedTheme {
                ComingSoonScreen("شاشة تجريبية", "هذا النص لاختبار الشاشة فقط.") { backCount++ }
            }
        }
        compose.onNodeWithText("شاشة تجريبية").assertIsDisplayed()
        compose.onNodeWithText("مش في النسخة دي لسه").assertIsDisplayed()
        compose.onNodeWithText("هذا النص لاختبار الشاشة فقط.").assertIsDisplayed()
        compose.onNodeWithContentDescription("رجوع").performClick()
        compose.runOnIdle { assertEquals(1, backCount) }
    }
}
