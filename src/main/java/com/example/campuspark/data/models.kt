package com.example.campuspark.data

data class LatLng(val lat: Double, val lng: Double)
data class Entrance(val id: String, val name: String, val location: LatLng)
data class Building(val id: String, val name: String, val location: LatLng)
data class ParkingLot(val id: String, val name: String, val location: LatLng)
