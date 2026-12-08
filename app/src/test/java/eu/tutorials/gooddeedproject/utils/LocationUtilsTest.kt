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

    @Test
    fun isCaseInsensitive() {
        assertEquals(getLatLngForLocation("Kolar Dam"), getLatLngForLocation("kolar DAM"))
    }

    @Test
    fun returnsNullForAnUnknownPlace() {
        assertEquals(null, getLatLngForLocation("Atlantis"))
    }

    @Test
    fun shahpuraParkIsNotShadowedByShahpura() {
        val park = getLatLngForLocation("Shahpura Park")!!
        val area = getLatLngForLocation("Shahpura")!!
        assertEquals(23.2096, park.latitude, 0.0001)
        assertEquals(23.1952, area.latitude, 0.0001)
    }
}
