package com.example.globetrotter.activities

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.globetrotter.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class ReviewsActivity : AppCompatActivity() {

    data class ClientFeedback(
        val name: String,
        val role: String,
        val destination: String,
        val rating: Float,
        val comment: String,
        val avatarUrl: String
    )

    private val feedbackList = mutableListOf(
        ClientFeedback(
            name = "Sandra Blake",
            role = "Digital Nomad",
            destination = "Bali, Indonésie",
            rating = 5.0f,
            comment = "Service d'organisation parfait, tout était exactement comme prévu sur l'application. Les rizières d'Ubud étaient magiques !",
            avatarUrl = "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=200&q=80"
        ),
        ClientFeedback(
            name = "Paula Reynolds",
            role = "Traveler",
            destination = "Maldives",
            rating = 5.0f,
            comment = "Des vacances mémorables dans un bungalow sur pilotis ! Merci à toute l'équipe GlobeTrotter pour ce suivi impeccable.",
            avatarUrl = "https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=200&q=80"
        ),
        ClientFeedback(
            name = "Kathryn Murphy",
            role = "Exploratrice",
            destination = "Cappadocia, Turquie",
            rating = 5.0f,
            comment = "Le vol en montgolfière au lever du soleil à Göreme et l'hôtel troglodyte étaient féeriques. Réservation en un clic !",
            avatarUrl = "https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=200&q=80"
        ),
        ClientFeedback(
            name = "Robert Fox",
            role = "Aventurier",
            destination = "Istanbul & Mardin",
            rating = 5.0f,
            comment = "Le circuit en Turquie était exceptionnel, de superbes guides locaux entre la croisière sur le Bosphore et les pierres dorées de Mardin.",
            avatarUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=200&q=80"
        ),
        ClientFeedback(
            name = "Sophia Anderson",
            role = "Photographe",
            destination = "Trabzon, Turquie",
            rating = 4.9f,
            comment = "Les paysages verdoyants d'Uzungöl et le monastère de Sumela sont à couper le souffle. Tarifs en DT ultra compétitifs.",
            avatarUrl = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=200&q=80"
        ),
        ClientFeedback(
            name = "Olivia Miller",
            role = "Voyageuse",
            destination = "Zermatt, Suisse",
            rating = 5.0f,
            comment = "Support client ultra réactif et séjour au ski très bien encadré. Le chalet face aux montagnes enneigées était parfait.",
            avatarUrl = "https://images.unsplash.com/photo-1517841905240-472988babdf9?w=200&q=80"
        ),
        ClientFeedback(
            name = "Evelyn Clark",
            role = "Globetrotteuse",
            destination = "New York, USA",
            rating = 5.0f,
            comment = "L'interface est claire et fluide. Réservation instantanée sans stress avec billet électronique généré immédiatement !",
            avatarUrl = "https://images.unsplash.com/photo-1524504388940-b1c1722653e1?w=200&q=80"
        ),
        ClientFeedback(
            name = "Youssef Ben Ali",
            role = "Voyageur Vérifié",
            destination = "Cappadocia, Turquie",
            rating = 5.0f,
            comment = "Paiement facile en dinars tunisiens et programme respecté à la minute près. Je repartirai avec GlobeTrotter sans hésiter.",
            avatarUrl = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=200&q=80"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reviews)

        val reviewsContainer = findViewById<LinearLayout>(R.id.reviewsContainer)
        val cardAddForm = findViewById<MaterialCardView>(R.id.cardAddReviewForm)
        val btnToggleForm = findViewById<MaterialButton>(R.id.btnToggleAddReview)

        fun renderReviews() {
            reviewsContainer.removeAllViews()
            val inflater = LayoutInflater.from(this)

            for (item in feedbackList) {
                val cardView = inflater.inflate(R.layout.item_review_card, reviewsContainer, false)

                val imgAvatar = cardView.findViewById<ImageView>(R.id.imgReviewerAvatar)
                val tvName = cardView.findViewById<TextView>(R.id.tvReviewerName)
                val tvRole = cardView.findViewById<TextView>(R.id.tvReviewerRole)
                val tvStars = cardView.findViewById<TextView>(R.id.tvReviewerStars)
                val tvComment = cardView.findViewById<TextView>(R.id.tvReviewerComment)

                imgAvatar.load(item.avatarUrl) {
                    crossfade(true)
                    error(R.drawable.ic_profile_custom)
                }
                tvName.text = item.name
                tvRole.text = "${item.role}  •  📍 ${item.destination}"
                tvStars.text = "★★★★★  ${item.rating}"
                tvComment.text = item.comment

                reviewsContainer.addView(cardView)
            }
        }

        renderReviews()

        // Afficher / Masquer le formulaire d'ajout d'avis
        btnToggleForm.setOnClickListener {
            if (cardAddForm.visibility == View.GONE) {
                cardAddForm.visibility = View.VISIBLE
                btnToggleForm.text = "Fermer ✕"
            } else {
                cardAddForm.visibility = View.GONE
                btnToggleForm.text = "+ Donner mon avis"
            }
        }

        // Publication d'un nouvel avis en direct
        val rbNew = findViewById<RatingBar>(R.id.rbNewReview)
        val etAuthor = findViewById<EditText>(R.id.etReviewAuthor)
        val etDest = findViewById<EditText>(R.id.etReviewDestination)
        val etComment = findViewById<EditText>(R.id.etReviewComment)

        findViewById<MaterialButton>(R.id.btnSubmitReview).setOnClickListener {
            val author = etAuthor.text.toString().trim()
            val dest = etDest.text.toString().trim().ifEmpty { "GlobeTrotter" }
            val comment = etComment.text.toString().trim()

            if (author.isEmpty() || comment.isEmpty()) {
                Toast.makeText(this, "Veuillez renseigner votre nom et votre commentaire", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            feedbackList.add(
                0,
                ClientFeedback(
                    name = author,
                    role = "Voyageur Vérifié",
                    destination = dest,
                    rating = rbNew.rating,
                    comment = comment,
                    avatarUrl = "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=200&q=80"
                )
            )

            renderReviews()
            etAuthor.text.clear()
            etDest.text.clear()
            etComment.text.clear()
            cardAddForm.visibility = View.GONE
            btnToggleForm.text = "+ Donner mon avis"

            Toast.makeText(this, "Merci ! Votre avis a été publié.", Toast.LENGTH_SHORT).show()
        }

        // Bouton retour
        findViewById<MaterialCardView>(R.id.btnReviewsBack).setOnClickListener {
            finish()
        }
    }
}