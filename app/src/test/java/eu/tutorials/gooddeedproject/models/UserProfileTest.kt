package eu.tutorials.gooddeedproject.models

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UserProfileTest {
    @Test
    fun newProfileIsAVolunteerWithNoActivity() {
        val profile = UserProfile()
        assertEquals("USER", profile.userType)
        assertEquals(0, profile.totalHours)
        assertEquals(0, profile.eventsAttended)
        assertEquals(0, profile.ngosHelped)
        assertTrue(profile.participatedEventIds.isEmpty())
        assertTrue(profile.skills.isEmpty())
    }
}
