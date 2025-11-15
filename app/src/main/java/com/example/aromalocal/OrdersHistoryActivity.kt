package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrdersHistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orders_history)

        // Back
        val btnBack: ImageButton = findViewById(R.id.btnBack)
        btnBack.setOnClickListener { finish() }

        // Bottom nav
        val navHome: LinearLayout = findViewById(R.id.navHome)
        val navCart: LinearLayout = findViewById(R.id.navCart)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        val btnViewDetail1: TextView = findViewById(R.id.btnViewDetail1)
        val btnViewDetail2: TextView = findViewById(R.id.btnViewDetail2)
        val btnViewDetail3: TextView = findViewById(R.id.btnViewDetail3)

        navHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        navCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
            finish()
        }

        // Perfil ya está “seleccionado”, no hace falta cambiar de pantalla
        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }


        btnViewDetail1.setOnClickListener {
            val intent = Intent(this, OrderDetailActivity::class.java)
            startActivity(intent)
        }

        btnViewDetail2.setOnClickListener {
            startActivity(Intent(this, OrderDetailCancelledActivity::class.java))
        }

        btnViewDetail3.setOnClickListener {
            startActivity(Intent(this, OrderDetailDeliveredActivity::class.java))
        }


    }
}
