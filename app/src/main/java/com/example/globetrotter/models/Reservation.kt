package com.example.globetrotter.models

import java.io.Serializable

data class Reservation(
    val idReservation: String,
    val voyage: Voyage,
    val dateReservation: String,
    val nbPlaces: Int,
    val montantTotal: Double,
    val statut: String = "Confirmé"
) : Serializable