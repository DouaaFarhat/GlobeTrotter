package com.example.globetrotter.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.globetrotter.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        findViewById<ImageView>(R.id.imgLoginBg).load(
            "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=1000&q=85"
        ) {
            crossfade(true)
        }

        val etUsername = findViewById<TextInputEditText>(R.id.etLoginUsername)
        val etPassword = findViewById<TextInputEditText>(R.id.etLoginPassword)

        findViewById<MaterialButton>(R.id.btnLoginSubmit).setOnClickListener {
            val user = etUsername.text.toString().trim()
            val pass = etPassword.text.toString().trim()

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir votre identifiant et mot de passe", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Bienvenue sur GlobeTrotter !", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, HomeActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
            finish()
        }

        findViewById<TextView>(R.id.tvForgotPassword).setOnClickListener {
            Toast.makeText(this, "Un lien de réinitialisation a été envoyé", Toast.LENGTH_SHORT).show()
        }

        findViewById<TextView>(R.id.tvCreateAccount).setOnClickListener {
            Toast.makeText(this, "Entrez vos informations pour créer un compte", Toast.LENGTH_SHORT).show()
        }

        findViewById<MaterialCardView>(R.id.btnLoginBack).setOnClickListener {
            finish()
        }
    }
}