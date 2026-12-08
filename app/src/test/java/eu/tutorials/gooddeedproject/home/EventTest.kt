package eu.tutorials.gooddeedproject.home

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class EventTest {
    @Test
    fun defaultsAreEmpty() {
        val event = Event()
        assertEquals("", event.id)
        assertEquals(0L, event.date)
        assertEquals(0, event.durationInHours)
        assertTrue(event.registeredUserIds.isEmpty())
    }

    @Test
    fun copyKeepsOtherFields() {
        val event = Event(id = "e1", title = "Beach cleanup", registeredUserIds = listOf("u1"))
        val updated = event.copy(registeredUserIds = event.registeredUserIds + "u2")
        assertEquals("Beach cleanup", updated.title)
        assertEquals(listOf("u1", "u2"), updated.registeredUserIds)
    }
}
