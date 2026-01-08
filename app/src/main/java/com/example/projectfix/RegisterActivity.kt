package com.example.projectfix

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.projectfix.databinding.ActivityRegisterBinding
import kotlinx.coroutines.launch
import com.example.projectfix.User

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {
            val name = binding.etRegName.text.toString()
            val email = binding.etRegEmail.text.toString() // Kita gunakan email sebagai username unik
            val pass = binding.etRegPassword.text.toString()
            val confirmPass = binding.etRegConfirmPassword.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() && pass.isNotEmpty()) {
                if (pass == confirmPass) {
                    // Simpan ke Database menggunakan Coroutine
                    saveToDatabase(email, pass)
                } else {
                    Toast.makeText(this, "Password tidak cocok", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Lengkapi semua kolom!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun saveToDatabase(user: String, pass: String) {
        val db = AppDatabase.getDatabase(this)
        lifecycleScope.launch {
            try {
                val newUser = User(username = user, password = pass)
                db.userDao().registerUser(newUser)
                Toast.makeText(this@RegisterActivity, "Registrasi Berhasil!", Toast.LENGTH_SHORT).show()
                finish() // Tutup halaman dan kembali ke Login
            } catch (e: Exception) {
                Toast.makeText(this@RegisterActivity, "Error: Username mungkin sudah ada", Toast.LENGTH_SHORT).show()
            }
        }
    }
}