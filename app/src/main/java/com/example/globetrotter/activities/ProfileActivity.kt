package com.example.globetrotter.activities

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.globetrotter.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val imgCover = findViewById<ImageView>(R.id.imgProfileCover)
        val imgAvatar = findViewById<ImageView>(R.id.imgProfileAvatar)
        val imgBooking1 = findViewById<ImageView>(R.id.imgBooking1)
        val imgBooking2 = findViewById<ImageView>(R.id.imgBooking2)

        val tvName = findViewById<TextView>(R.id.tvProfileName)
        val tvEmail = findViewById<TextView>(R.id.tvProfileEmail)

        // Chargement des images haute définition
        imgCover.load("https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=800&q=80") {
            crossfade(true)
        }
        imgAvatar.load("https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=400&q=80") {
            crossfade(true)
            error(R.drawable.ic_profile_custom)
        }
        imgBooking1.load("https://images.unsplash.com/photo-1537996194471-e657df975ab4?w=400&q=80") {
            crossfade(true)
        }
        imgBooking2.load("https://images.unsplash.com/photo-1641128324972-af3212f0f6bd?w=400&q=80") {
            crossfade(true)
        }

        // Bouton Retour
        findViewById<MaterialCardView>(R.id.btnProfileBack).setOnClickListener {
            finish()
        }

        // Édition rapide du profil au clic sur le crayon
        findViewById<MaterialCardView>(R.id.btnEditProfile).setOnClickListener {
            val dialogLayout = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(50, 30, 50, 10)
            }

            val inputName = EditText(this).apply {
                hint = "Nom complet"
                setText(tvName.text)
            }
            val inputInfo = EditText(this).apply {
                hint = "Email et ville"
                setText(tvEmail.text)
            }

            dialogLayout.addView(inputName)
            dialogLayout.addView(inputInfo)

            AlertDialog.Builder(this)
                .setTitle("Modifier mon profil")
                .setView(dialogLayout)
                .setPositiveButton("Enregistrer") { _, _ ->
                    val newName = inputName.text.toString().trim()
                    val newInfo = inputInfo.text.toString().trim()
                    if (newName.isNotEmpty()) tvName.text = newName
                    if (newInfo.isNotEmpty()) tvEmail.text = newInfo
                    Toast.makeText(this, "Profil mis à jour", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Annuler", null)
                .show()
        }

        // Navigation vers l'historique complet des réservations
        val openHistory = {
            startActivity(Intent(this, MesVoyagesActivity::class.java))
        }
        findViewById<TextView>(R.id.tvShowAllBookings).setOnClickListener { openHistory() }
        findViewById<MaterialCardView>(R.id.cardBooking1).setOnClickListener { openHistory() }
        findViewById<MaterialCardView>(R.id.cardBooking2).setOnClickListener { openHistory() }

        // Déconnexion -> LoginActivity
        findViewById<MaterialButton>(R.id.btnLogoutProfile).setOnClickListener {
            Toast.makeText(this, "Déconnexion réussie", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
            finish()
        }
    }
}