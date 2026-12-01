package com.medialiteracy

import com.medialiteracy.flagging.HeadlineFlagger
import com.medialiteracy.flagging.RulePackLoader
import com.medialiteracy.model.FlagLevel
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * The README shows what the engine prints for a few headlines. Those examples
 * are the first thing a reader tries, so they must match the engine exactly:
 * a rule change that moves a highlight, a rule id or a question fails here
 * until the README is updated with it.
 */
class ReadmeExamplesTest {

    private val readme = File("../README.md").readText().replace("\r\n", "\n")
    private val flagger = HeadlineFlagger(RulePackLoader.loadDefault())

    @Test
    fun `the diagram at the top underlines what the engine flags`() {
        val block = Regex("```\n(.+)\n([ ^]+)\n(.+)\n").find(readme) ?: error("README: diagram not found")
        val (headline, underline, labels) = block.destructured
        val drawn = Regex("""\^+""").findAll(underline).map { it.range }.toList()
        val hits = flagger.flag(headline).hits.sortedBy { it.range.first }
        assertEquals(hits.map { it.range }, drawn, "README diagram: underlines vs the engine's ranges")
        for (hit in hits) {
            assertTrue(labels.substring(hit.range.first).startsWith(hit.category.displayName), "README diagram: label under ${hit.matchedText}")
        }
    }

    @Test
    fun `the Try it output is what the engine prints`() {
        val headline = Regex("""--args="flag '([^']+)'"""").find(readme)?.groupValues?.get(1) ?: error("README: Try it command not found")
        val shown = readme.substringAfter("Then you get:").substringAfter("```\n").substringBefore("```").trimEnd().lines()
        val result = flagger.flag(headline)
        val expected = buildList {
            add(headline)
            add("  ${result.level}")
            for (hit in result.hits) {
                add("  ${hit.category.displayName}: \"${hit.matchedText}\" at ${hit.range.first}..${hit.range.last}")
                add("    Ask yourself: ${hit.askYourself}")
                add("    Rule: ${hit.ruleId}")
            }
        }
        assertEquals(expected, shown, "README 'Try it' output")
    }

    @Test
    fun `the plain headline is left alone`() {
        val headline = Regex("""A plain headline such as "([^"]+)" comes back as `Not flagged.`""").find(readme)?.groupValues?.get(1)
            ?: error("README: plain headline sentence not found")
        assertEquals(FlagLevel.NONE, flagger.flag(headline).level, headline)
    }
}
