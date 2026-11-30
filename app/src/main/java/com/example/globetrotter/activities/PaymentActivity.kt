package com.example.globetrotter.activities

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.globetrotter.R
import com.example.globetrotter.data.VoyageRepository
import com.example.globetrotter.models.Voyage
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class PaymentActivity : AppCompatActivity() {

    private var travelersCount = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        // Récupération du voyage sélectionné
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

        // Liaison des vues
        val imgVoyage = findViewById<ImageView>(R.id.imgPaymentVoyage)
        val tvTitre = findViewById<TextView>(R.id.tvPaymentTitre)
        val tvDetails = findViewById<TextView>(R.id.tvPaymentDetails)
        val tvUnitPrice = findViewById<TextView>(R.id.tvPaymentUnitPrice)
        val tvTravelers = findViewById<TextView>(R.id.tvTravelersCount)
        val tvTotal = findViewById<TextView>(R.id.tvPaymentTotal)

        imgVoyage.load(voyage.imageUrl) { crossfade(true) }
        tvTitre.text = voyage.titre
        tvDetails.text = "📍 ${voyage.pays}  •  ${voyage.duree}"
        tvUnitPrice.text = "${voyage.prix.toInt()} DT / personne"

        fun updateTotal() {
            tvTravelers.text = travelersCount.toString()
            val totalAmount = (voyage.prix * travelersCount).toInt()
            tvTotal.text = "$totalAmount DT"
        }
        updateTotal()

        // Boutons - et + pour le nombre de voyageurs
        findViewById<MaterialButton>(R.id.btnMinusTraveler).setOnClickListener {
            if (travelersCount > 1) {
                travelersCount--
                updateTotal()
            }
        }

        findViewById<MaterialButton>(R.id.btnPlusTraveler).setOnClickListener {
            if (travelersCount < voyage.placesDispo) {
                travelersCount++
                updateTotal()
            } else {
                Toast.makeText(this, "Maximum ${voyage.placesDispo} places disponibles", Toast.LENGTH_SHORT).show()
            }
        }

        // Gestion de l'affichage des champs carte bancaire
        val rgMethod = findViewById<RadioGroup>(R.id.rgPaymentMethod)
        val layoutCardInputs = findViewById<LinearLayout>(R.id.layoutCardInputs)

        rgMethod.setOnCheckedChangeListener { _, checkedId ->
            layoutCardInputs.visibility = if (checkedId == R.id.rbCarte) View.VISIBLE else View.GONE
        }

        // Bouton retour
        findViewById<MaterialCardView>(R.id.btnPaymentBack).setOnClickListener {
            finish()
        }

        // Validation et paiement
        val etCardHolder = findViewById<EditText>(R.id.etCardHolder)
        val etCardNumber = findViewById<EditText>(R.id.etCardNumber)
        val etCardExpiry = findViewById<EditText>(R.id.etCardExpiry)
        val etCardCvv = findViewById<EditText>(R.id.etCardCvv)

        findViewById<MaterialButton>(R.id.btnConfirmerPaiement).setOnClickListener {
            if (rgMethod.checkedRadioButtonId == R.id.rbCarte) {
                if (etCardHolder.text.isNullOrBlank() ||
                    etCardNumber.text.length < 16 ||
                    etCardExpiry.text.isNullOrBlank() ||
                    etCardCvv.text.length < 3
                ) {
                    Toast.makeText(this, "Veuillez remplir correctement les informations de la carte", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }

            val totalPaye = (voyage.prix * travelersCount).toInt()
            Toast.makeText(this, "Réservation confirmée ($totalPaye DT) !", Toast.LENGTH_LONG).show()

            val receiptIntent = Intent(this, ReceiptActivity::class.java).apply {
                putExtra("VOYAGE", voyage)
                putExtra("voyage", voyage)
                putExtra("voyage_id", voyage.id)
                putExtra("NB_VOYAGEURS", travelersCount)
                putExtra("MONTANT_TOTAL", totalPaye)
            }
            startActivity(receiptIntent)
            finish()
        }
    }
}