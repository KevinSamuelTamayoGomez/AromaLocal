package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrderDetailDeliveredActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_detail_delivered)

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
        val btnRepeatOrder: TextView = findViewById(R.id.btnRepeatOrderDelivered)
        btnRepeatOrder.setOnClickListener {
            repeatOrderAndShowOverlay()
        }
    }

    private fun repeatOrderAndShowOverlay() {
        // Producto del pedido ENTREGADO:
        // 1 x Café Mexicano Regular - $264.00 MXN
        CartManager.addItem(
            imageRes = R.drawable.cafe_mexicano_regular,
            name = "Café Mexicano Regular",
            priceString = "$264.00 MXN",
            quantity = 1
        )

        // Mostrar el overlay de producto añadido (ya creado antes)
        val intent = Intent(this, RepeatOrderSuccessActivity::class.java)
        startActivity(intent)
    }
}
