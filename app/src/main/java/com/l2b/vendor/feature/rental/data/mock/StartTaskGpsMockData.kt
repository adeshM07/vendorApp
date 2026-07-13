package com.l2b.vendor.feature.rental.data.mock

/**
 * Mock geofence + coordinates for operator start/end task location verification.
 * Replace with real GPS / geofence API integration later.
 */
object StartTaskGpsMockData {
    const val VERIFICATION_DELAY_MS = 2_000L
    private const val GEOFENCE_RADIUS_METERS = 500.0

    data class GeoPoint(
        val latitude: Double,
        val longitude: Double,
    )

    data class StartTaskSiteLocation(
        val bookingId: String,
        val siteName: String,
        val siteCoordinate: GeoPoint,
        val operatorCoordinate: GeoPoint,
    )

    private val siteLocations = mapOf(
        "act-1" to StartTaskSiteLocation(
            bookingId = "act-1",
            siteName = "Vasanth Nagar, Bengaluru",
            siteCoordinate = GeoPoint(12.9896, 77.5962),
            operatorCoordinate = GeoPoint(12.9898, 77.5960),
        ),
        "act-2" to StartTaskSiteLocation(
            bookingId = "act-2",
            siteName = "Indiranagar, Bengaluru",
            siteCoordinate = GeoPoint(12.9784, 77.6408),
            operatorCoordinate = GeoPoint(12.9786, 77.6405),
        ),
        "op-active-1" to StartTaskSiteLocation(
            bookingId = "op-active-1",
            siteName = "Vasanth Nagar, Bengaluru",
            siteCoordinate = GeoPoint(12.9896, 77.5962),
            operatorCoordinate = GeoPoint(12.9898, 77.5960),
        ),
        "op-active-2" to StartTaskSiteLocation(
            bookingId = "op-active-2",
            siteName = "Indiranagar, Bengaluru",
            siteCoordinate = GeoPoint(12.9784, 77.6408),
            operatorCoordinate = GeoPoint(12.9786, 77.6405),
        ),
    )

    private val defaultSite = StartTaskSiteLocation(
        bookingId = "default",
        siteName = "Vasanth Nagar, Bengaluru",
        siteCoordinate = GeoPoint(12.9896, 77.5962),
        operatorCoordinate = GeoPoint(12.9898, 77.5960),
    )

    fun siteLocationFor(bookingId: String): StartTaskSiteLocation =
        siteLocations[bookingId] ?: defaultSite.copy(bookingId = bookingId)

    fun isOperatorWithinGeofence(bookingId: String): Boolean {
        val site = siteLocationFor(bookingId)
        val distanceMeters = haversineDistanceMeters(
            site.operatorCoordinate,
            site.siteCoordinate,
        )
        return distanceMeters <= GEOFENCE_RADIUS_METERS
    }

    private fun haversineDistanceMeters(
        from: GeoPoint,
        to: GeoPoint,
    ): Double {
        val earthRadiusMeters = 6_371_000.0
        val latDelta = Math.toRadians(to.latitude - from.latitude)
        val lonDelta = Math.toRadians(to.longitude - from.longitude)
        val fromLat = Math.toRadians(from.latitude)
        val toLat = Math.toRadians(to.latitude)

        val a = Math.sin(latDelta / 2) * Math.sin(latDelta / 2) +
            Math.cos(fromLat) * Math.cos(toLat) *
            Math.sin(lonDelta / 2) * Math.sin(lonDelta / 2)
        val c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a))
        return earthRadiusMeters * c
    }
}
