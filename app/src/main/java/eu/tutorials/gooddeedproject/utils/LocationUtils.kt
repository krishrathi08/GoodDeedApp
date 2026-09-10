package eu.tutorials.gooddeedproject.utils

import com.google.android.gms.maps.model.LatLng

/**
 * Known event locations around Bhopal. More specific names must come before shorter
 * ones that they contain (e.g. "Shahpura Park" before "Shahpura").
 */
private val knownLocations: List<Pair<String, LatLng>> = listOf(
    "Upper Lake" to LatLng(23.2532, 77.3382),
    "DB City Mall" to LatLng(23.2330, 77.4301),
    "Arera Colony" to LatLng(23.2111, 77.4329),
    "Bhopal Railway Station" to LatLng(23.2672, 77.4129),
    "Shahpura Park" to LatLng(23.2096, 77.4331),
    "Shahpura" to LatLng(23.1952, 77.4264),
    "Bharat Bhavan" to LatLng(23.2470, 77.3925),
    "T.T. Nagar Stadium" to LatLng(23.2383, 77.4011),
    "Kolar Dam" to LatLng(22.9595, 77.3461),
    "Hamidia Hospital" to LatLng(23.2642, 77.3970),
    "Barkatullah University" to LatLng(23.2058, 77.4522),
    "MP Nagar" to LatLng(23.2351, 77.4332),
    "Bhopal City Center" to LatLng(23.2361, 77.4350),
    "New Market" to LatLng(23.2370, 77.4032),
    "Ashoka Garden" to LatLng(23.2646, 77.4330),
    "Sethani Ghat" to LatLng(22.7533, 77.7249),
    "Old City, Bhopal" to LatLng(23.2591, 77.4126),
    "Aastha Old Age Home" to LatLng(23.1994, 77.4207),
    "District Court, Bhopal" to LatLng(23.2546, 77.4024),
    "Rural Bhopal Outskirts" to LatLng(23.1745, 77.3314),
    "Gauhar Mahal" to LatLng(23.2508, 77.3957),
    "Transport Nagar" to LatLng(23.2163, 77.4475),
    "Red Cross Hospital" to LatLng(23.2400, 77.4182),
    "Rahat Bhopal Warehouse" to LatLng(23.2180, 77.4505),
)

/** Returns the coordinates of the first known place named in [locationName], or null. */
fun getLatLngForLocation(locationName: String): LatLng? =
    knownLocations.firstOrNull { (name, _) -> locationName.contains(name, ignoreCase = true) }?.second
