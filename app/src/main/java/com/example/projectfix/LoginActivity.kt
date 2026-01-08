package com.example.projectfix

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.projectfix.databinding.ActivityLoginBinding
import kotlinx.coroutines.launch
import com.example.projectfix.User

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol Login
        binding.btnLogin.setOnClickListener {
            val user = binding.etUsername.text.toString()
            val pass = binding.etPassword.text.toString()

            if (user.isNotEmpty() && pass.isNotEmpty()) {
                checkLogin(user, pass)
            } else {
                Toast.makeText(this, "Username dan Password harus diisi", Toast.LENGTH_SHORT).show()
            }
        }

        // Tombol ke halaman Register
        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // Tombol ke halaman Forgot Password
        binding.tvForgotPassword.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }
    }

    private fun checkLogin(user: String, pass: String) {
        val db = AppDatabase.getDatabase(this)
        lifecycleScope.launch {
            val userData = db.userDao().loginUser(user, pass)
            if (userData != null) {
                // Jika data ditemukan, pindah ke SubjectActivity
                Toast.makeText(this@LoginActivity, "Login Berhasil!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this@LoginActivity, SubjectActivity::class.java)
                intent.putExtra("USER_NAME", user)
                startActivity(intent)
                finish()
            } else {
                // Jika data tidak ditemukan
                Toast.makeText(this@LoginActivity, "Username atau Password salah", Toast.LENGTH_SHORT).show()
            }
        }
    }
}