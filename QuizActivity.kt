package com.example.softengquiz

import android.content.Intent
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class QuizActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private val questions = listOf(
        Question("What does SDLC stand for?", listOf("Software Development Life Cycle", "System Design Logic Code", "Software Design Language Concept", "System Development Language Cycle"), 0),
        Question("Which model follows phases in strict order?", listOf("Agile", "Spiral", "Waterfall", "Scrum"), 2),
        Question("What is a Use Case diagram used for?", listOf("Database design", "Network topology", "Describing system behavior", "Code compilation"), 2),
        Question("What does OOP stand for?", listOf("Object Oriented Programming", "Open Online Platform", "Operational Output Process", "Object Output Procedure"), 0),
        Question("Which is NOT a software testing type?", listOf("Unit Testing", "Integration Testing", "Compilation Testing", "System Testing"), 2),
        Question("What is a software bug?", listOf("A virus", "An error in code", "A hardware failure", "A missing file"), 1),
        Question("What does API stand for?", listOf("Application Programming Interface", "Automated Process Integration", "Applied Program Index", "Application Process Input"), 0),
        Question("Which methodology uses Sprints?", listOf("Waterfall", "V-Model", "Scrum", "RAD"), 2),
        Question("What is version control used for?", listOf("Running programs", "Tracking code changes", "Designing UI", "Testing software"), 1),
        Question("What does UML stand for?", listOf("Universal Modeling Language", "Unified Modeling Language", "Unique Method Logic", "Universal Method Library"), 1)
    )

    private var currentIndex = 0
    private var score = 0
    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)
        tts = TextToSpeech(this, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale.US
            showQuestion()
        }
    }

    private fun showQuestion() {
        val tvQuestion = findViewById<TextView>(R.id.tvQuestion)
        val tvNumber = findViewById<TextView>(R.id.tvQuestionNumber)
        val btn1 = findViewById<Button>(R.id.btnOption1)
        val btn2 = findViewById<Button>(R.id.btnOption2)
        val btn3 = findViewById<Button>(R.id.btnOption3)
        val btn4 = findViewById<Button>(R.id.btnOption4)

        val q = questions[currentIndex]
        tvQuestion.text = q.text
        tvNumber.text = "Question ${currentIndex + 1}/${questions.size}"
        btn1.text = q.options[0]
        btn2.text = q.options[1]
        btn3.text = q.options[2]
        btn4.text = q.options[3]

        // Read question aloud
        tts.speak(q.text, TextToSpeech.QUEUE_FLUSH, null, null)

        val buttons = listOf(btn1, btn2, btn3, btn4)
        buttons.forEachIndexed { index, button ->
            button.setOnClickListener {
                if (index == q.correctIndex) {
                    score++
                    tts.speak("Correct!", TextToSpeech.QUEUE_FLUSH, null, null)
                } else {
                    tts.speak("Wrong! The answer is ${q.options[q.correctIndex]}", TextToSpeech.QUEUE_FLUSH, null, null)
                }
                currentIndex++
                if (currentIndex < questions.size) {
                    showQuestion()
                } else {
                    val intent = Intent(this, ResultActivity::class.java)
                    intent.putExtra("SCORE", score)
                    intent.putExtra("TOTAL", questions.size)
                    startActivity(intent)
                    finish()
                }
            }
        }
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}

data class Question(val text: String, val options: List<String>, val correctIndex: Int)