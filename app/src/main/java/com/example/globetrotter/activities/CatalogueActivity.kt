package com.example.globetrotter.activities

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.globetrotter.R
import com.example.globetrotter.adapters.VoyageAdapter
import com.example.globetrotter.data.VoyageRepository
import com.example.globetrotter.models.Voyage
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class CatalogueActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private var currentList: List<Voyage> = VoyageRepository.listeVoyages

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalogue)

        listView = findViewById(R.id.listViewVoyages)
        val etSearch = findViewById<EditText>(R.id.etSearchCatalogue)

        val chipAll = findViewById<MaterialButton>(R.id.chipAll)
        val chipTurquie = findViewById<MaterialButton>(R.id.chipTurquie)
        val chipPlages = findViewById<MaterialButton>(R.id.chipPlages)
        val chipAventure = findViewById<MaterialButton>(R.id.chipAventure)
        val allChips = listOf(chipAll, chipTurquie, chipPlages, chipAventure)

        fun displayVoyages(list: List<Voyage>) {
            currentList = list
            listView.adapter = VoyageAdapter(this, list)
        }

        fun highlightChip(selected: MaterialButton) {
            for (chip in allChips) {
                if (chip == selected) {
                    chip.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#E0FBFD"))
                    chip.setTextColor(Color.parseColor("#0A3C49"))
                } else {
                    chip.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#124E5E"))
                    chip.setTextColor(Color.parseColor("#E0FBFD"))
                }
            }
        }

        // Affichage initial complet
        displayVoyages(VoyageRepository.listeVoyages)

        // Filtres par catégorie
        chipAll.setOnClickListener {
            highlightChip(chipAll)
            displayVoyages(VoyageRepository.listeVoyages)
        }

        chipTurquie.setOnClickListener {
            highlightChip(chipTurquie)
            displayVoyages(
                VoyageRepository.listeVoyages.filter {
                    it.pays.contains("Turquie", ignoreCase = true)
                }
            )
        }

        chipPlages.setOnClickListener {
            highlightChip(chipPlages)
            displayVoyages(
                VoyageRepository.listeVoyages.filter {
                    it.id == "1" || it.id == "2"
                }
            )
        }

        chipAventure.setOnClickListener {
            highlightChip(chipAventure)
            displayVoyages(
                VoyageRepository.listeVoyages.filter {
                    it.id == "3" || it.id == "4"
                }
            )
        }

        // Recherche en temps réel
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim()
                val filtered = if (query.isEmpty()) {
                    VoyageRepository.listeVoyages
                } else {
                    VoyageRepository.listeVoyages.filter {
                        it.titre.contains(query, ignoreCase = true) ||
                                it.pays.contains(query, ignoreCase = true) ||
                                it.description.contains(query, ignoreCase = true)
                    }
                }
                displayVoyages(filtered)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Clic sur un élément de la liste -> DetailVoyageActivity
        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedVoyage = currentList[position]
            val intent = Intent(this, DetailVoyageActivity::class.java).apply {
                putExtra("VOYAGE", selectedVoyage)
                putExtra("voyage", selectedVoyage)
                putExtra("voyage_id", selectedVoyage.id)
            }
            startActivity(intent)
        }

        // Bouton retour
        findViewById<MaterialCardView>(R.id.btnCatalogueBack).setOnClickListener {
            finish()
        }
    }
}