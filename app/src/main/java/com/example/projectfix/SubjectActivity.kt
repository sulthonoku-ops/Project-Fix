package com.example.projectfix // Ganti dengan nama package kamu

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.projectfix.databinding.ActivitySubjectBinding

class SubjectActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySubjectBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inisialisasi View Binding
        binding = ActivitySubjectBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set Listener untuk setiap kartu subjek
        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.cardJawa.setOnClickListener { moveToClassSelection("Bahasa Jawa") }
        binding.cardAgama.setOnClickListener { moveToClassSelection("Agama Islam") }
        binding.cardSejarah.setOnClickListener { moveToClassSelection("Sejarah") }
        binding.cardIndonesia.setOnClickListener { moveToClassSelection("Bahasa Indonesia") }
        binding.cardOlahraga.setOnClickListener { moveToClassSelection("Olahraga") }
        binding.cardIpas.setOnClickListener { moveToClassSelection("IPAS") }
    }

    private fun moveToClassSelection(subjectName: String) {
        val intent = Intent(this, ClassActivity::class.java)
        // Mengirim data subjek yang dipilih agar ClassActivity tahu subjek apa yang diklik
        intent.putExtra("EXTRA_SUBJECT", subjectName)
        startActivity(intent)
    }
}