package com.example.assignmentv1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.campus.navigator.SplashActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Redirect to the Smart Campus Navigator entry point
        startActivity(Intent(this, SplashActivity::class.java))
        finish()
    }
}