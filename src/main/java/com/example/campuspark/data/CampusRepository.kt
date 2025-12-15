package com.example.campuspark.data

object CampusRepository {
    val entrances = listOf(
        Entrance("north", "North Entrance", LatLng(40.003, -83.015)),
        Entrance("south", "South Entrance", LatLng(39.996, -83.015))
    )

    val buildings = listOf(
        Building("cs", "Computer Science", LatLng(40.0018, -83.014)),
        Building("lib", "Library", LatLng(40.0008, -83.013))
    )

    val parkingLots = listOf(
        ParkingLot("A", "Lot A", LatLng(40.0005, -83.015)),
        ParkingLot("B", "Lot B", LatLng(39.9995, -83.02)),
        ParkingLot("C", "Lot C", LatLng(40.001, -83.01)),
        ParkingLot("D", "Lot D", LatLng(39.9985, -83.0155)),
        ParkingLot("E", "Garage E", LatLng(40.0, -83.0125))
    )
}
