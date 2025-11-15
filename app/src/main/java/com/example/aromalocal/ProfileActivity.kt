package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // ----------- Botones de la tarjeta de perfil -----------

        // "Editar perfil"
        val btnEditProfile: LinearLayout = findViewById(R.id.btnEditProfile)
        btnEditProfile.setOnClickListener {
            // Abrir pantalla de edición de perfil
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }

        // "Mis direcciones de envío"
        val btnAddresses: LinearLayout = findViewById(R.id.btnAddresses)
        btnAddresses.setOnClickListener {
            val hasAddresses = AddressManager.getAddresses().isNotEmpty()
            val intent = if (hasAddresses) {
                // Vista con tarjetas de direcciones
                Intent(this, AddressesActivity::class.java)
            } else {
                // Vista de estado vacío
                Intent(this, AddressesEmptyActivity::class.java)
            }
            startActivity(intent)
        }

        // "Historial de pedidos"
        val btnOrdersHistory: LinearLayout = findViewById(R.id.btnOrdersHistory)
        btnOrdersHistory.setOnClickListener {
            // Abrimos la pantalla de historial de pedidos
            val intent = Intent(this, OrdersHistoryActivity::class.java)
            startActivity(intent)
        }

        // "Cerrar sesión"
        val btnLogout: android.widget.Button = findViewById(R.id.btnLogout)
        btnLogout.setOnClickListener {
            // Redirige a la pantalla de login
            val intent = Intent(this, LoginActivity::class.java)
            // Opcional: limpiar back stack para que no pueda volver con "back"
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            startActivity(intent)
            finish()
        }

        // ----------- Bottom nav -----------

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

        // Ya estás en perfil, así que aquí no hacemos nada
        navProfile.setOnClickListener { /* no-op */ }
    }
}
