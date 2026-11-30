package com.example.globetrotter.activities

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.globetrotter.R
import com.example.globetrotter.data.VoyageRepository
import com.example.globetrotter.models.Voyage
import com.google.android.material.button.MaterialButton
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

class ReceiptActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_receipt)

        // Récupération des données envoyées par PaymentActivity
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

        val nbVoyageurs = intent.getIntExtra("NB_VOYAGEURS", 1)
        val montantTotal = intent.getIntExtra("MONTANT_TOTAL", (voyage.prix * nbVoyageurs).toInt())

        // Liaison des vues
        val imgVoyage = findViewById<ImageView>(R.id.imgReceiptVoyage)
        val tvDestination = findViewById<TextView>(R.id.tvReceiptDestination)
        val tvPaysDuree = findViewById<TextView>(R.id.tvReceiptPaysDuree)
        val tvDossier = findViewById<TextView>(R.id.tvReceiptDossier)
        val tvVoyageurs = findViewById<TextView>(R.id.tvReceiptVoyageurs)
        val tvDate = findViewById<TextView>(R.id.tvReceiptDate)
        val tvTotal = findViewById<TextView>(R.id.tvReceiptTotal)

        imgVoyage.load(voyage.imageUrl) { crossfade(true) }
        tvDestination.text = voyage.titre
        tvPaysDuree.text = "📍 ${voyage.pays}  •  ${voyage.duree}"

        val randomCode = Random.nextInt(1000, 9999)
        tvDossier.text = "#GT-2026-$randomCode"

        tvVoyageurs.text = if (nbVoyageurs > 1) "$nbVoyageurs personnes" else "1 personne"

        val currentDate = SimpleDateFormat("dd MMM yyyy", Locale.FRENCH).format(Date())
        tvDate.text = currentDate

        tvTotal.text = "$montantTotal DT"

        // Bouton : Voir mes réservations
        findViewById<MaterialButton>(R.id.btnVoirReservations).setOnClickListener {
            val intent = Intent(this, MesVoyagesActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Bouton : Retour à l'accueil
        findViewById<MaterialButton>(R.id.btnRetourAccueil).setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            }
            startActivity(intent)
            finish()
        }
    }
}