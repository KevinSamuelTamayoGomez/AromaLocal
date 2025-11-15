package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.aromalocal.LoginActivity
import com.example.aromalocal.RegisterSuccessActivity
import com.example.aromalocal.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Flecha de regreso
        binding.ivBack.setOnClickListener {
            goToLogin()
        }

        // Texto "Inicia sesión aquí"
        binding.tvLoginHere.setOnClickListener {
            goToLogin()
        }

        // Botón REGISTRARSE (por ahora sólo podríamos mostrar un toast o ir a otra activity más adelante)
        binding.btnRegister.setOnClickListener {
            val intent = Intent(this, RegisterSuccessActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun goToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}
