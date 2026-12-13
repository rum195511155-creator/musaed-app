package dev.musaed.app

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExtensionImportCoverageTest : AppUiTest() {
    override val startRoute = "extensions-import"
    override val manualClock = true

    override fun onBeforeLaunch() = skipOnboarding()

    @Test
    fun nonGitHubInputIsRejectedWithoutAnInstall() {
        waitForText("github.com/owner/repo")
        typeImportUrl("https://example.invalid/fixture/repo")
        compose.onNodeWithText("افحص").assertIsEnabled()
        tapExact("افحص")
        waitForText("الاستيراد من github.com بس. اللينك ده مش GitHub.")
        assertTrue(Graph.extensions.records.value.isEmpty())
        shoot("coverage-extension-import-invalid-host")
    }

    private fun typeImportUrl(value: String) {
        val field = importField("github.com/owner/repo")
        runCatching { field.performScrollTo() }
        field.performClick()
        field.performTextClearance()
        field.performTextInput(value)
        val immediateValue = importFieldValue(value)
        settle()
        assertEquals(
            "import field kept the typed value after settling (immediately after input: \"$immediateValue\")",
            value,
            importFieldValue(value)
        )
    }

    private fun importField(marker: String): SemanticsNodeInteraction {
        val markerText = androidx.compose.ui.test.hasText(marker)
        val fields = compose.onAllNodes(
            hasSetTextAction() and (markerText or androidx.compose.ui.test.hasAnyDescendant(markerText))
        )
        assertEquals(
            "import field should be identified uniquely by \"$marker\"",
            1,
            fields.fetchSemanticsNodes().size
        )
        return fields[0]
    }

    private fun importFieldValue(marker: String): String =
        importField(marker).fetchSemanticsNode().config[SemanticsProperties.EditableText].text
}
