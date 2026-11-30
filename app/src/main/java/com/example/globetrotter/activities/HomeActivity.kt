package com.example.globetrotter.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.globetrotter.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Chargement de l'image de fond du haut
        findViewById<ImageView>(R.id.imgHeroBg)?.load("https://images.unsplash.com/photo-1552465011-b4e21bf6e79a") { crossfade(true) }

        // Chargement des destinations (Bali, Maldives, USA)
        findViewById<ImageView>(R.id.imgBali)?.load("https://images.unsplash.com/photo-1537996194471-e657df975ab4") { crossfade(true) }
        findViewById<ImageView>(R.id.imgMaldives)?.load("https://images.unsplash.com/photo-1514282401047-d79a71a590e8") { crossfade(true) }
        findViewById<ImageView>(R.id.imgUSA)?.load("https://images.unsplash.com/photo-1496442226666-8d4d0e62e6e9") { crossfade(true) }

        // Chargement des bannières Summer Getaway & Winter Getaway
        findViewById<ImageView>(R.id.imgSummerBanner)?.load("https://images.unsplash.com/photo-1507525428034-b723cf961d3e") { crossfade(true) }
        findViewById<ImageView>(R.id.imgWinterBanner)?.load("https://images.unsplash.com/photo-1551524559-8af4e6624178") { crossfade(true) }

        // Redirections des 3 boutons situés en bas
        findViewById<MaterialCardView>(R.id.btnNavHistory)?.setOnClickListener {
            startActivity(Intent(this, MesVoyagesActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.btnNavFeedback)?.setOnClickListener {
            startActivity(Intent(this, ReviewsActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.btnNavProfile)?.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // Redirections vers le catalogue
        findViewById<TextView>(R.id.tvSeeAll)?.setOnClickListener {
            startActivity(Intent(this, CatalogueActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.cardBali)?.setOnClickListener {
            startActivity(Intent(this, CatalogueActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.cardMaldives)?.setOnClickListener {
            startActivity(Intent(this, CatalogueActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.cardUSA)?.setOnClickListener {
            startActivity(Intent(this, CatalogueActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnBookNow)?.setOnClickListener {
            startActivity(Intent(this, CatalogueActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnWinterBookNow)?.setOnClickListener {
            startActivity(Intent(this, CatalogueActivity::class.java))
        }
    }
}