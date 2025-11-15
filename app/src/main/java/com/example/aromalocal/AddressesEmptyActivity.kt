package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class AddressesEmptyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_addresses_empty)

        // Botón back del header
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        // Función común para abrir la pantalla de agregar dirección
        val openAddAddress = {
            val intent = Intent(this, AddAddressActivity::class.java)
            startActivity(intent)
        }

        // Botón "Agregar dirección" grande
        val btnAddAddressEmptyState: Button = findViewById(R.id.btnAddAddressEmptyState)
        btnAddAddressEmptyState.setOnClickListener { openAddAddress() }

        // Botón flotante "+"
        val btnAddAddressFabEmpty: FrameLayout = findViewById(R.id.btnAddAddressFabEmpty)
        btnAddAddressFabEmpty.setOnClickListener { openAddAddress() }

        // ---------- Bottom nav ----------
        val navHome: LinearLayout = findViewById(R.id.navHome)
        val navCart: LinearLayout = findViewById(R.id.navCart)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        navHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        navCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
            finish()
        }

        // ya estamos en perfil, no hacemos nada
        navProfile.setOnClickListener { }
    }
}
