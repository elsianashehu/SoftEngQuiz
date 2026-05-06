package com.example.softengquiz

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val prefs: SharedPreferences = getSharedPreferences("QuizPrefs", MODE_PRIVATE)

        val switchSound = findViewById<SwitchCompat>(R.id.switchSound)
        val tvHighScore = findViewById<TextView>(R.id.tvHighScore)
        val btnResetScore = findViewById<Button>(R.id.btnResetScore)

        // Load saved settings
        switchSound.isChecked = prefs.getBoolean("SOUND", true)
        tvHighScore.text = "High Score: ${prefs.getInt("HIGH_SCORE", 0)}"

        // Save sound setting when toggled
        switchSound.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("SOUND", isChecked).apply()
        }

        // Reset high score
        btnResetScore.setOnClickListener {
            prefs.edit().putInt("HIGH_SCORE", 0).apply()
            tvHighScore.text = "High Score: 0"
        }
    }
}