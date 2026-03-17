package com.campus.navigator

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.floatingactionbutton.FloatingActionButton

class LocationDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location_detail)

        val locationId = intent.getIntExtra("LOCATION_ID", -1)
        val locationName = intent.getStringExtra("LOCATION_NAME") ?: ""

        // Set up toolbar with back navigation
        val toolbar = findViewById<MaterialToolbar>(R.id.detailToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = locationName
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        // Make the back arrow white
        toolbar.navigationIcon?.setTint(ContextCompat.getColor(this, android.R.color.white))

        // Find matching location
        val location = LocationData.locations.find { it.id == locationId }

        // Set up FloorPlanView
        val floorPlanView = findViewById<FloorPlanView>(R.id.floorPlanView)
        floorPlanView.locationName = locationName

        // Populate text views
        val nameView = findViewById<TextView>(R.id.detailLocationName)
        val descView = findViewById<TextView>(R.id.detailFullDescription)
        val hoursView = findViewById<TextView>(R.id.detailHoursValue)

        location?.let {
            nameView.text = it.name
            descView.text = it.fullDescription
            hoursView.text = it.operationalHours
        }

        // FAB - open location on map using Implicit Intent
        val fab = findViewById<FloatingActionButton>(R.id.detailFab)
        fab.setOnClickListener {
            location?.let { loc ->
                val geoUri = Uri.parse("geo:${loc.latitude},${loc.longitude}?q=${Uri.encode(loc.name)}")
                val mapIntent = Intent(Intent.ACTION_VIEW, geoUri)
                mapIntent.setPackage("com.google.android.apps.maps")
                if (mapIntent.resolveActivity(packageManager) != null) {
                    startActivity(mapIntent)
                } else {
                    // Fall back without package restriction
                    val fallbackIntent = Intent(Intent.ACTION_VIEW, geoUri)
                    if (fallbackIntent.resolveActivity(packageManager) != null) {
                        startActivity(fallbackIntent)
                    } else {
                        Toast.makeText(this, getString(R.string.label_no_map_app), Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}

