package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrderDetailCancelledActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_detail_cancelled)

        // ----------- Back en el header -----------
        val btnBack: ImageButton = findViewById(R.id.btnBack)
        btnBack.setOnClickListener {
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

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }

        // ----------- Botón "Repetir Pedido" -----------
        val btnRepeatOrder: TextView = findViewById(R.id.btnRepeatOrder)
        btnRepeatOrder.setOnClickListener {
            repeatOrderAndShowOverlay()
        }
    }

    /**
     * Agrega al carrito el producto del pedido cancelado
     * y muestra el overlay de "Producto añadido al carrito".
     */
    private fun repeatOrderAndShowOverlay() {
        // 1) Agregar el producto al carrito usando tu CartManager
        // Datos del pedido cancelado (según el diseño):
        //  - Producto: 1 x TRESSO Café de Chiapas
        //  - Precio:  $576.52 MXN
        //
        // imageRes = 0 como placeholder seguro (puedes cambiarlo luego por un drawable real).
        CartManager.addItem(
            imageRes = R.drawable.tresso_chiapas,
            name = "TRESSO Café de Chiapas",
            priceString = "$576.52 MXN",
            quantity = 1
        )

        // 2) Mostrar overlay de éxito
        val intent = Intent(this, RepeatOrderSuccessActivity::class.java)
        startActivity(intent)
    }
}
