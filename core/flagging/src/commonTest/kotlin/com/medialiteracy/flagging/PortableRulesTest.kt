package com.medialiteracy.flagging

import com.medialiteracy.model.ArticleContext
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Runs on every platform the engine targets (JVM and iOS), so a regex feature
 * a platform reads differently (lookbehind, Unicode classes, inline flags)
 * shows up as a failed test instead of a different verdict in an app. The
 * first flag call builds every pattern in [Signals], so a pattern a platform
 * cannot compile fails here too. Each case is also in edge-cases.tsv, which
 * runs on the JVM only.
 */
class PortableRulesTest {
    private val flagger = HeadlineFlagger(RulePackLoader.loadDefault())

    private fun techniques(headline: String): Set<String> =
        flagger.flag(headline, ArticleContext()).hits.map { it.category.id }.toSet()

    @Test
    fun `the bundled rule pack loads`() {
        assertTrue(RulePackLoader.loadDefault().version > 0)
    }

    @Test
    fun `flagged headlines name the same techniques on every platform`() {
        val cases = mapOf(
            "Scientists Discover One Weird Trick You Won't Believe" to "curiosity_gap",
            "Thousands could have been exposed to measles at airport" to "speculative_hedge",
            "Taylor Swift reveals how and why she quit the show" to "curiosity_gap",
            "Ask Amy: My sister won't speak to me after the wedding. Should I apologize?" to "curiosity_gap",
            "The meat industry just lost a big fight over one of its cruelest practices" to "curiosity_gap",
            "The A.I. Emergency Is Here: Break Glass Now" to "manufactured_fear",
            "Exotic Animal Cafes Are Leapfrogging From Asia to the US—and Causing Problems" to "curiosity_gap",
        )
        val wrong = cases.filter { (headline, technique) -> technique !in techniques(headline) }
        assertEquals(emptyMap(), wrong, "headlines missing their technique")
    }

    @Test
    fun `honest headlines stay unflagged on every platform`() {
        val honest = listOf(
            "Nvidia’s top lawyer told lawmakers he can’t explain why Jensen Huang took personal devices to China",
            "Could A.I. Help Struggling American Farmers?",
            "Trump Accounts could get SpaceX shares within a week, Musk says",
            "Chinese chef's U.S. death sparks outrage in China as Asian stars pay tribute",
            "Lego is beginning to ship 3D-printed parts, like this working clock gearbox",
            "The great RPG debate: Should we give crafting in RPGs the boot?",
        )
        val flagged = honest.filter { flagger.flag(it, ArticleContext()).isFlagged }
        assertEquals(emptyList(), flagged, "honest headlines that were flagged")
    }
}
