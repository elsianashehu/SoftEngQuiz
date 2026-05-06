package com.example.softengquiz

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 10)

        val tvScore = findViewById<TextView>(R.id.tvScore)
        val btnPlayAgain = findViewById<Button>(R.id.btnPlayAgain)
        val btnHome = findViewById<Button>(R.id.btnHome)

        tvScore.text = "Your Score: $score/$total"

        // Save high score using SharedPreferences
        val prefs: SharedPreferences = getSharedPreferences("QuizPrefs", MODE_PRIVATE)
        val highScore = prefs.getInt("HIGH_SCORE", 0)
        if (score > highScore) {
            prefs.edit().putInt("HIGH_SCORE", score).apply()
        }

        btnPlayAgain.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}