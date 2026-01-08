package com.example.projectfix

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.projectfix.databinding.ActivityForgotPasswordBinding
import kotlinx.coroutines.launch

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var binding: ActivityForgotPasswordBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForgotPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnResetPassword.setOnClickListener {
            val user = binding.etForgotUsername.text.toString()
            val newPass = binding.etNewPassword.text.toString()

            if (user.isNotEmpty() && newPass.isNotEmpty()) {
                resetPassword(user, newPass)
            } else {
                Toast.makeText(this, "Harap isi semua kolom", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun resetPassword(username: String, newPass: String) {
        val db = AppDatabase.getDatabase(this)
        lifecycleScope.launch {
            val result = db.userDao().updatePassword(username, newPass)
            if (result > 0) {
                Toast.makeText(this@ForgotPasswordActivity, "Password Berhasil Diubah!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this@ForgotPasswordActivity, "Username tidak ditemukan!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}