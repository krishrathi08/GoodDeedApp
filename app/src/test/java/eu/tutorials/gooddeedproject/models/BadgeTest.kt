package eu.tutorials.gooddeedproject.models

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class BadgeTest {
    @Test
    fun badgeIsNotEarnedByDefault() {
        val badge = Badge(BadgeId.FIRST_STEP, "First Step", "Join your first event", 0)
        assertFalse(badge.isEarned)
    }

    @Test
    fun hasFiveBadgeIds() {
        assertEquals(5, BadgeId.values().size)
    }
}
