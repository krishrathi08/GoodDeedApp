package eu.tutorials.gooddeedproject

import org.junit.Assert.assertEquals
import org.junit.Test

class UserTypeTest {
    @Test
    fun hasTheFourExpectedValues() {
        assertEquals(
            listOf("USER", "ORGANIZER", "UNKNOWN", "LOADING"),
            UserType.values().map { it.name }
        )
    }

    @Test
    fun valueOfMatchesTheStringStoredInFirestore() {
        assertEquals(UserType.USER, UserType.valueOf("USER"))
        assertEquals(UserType.ORGANIZER, UserType.valueOf("ORGANIZER"))
    }
}
