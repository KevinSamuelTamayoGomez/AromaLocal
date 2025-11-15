package com.example.aromalocal

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RepeatOrderSuccessActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_repeat_order_success)

        // Blur de fondo en Android 12+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            window.setBackgroundBlurRadius(40)
        }

        val overlayRoot: View = findViewById(R.id.overlayRoot)
        val layoutBanner: View = findViewById(R.id.layoutBanner)
        val tvSeeCart: TextView = findViewById(R.id.tvSeeCart)

        // Cerrar tocando fuera del banner → ir al carrito
        overlayRoot.setOnClickListener {
            goToCart()
        }

        // Consumir el click en el banner para que no lo cierre
        layoutBanner.setOnClickListener {
            // no-op
        }

        // Botón "Ver carrito"
        tvSeeCart.setOnClickListener {
            goToCart()
        }
    }

    private fun goToCart() {
        val intent = Intent(this, CartActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(intent)
        finish()
    }
}
