package com.example.globetrotter.models

import java.io.Serializable

data class Voyage(
    val id: String,
    val titre: String,
    val pays: String,
    val prix: Double,
    val duree: String,
    val placesDispo: Int,
    val description: String,
    val imageUrl: String,
    val itineraire: List<String>,
    val rating: Float = 4.8f,
    val reviewsCount: Int = 320,
    val galerieImages: List<String> = emptyList()
) : Serializable