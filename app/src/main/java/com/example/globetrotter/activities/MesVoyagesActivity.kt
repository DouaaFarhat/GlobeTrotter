package com.example.globetrotter.activities

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.globetrotter.R
import com.example.globetrotter.data.VoyageRepository
import com.example.globetrotter.models.Voyage
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class MesVoyagesActivity : AppCompatActivity() {

    data class HistoriqueItem(
        val voyage: Voyage,
        val dossier: String,
        val dateVoyage: String,
        val nbVoyageurs: Int,
        val statut: String,
        val isCompleted: Boolean,
        val inclus: String
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mes_voyages)

        val container = findViewById<LinearLayout>(R.id.historyContainer)
        val voyages = VoyageRepository.listeVoyages

        // Sélection des voyages effectués avec l'agence
        val historiqueList = listOf(
            HistoriqueItem(
                voyage = voyages.find { it.id == "6" } ?: voyages[0],
                dossier = "#GT-2026-8419",
                dateVoyage = "Octobre 2026",
                nbVoyageurs = 2,
                statut = "✓ Voyage effectué",
                isCompleted = true,
                inclus = "Vol A/R + Hôtel Troglodyte + Montgolfière"
            ),
            HistoriqueItem(
                voyage = voyages.find { it.id == "5" } ?: voyages[0],
                dossier = "#GT-2026-5902",
                dateVoyage = "Juillet 2026",
                nbVoyageurs = 2,
                statut = "✓ Voyage effectué",
                isCompleted = true,
                inclus = "Vol A/R + Hôtel 4★ Sultanahmet + Croisière"
            ),
            HistoriqueItem(
                voyage = voyages.find { it.id == "1" } ?: voyages[0],
                dossier = "#GT-2025-9340",
                dateVoyage = "Décembre 2025",
                nbVoyageurs = 1,
                statut = "✓ Voyage effectué",
                isCompleted = true,
                inclus = "Resort Ubud & Nusa Dua + Excursions guidées"
            ),
            HistoriqueItem(
                voyage = voyages.find { it.id == "7" } ?: voyages[0],
                dossier = "#GT-2026-9914",
                dateVoyage = "Décembre 2026",
                nbVoyageurs = 2,
                statut = "⏳ Départ confirmé",
                isCompleted = false,
                inclus = "Circuit Mésopotamie + Hôtel Historique Mardin"
            )
        )

        val inflater = LayoutInflater.from(this)
        for (item in historiqueList) {
            val cardView = inflater.inflate(R.layout.item_historique_voyage, container, false)

            val imgVoyage = cardView.findViewById<ImageView>(R.id.imgHistVoyage)
            val tvPays = cardView.findViewById<TextView>(R.id.tvHistPays)
            val tvDossier = cardView.findViewById<TextView>(R.id.tvHistDossier)
            val tvStatut = cardView.findViewById<TextView>(R.id.tvHistStatut)
            val tvDateDuree = cardView.findViewById<TextView>(R.id.tvHistDateDuree)
            val tvTitre = cardView.findViewById<TextView>(R.id.tvHistTitre)
            val tvVoyageurs = cardView.findViewById<TextView>(R.id.tvHistVoyageurs)
            val tvPrix = cardView.findViewById<TextView>(R.id.tvHistPrix)
            val btnBillet = cardView.findViewById<MaterialButton>(R.id.btnVoirBillet)

            imgVoyage.load(item.voyage.imageUrl) { crossfade(true) }
            tvPays.text = item.voyage.pays.uppercase()
            tvDossier.text = item.dossier
            tvStatut.text = item.statut
            tvStatut.setBackgroundColor(
                if (item.isCompleted) Color.parseColor("#10B981") else Color.parseColor("#F59E0B")
            )

            tvDateDuree.text = "📅 ${item.dateVoyage}  •  ${item.voyage.duree}"
            tvTitre.text = item.voyage.titre

            val labelPers = if (item.nbVoyageurs > 1) "${item.nbVoyageurs} Voyageurs" else "1 Voyageur"
            tvVoyageurs.text = "👥 $labelPers  •  ${item.inclus}"

            val totalPaye = (item.voyage.prix * item.nbVoyageurs).toInt()
            tvPrix.text = "$totalPaye DT"

            btnBillet.setOnClickListener {
                val intent = Intent(this, ReceiptActivity::class.java).apply {
                    putExtra("VOYAGE", item.voyage)
                    putExtra("voyage", item.voyage)
                    putExtra("voyage_id", item.voyage.id)
                    putExtra("NB_VOYAGEURS", item.nbVoyageurs)
                    putExtra("MONTANT_TOTAL", totalPaye)
                }
                startActivity(intent)
            }

            container.addView(cardView)
        }

        // Bouton retour
        findViewById<MaterialCardView>(R.id.btnHistoryBack).setOnClickListener {
            finish()
        }
    }
}