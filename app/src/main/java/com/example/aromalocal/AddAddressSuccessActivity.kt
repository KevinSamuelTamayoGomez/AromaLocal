package com.example.aromalocal

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AddAddressSuccessActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_address_success)

        // Blur de fondo en Android 12+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            window.setBackgroundBlurRadius(40)
        }

        val overlayRoot = findViewById<View>(R.id.overlayRoot)
        val layoutBanner = findViewById<View>(R.id.layoutBanner)
        val tvSeeAddresses = findViewById<TextView>(R.id.tvSeeAddresses)

        // Cerrar tocando fuera del banner → ir a lista de direcciones
        overlayRoot.setOnClickListener {
            goToAddresses()
        }

        // Consumir el click en el banner para que no se cierre al tocar dentro
        layoutBanner.setOnClickListener {
            // no-op
        }

        // CTA "Ver direcciones"
        tvSeeAddresses.setOnClickListener {
            goToAddresses()
        }
    }

    private fun goToAddresses() {
        val intent = Intent(this, AddressesActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }
}
