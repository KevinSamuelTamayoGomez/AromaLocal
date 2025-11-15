package com.example.aromalocal

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class EditProfileSuccessActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile_success)

        // Blur de fondo en Android 12+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            window.setBackgroundBlurRadius(40)
        }

        val overlayRoot = findViewById<View>(R.id.overlayRoot)
        val layoutBanner = findViewById<View>(R.id.layoutBanner)
        val tvSeeProfile = findViewById<TextView>(R.id.tvSeeProfile)

        // Cerrar tocando fuera del banner
        overlayRoot.setOnClickListener {
            finish()
        }

        // Consumir el click en el banner para que no se cierre
        layoutBanner.setOnClickListener {
            // no-op
        }

        // Ir al perfil
        tvSeeProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish() // cerramos el overlay
        }
    }
}
