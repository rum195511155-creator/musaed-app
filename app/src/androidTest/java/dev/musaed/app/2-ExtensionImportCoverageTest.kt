package dev.musaed.app

import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import org.junit.Assert.assertTrue
import org.junit.Test

class ExtensionImportCoverageTest : AppUiTest() {
    override val startRoute = "extensions-import"
    override val manualClock = true

    override fun onBeforeLaunch() = skipOnboarding()

    @Test
    fun emptyAndNonGitHubInputAreHandledWithoutAnInstall() {
        waitForText("github.com/owner/repo")
        compose.onNodeWithText("افحص").assertIsNotEnabled()
        typeIntoField(0, "https://example.invalid/fixture/repo")
        compose.onNodeWithText("افحص").assertIsEnabled()
        tapExact("افحص")
        waitForText("الاستيراد من github.com بس. اللينك ده مش GitHub.")
        assertTrue(Graph.extensions.records.value.isEmpty())
        shoot("coverage-extension-import-invalid-host")
        typeIntoField(0, " ")
        compose.onNodeWithText("افحص").assertIsNotEnabled()
    }
}
