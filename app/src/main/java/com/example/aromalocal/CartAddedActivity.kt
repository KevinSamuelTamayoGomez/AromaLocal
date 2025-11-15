package com.example.aromalocal

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CartAddedActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart_added)

        // Blur de fondo en Android 12+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            window.setBackgroundBlurRadius(40)
        }

        val overlayRoot = findViewById<View>(R.id.overlayRoot)
        val layoutBanner = findViewById<View>(R.id.layoutBanner)
        val tvSeeCart = findViewById<TextView>(R.id.tvSeeCart)

        // Cerrar tocando fuera del banner
        overlayRoot.setOnClickListener {
            finish()
        }

        // Consumir el click en el banner para que no se cierre
        layoutBanner.setOnClickListener {
            // no-op
        }

        // Ir al carrito
        tvSeeCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
            finish() // cerramos el overlay
        }
    }
}
