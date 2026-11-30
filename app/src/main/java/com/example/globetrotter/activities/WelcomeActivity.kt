package com.example.globetrotter.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.globetrotter.R
import com.google.android.material.button.MaterialButton

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        // Chargement de l'image de fond (plage au coucher du soleil)
        findViewById<ImageView>(R.id.imgWelcomeBg).load(
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=1000&q=85"
        ) {
            crossfade(true)
        }

        // 1. Bouton "Se connecter à votre compte" -> LoginActivity
        findViewById<MaterialButton>(R.id.btnLoginWelcome).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        // 2. Bouton "Explorer sans compte ➔" -> CatalogueActivity
        findViewById<MaterialButton>(R.id.btnExploreGuest).setOnClickListener {
            val intent = Intent(this, CatalogueActivity::class.java).apply {
                putExtra("MODE_INVITE", true)
            }
            startActivity(intent)
        }

        // 3. Lien "S'inscrire" -> LoginActivity
        findViewById<TextView>(R.id.tvRegisterLink).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}