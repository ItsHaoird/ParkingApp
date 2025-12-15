package com.example.campuspark.logic

import com.example.campuspark.data.LatLng
import kotlin.math.*

fun haversine(a: LatLng, b: LatLng): Double {
    val r = 6371000.0
    val dLat = Math.toRadians(b.lat - a.lat)
    val dLng = Math.toRadians(b.lng - a.lng)
    val lat1 = Math.toRadians(a.lat)
    val lat2 = Math.toRadians(b.lat)
    val h = sin(dLat / 2).pow(2) + cos(lat1) * cos(lat2) * sin(dLng / 2).pow(2)
    return r * 2 * atan2(sqrt(h), sqrt(1 - h))
}
