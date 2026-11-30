package com.example.globetrotter.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.globetrotter.R
import com.example.globetrotter.adapters.VoyageAdapter
import com.example.globetrotter.data.VoyageRepository
import com.google.android.material.bottomnavigation.BottomNavigationView

class WishlistActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wishlist)

        val wishlistVoyages = VoyageRepository.listeVoyages.take(2)
        val lvWishlist = findViewById<ListView>(R.id.lvWishlist)
        lvWishlist.adapter = VoyageAdapter(this, wishlistVoyages)

        setupBottomNav()
    }

    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav) ?: return
        bottomNav.selectedItemId = R.id.nav_reviews
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_history -> {
                    startActivity(Intent(this, MesVoyagesActivity::class.java))
                    true
                }
                R.id.nav_reviews -> true
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> true
            }
        }
    }
}