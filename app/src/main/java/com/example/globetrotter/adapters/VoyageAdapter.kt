package com.example.globetrotter.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import coil.load
import com.example.globetrotter.R
import com.example.globetrotter.activities.DetailVoyageActivity
import com.example.globetrotter.models.Voyage
import com.google.android.material.button.MaterialButton

class VoyageAdapter(
    private val context: Context,
    private var voyages: List<Voyage>
) : BaseAdapter() {

    override fun getCount(): Int = voyages.size

    override fun getItem(position: Int): Voyage = voyages[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_voyage, parent, false)

        val voyage = voyages[position]

        val imgVoyage = view.findViewById<ImageView>(R.id.imgVoyage)
        val tvPays = view.findViewById<TextView>(R.id.tvPays)
        val tvPlaces = view.findViewById<TextView>(R.id.tvPlaces)
        val tvDuree = view.findViewById<TextView>(R.id.tvDuree)
        val tvTitre = view.findViewById<TextView>(R.id.tvTitre)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val tvPrix = view.findViewById<TextView>(R.id.tvPrix)
        val btnDetails = view.findViewById<MaterialButton>(R.id.btnDetails)

        imgVoyage.load(voyage.imageUrl) { crossfade(true) }
        tvPays.text = voyage.pays.uppercase()
        tvPlaces.text = "${voyage.placesDispo} places dispo"
        tvDuree.text = "⏱ ${voyage.duree}"
        tvTitre.text = voyage.titre
        tvDescription.text = voyage.description
        tvPrix.text = "${voyage.prix} DT"

        val openDetail = View.OnClickListener {
            val intent = Intent(context, DetailVoyageActivity::class.java).apply {
                putExtra("VOYAGE", voyage)
                putExtra("voyage", voyage)
                putExtra("voyage_id", voyage.id)
            }
            context.startActivity(intent)
        }

        btnDetails.setOnClickListener(openDetail)
        view.setOnClickListener(openDetail)

        return view
    }
}