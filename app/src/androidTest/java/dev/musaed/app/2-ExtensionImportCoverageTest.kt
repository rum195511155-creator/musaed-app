package dev.musaed.app

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.onNodeWithText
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
    fun emptyAndNonGitHubInputAreHandledWithoutAnInstall() {
        waitForText("github.com/owner/repo")
        compose.onNodeWithText("افحص").assertIsNotEnabled()
        typeImportUrl("https://example.invalid/fixture/repo")
        compose.onNodeWithText("افحص").assertIsEnabled()
        tapExact("افحص")
        waitForText("الاستيراد من github.com بس. اللينك ده مش GitHub.")
        assertTrue(Graph.extensions.records.value.isEmpty())
        shoot("coverage-extension-import-invalid-host")
        typeImportUrl(" ")
        compose.onNodeWithText("افحص").assertIsNotEnabled()
    }

    private fun typeImportUrl(value: String) {
        val fields = compose.onAllNodes(hasSetTextAction())
        assertEquals(
            "import screen should have exactly one editable field",
            1,
            fields.fetchSemanticsNodes().size
        )
        val field = fields[0]
        runCatching { field.performScrollTo() }
        field.performTextClearance()
        field.performTextInput(value)
        val immediateValue = importFieldValue()
        settle()
        assertEquals(
            "import field kept the typed value after settling (immediately after input: \"$immediateValue\")",
            value,
            importFieldValue()
        )
    }

    private fun importFieldValue(): String {
        val fields = compose.onAllNodes(hasSetTextAction()).fetchSemanticsNodes()
        assertEquals(
            "import screen should have exactly one editable field",
            1,
            fields.size
        )
        return fields.single().config[SemanticsProperties.EditableText].text
    }
}
