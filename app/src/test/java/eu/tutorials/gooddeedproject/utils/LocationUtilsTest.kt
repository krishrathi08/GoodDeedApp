package eu.tutorials.gooddeedproject.utils

import org.junit.Assert.assertEquals
import org.junit.Test

class LocationUtilsTest {
    @Test
    fun returnsCoordinatesForAKnownPlace() {
        val result = getLatLngForLocation("Upper Lake")
        assertEquals(23.2532, result!!.latitude, 0.0001)
        assertEquals(77.3382, result.longitude, 0.0001)
    }

    @Test
    fun matchesWhenThePlaceIsPartOfALongerAddress() {
        val result = getLatLngForLocation("Near Bharat Bhavan, Shamla Hills")
        assertEquals(23.2470, result!!.latitude, 0.0001)
    }
}
