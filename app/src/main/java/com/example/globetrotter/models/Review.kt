package com.example.globetrotter.models

import java.io.Serializable

data class Review(
    val id: String = "",
    val clientName: String,
    val clientRole: String = "Voyageur Vérifié",
    val rating: Float = 5.0f,
    val comment: String,
    val avatarUrl: String = ""
) : Serializable