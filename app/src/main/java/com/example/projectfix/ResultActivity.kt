package com.example.projectfix // Sesuaikan package anda

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.projectfix.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Tangkap data yang dikirim dari QuizActivity
        val score = intent.getIntExtra("SCORE", 0)
        val benar = intent.getIntExtra("BENAR", 0)
        val salah = intent.getIntExtra("SALAH", 0)

        // 2. Tampilkan ke UI
        binding.tvFinalScore.text = score.toString()
        binding.tvTotalCorrect.text = benar.toString()
        binding.tvTotalWrong.text = salah.toString()

        // 3. Tombol kembali ke SubjectActivity (Menu Pilih Pelajaran)
        binding.btnBackToMenu.setOnClickListener {
            val intent = Intent(this, SubjectActivity::class.java)
            // Clear task agar user tidak bisa "back" lagi ke halaman skor
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}