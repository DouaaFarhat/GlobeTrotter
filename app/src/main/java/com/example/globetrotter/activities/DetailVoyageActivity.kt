package com.example.globetrotter.activities

import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.globetrotter.R
import com.example.globetrotter.data.VoyageRepository
import com.example.globetrotter.models.Voyage
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class DetailVoyageActivity : AppCompatActivity() {

    private var isFavorite = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_voyage)

        // Récupération fiable du voyage sélectionné (supporte "VOYAGE", "voyage" et "voyage_id")
        val passedVoyage = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("VOYAGE", Voyage::class.java)
                ?: intent.getSerializableExtra("voyage", Voyage::class.java)
        } else {
            @Suppress("DEPRECATION")
            (intent.getSerializableExtra("VOYAGE") ?: intent.getSerializableExtra("voyage")) as? Voyage
        }

        val voyageId = intent.getStringExtra("voyage_id") ?: passedVoyage?.id
        val voyage = VoyageRepository.listeVoyages.find { it.id == voyageId }
            ?: passedVoyage
            ?: VoyageRepository.listeVoyages.first()

        // Liaison des vues principales
        val imgHero = findViewById<ImageView>(R.id.imgDetailHero)
        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val ratingBar = findViewById<RatingBar>(R.id.ratingBarDetail)
        val tvReviews = findViewById<TextView>(R.id.tvDetailReviews)
        val tvLocation = findViewById<TextView>(R.id.tvDetailLocation)
        val tvTabContent = findViewById<TextView>(R.id.tvDetailTabContent)
        val tvDuration = findViewById<TextView>(R.id.tvDetailDuration)
        val tvPrice = findViewById<TextView>(R.id.tvDetailPrice)

        imgHero.load(voyage.imageUrl) { crossfade(true) }
        tvTitle.text = voyage.titre
        ratingBar.rating = voyage.rating
        tvReviews.text = "${voyage.rating} (${voyage.reviewsCount} Reviews)"
        tvLocation.text = "📍 ${voyage.pays}  •  ${voyage.placesDispo} places dispo"
        tvTabContent.text = voyage.description
        tvDuration.text = voyage.duree
        tvPrice.text = "${voyage.prix.toInt()} DT"

        // Chargement des 3 miniatures Top Activities & Photos avec fallback garanti
        val photos = if (voyage.galerieImages.size >= 3) {
            voyage.galerieImages
        } else {
            listOf(voyage.imageUrl, voyage.imageUrl, voyage.imageUrl)
        }

        findViewById<ImageView>(R.id.imgActivity1).load(photos[0]) {
            crossfade(true)
            error(R.drawable.ic_launcher_background)
        }
        findViewById<ImageView>(R.id.imgActivity2).load(photos[1]) {
            crossfade(true)
            error(R.drawable.ic_launcher_background)
        }
        findViewById<ImageView>(R.id.imgActivity3).load(photos[2]) {
            crossfade(true)
            error(R.drawable.ic_launcher_background)
        }

        // Titres des 3 activités personnalisés selon la destination sélectionnée
        val activityLabels = when (voyage.id) {
            "1" -> listOf("Rizières Ubud", "Temple Tanah Lot", "Plages Nusa Dua")
            "2" -> listOf("Villa sur Pilotis", "Récif Corallien", "Croisière Sunset")
            "3" -> listOf("Times Square", "Central Park", "Grand Canyon")
            "4" -> listOf("Pistes Alpines", "Chalet Zermatt", "Spa Thermal")
            "5" -> listOf("Sainte-Sophie", "Bosphore", "Grand Bazar")
            "6" -> listOf("Montgolfières", "Vallée Göreme", "Hôtel Troglodyte")
            "7" -> listOf("Vieille Ville Mardin", "Madrasa Zinciriye", "Monastère Deyrulzafaran")
            "8" -> listOf("Lac Uzungöl", "Monastère Sumela", "Plateaux Ayder")
            else -> listOf("Panorama & Vue", "Découverte Locale", "Expérience Unique")
        }

        findViewById<TextView>(R.id.tvActivity1).text = activityLabels[0]
        findViewById<TextView>(R.id.tvActivity2).text = activityLabels[1]
        findViewById<TextView>(R.id.tvActivity3).text = activityLabels[2]

        // Gestion des onglets (Overview, Photos, Reviews, Itinéraire)
        val tvTabOverview = findViewById<TextView>(R.id.tvTabOverview)
        val tvTabPhotos = findViewById<TextView>(R.id.tvTabPhotos)
        val tvTabReviews = findViewById<TextView>(R.id.tvTabReviews)
        val tvTabItinerary = findViewById<TextView>(R.id.tvTabItinerary)

        val indOverview = findViewById<View>(R.id.indOverview)
        val indPhotos = findViewById<View>(R.id.indPhotos)
        val indReviews = findViewById<View>(R.id.indReviews)
        val indItinerary = findViewById<View>(R.id.indItinerary)

        fun selectTab(selectedIndex: Int) {
            val activeColor = Color.parseColor("#0A3C49")
            val inactiveColor = Color.parseColor("#94A3B8")

            tvTabOverview.setTextColor(if (selectedIndex == 0) activeColor else inactiveColor)
            tvTabPhotos.setTextColor(if (selectedIndex == 1) activeColor else inactiveColor)
            tvTabReviews.setTextColor(if (selectedIndex == 2) activeColor else inactiveColor)
            tvTabItinerary.setTextColor(if (selectedIndex == 3) activeColor else inactiveColor)

            indOverview.visibility = if (selectedIndex == 0) View.VISIBLE else View.INVISIBLE
            indPhotos.visibility = if (selectedIndex == 1) View.VISIBLE else View.INVISIBLE
            indReviews.visibility = if (selectedIndex == 2) View.VISIBLE else View.INVISIBLE
            indItinerary.visibility = if (selectedIndex == 3) View.VISIBLE else View.INVISIBLE

            tvTabContent.text = when (selectedIndex) {
                0 -> voyage.description
                1 -> "Galerie photo de ${voyage.pays} : admirez ${activityLabels[0]}, ${activityLabels[1]} et ${activityLabels[2]}."
                2 -> "★★★★★  « Séjour inoubliable à ${voyage.pays}, organisation impeccable ! » — Amira B.\n\n★★★★★  « Les visites de ${activityLabels[0]} et ${activityLabels[1]} étaient magnifiques. » — Youssef K."
                else -> voyage.itineraire.joinToString("\n\n") { "• $it" }
            }
        }

        findViewById<View>(R.id.tabOverview).setOnClickListener { selectTab(0) }
        findViewById<View>(R.id.tabPhotos).setOnClickListener { selectTab(1) }
        findViewById<View>(R.id.tabReviews).setOnClickListener { selectTab(2) }
        findViewById<View>(R.id.tabItinerary).setOnClickListener { selectTab(3) }
        findViewById<TextView>(R.id.tvReadMore).setOnClickListener { selectTab(3) }

        // Bouton Retour
        findViewById<MaterialCardView>(R.id.btnDetailBack).setOnClickListener {
            finish()
        }

        // Bouton Favori
        val tvHeart = findViewById<TextView>(R.id.tvHeartIcon)
        findViewById<MaterialCardView>(R.id.btnDetailFavorite).setOnClickListener {
            isFavorite = !isFavorite
            tvHeart.text = if (isFavorite) "♥" else "♡"
            tvHeart.setTextColor(if (isFavorite) Color.parseColor("#E11D48") else Color.parseColor("#0A3C49"))
            Toast.makeText(
                this,
                if (isFavorite) "Ajouté aux favoris" else "Retiré des favoris",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Bouton Réserver -> PaymentActivity
        findViewById<MaterialButton>(R.id.btnReserverDetail).setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java).apply {
                putExtra("VOYAGE", voyage)
                putExtra("voyage", voyage)
                putExtra("voyage_id", voyage.id)
            }
            startActivity(intent)
        }
    }
}