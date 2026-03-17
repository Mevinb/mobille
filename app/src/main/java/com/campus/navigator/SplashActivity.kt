package com.campus.navigator

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val campusApp = applicationContext as CampusApp

        val appNameText = findViewById<TextView>(R.id.splashAppName)
        val versionText = findViewById<TextView>(R.id.splashVersion)
        val universityText = findViewById<TextView>(R.id.splashUniversityName)

        appNameText.text = campusApp.appName
        versionText.text = campusApp.appVersion
        universityText.text = campusApp.universityName

        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }, 2000)
    }
}

