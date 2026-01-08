package com.example.projectfix // Sesuaikan dengan package kamu

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.projectfix.databinding.ActivityClassBinding

class ClassActivity : AppCompatActivity() {

    private lateinit var binding: ActivityClassBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityClassBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data pelajaran dari intent sebelumnya
        val selectedSubject = intent.getStringExtra("EXTRA_SUBJECT") ?: "Umum"
        binding.tvSubjectHeader.text = "Pelajaran: $selectedSubject"

        // Listener untuk setiap kartu kelas
        binding.cardClass10.setOnClickListener { startQuiz(selectedSubject, "10") }
        binding.cardClass11.setOnClickListener { startQuiz(selectedSubject, "11") }
        binding.cardClass12.setOnClickListener { startQuiz(selectedSubject, "12") }
    }

    private fun startQuiz(subject: String, grade: String) {
        val intent = Intent(this, QuizActivity::class.java)
        intent.putExtra("EXTRA_SUBJECT", subject)
        intent.putExtra("EXTRA_CLASS", grade)
        startActivity(intent)
    }
}