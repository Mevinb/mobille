package com.campus.navigator

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Use Application Context
        val campusApp = applicationContext as CampusApp

        // Set up toolbar
        val toolbar = findViewById<MaterialToolbar>(R.id.homeToolbar)
        toolbar.title = campusApp.appName
        setSupportActionBar(toolbar)

        // First-visit greeting
        val welcomeBanner = findViewById<TextView>(R.id.welcomeBanner)
        val prefs = getSharedPreferences("campus_prefs", Context.MODE_PRIVATE)
        val isFirstVisit = prefs.getBoolean("first_visit", true)
        if (isFirstVisit) {
            welcomeBanner.visibility = View.VISIBLE
            prefs.edit().putBoolean("first_visit", false).apply()
        } else {
            welcomeBanner.visibility = View.GONE
        }

        // Populate grid
        val gridLayout = findViewById<GridLayout>(R.id.locationsGrid)
        LocationData.locations.forEachIndexed { _, location ->
            val tileView = layoutInflater.inflate(R.layout.item_location_tile, gridLayout, false)

            val params = tileView.layoutParams as GridLayout.LayoutParams
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1, 1f)
            params.rowSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
            params.width = 0
            tileView.layoutParams = params

            val icon = tileView.findViewById<ImageView>(R.id.tileIcon)
            val name = tileView.findViewById<TextView>(R.id.tileName)
            val desc = tileView.findViewById<TextView>(R.id.tileShortDesc)
            val card = tileView.findViewById<CardView>(R.id.locationCard)

            icon.setImageResource(location.iconResId)
            name.text = location.name
            desc.text = location.shortDescription

            card.setOnClickListener {
                val intent = Intent(this, LocationDetailActivity::class.java).apply {
                    putExtra("LOCATION_ID", location.id)
                    putExtra("LOCATION_NAME", location.name)
                }
                startActivity(intent)
            }

            gridLayout.addView(tileView)
        }

        // FAB - open campus map
        val fab = findViewById<FloatingActionButton>(R.id.homeFab)
        fab.setOnClickListener {
            val geoUri = Uri.parse("geo:12.9716,77.5946?q=My+University+Campus")
            val mapIntent = Intent(Intent.ACTION_VIEW, geoUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            if (mapIntent.resolveActivity(packageManager) != null) {
                startActivity(mapIntent)
            } else {
                val fallbackIntent = Intent(Intent.ACTION_VIEW, geoUri)
                val chooser = Intent.createChooser(fallbackIntent, "Open with")
                if (fallbackIntent.resolveActivity(packageManager) != null) {
                    startActivity(chooser)
                } else {
                    Toast.makeText(this, getString(R.string.label_no_map_app), Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}

