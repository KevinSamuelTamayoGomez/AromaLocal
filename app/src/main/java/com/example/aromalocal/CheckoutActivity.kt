package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        // Header
        val btnBack: ImageButton = findViewById(R.id.btnBack)
        btnBack.setOnClickListener { finish() }

        val btnChangeAddress = findViewById<TextView>(R.id.btnChangeAddress)
        val btnChangePayment = findViewById<TextView>(R.id.btnChangePayment)

        btnChangeAddress.setOnClickListener {
            val hasAddresses = AddressManager.getAddresses().isNotEmpty()

            val intent = if (hasAddresses) {
                Intent(this, AddressesActivity::class.java)
            } else {
                Intent(this, AddressesEmptyActivity::class.java)
            }

            startActivity(intent)
        }

        btnChangePayment.setOnClickListener {
            startActivity(Intent(this, ChangePaymentMethodActivity::class.java))
        }


        val tvSubtotal: TextView = findViewById(R.id.tvSummarySubtotal)
        val tvShipping: TextView = findViewById(R.id.tvSummaryShipping)
        val tvTotal: TextView = findViewById(R.id.tvSummaryTotal)

        val subtotal = CartManager.subtotal()
        val total = CartManager.total()
        val shipping = CartManager.shippingCost()

        tvSubtotal.text = CartManager.formatPrice(subtotal)
        tvShipping.text = CartManager.formatPrice(shipping)
        tvTotal.text = CartManager.formatPrice(total)

        val btnConfirm: Button = findViewById(R.id.btnConfirmOrder)
        btnConfirm.setOnClickListener {
            // Limpiamos el carrito
            CartManager.clear()

            // Ir a la pantalla de pedido confirmado
            val intent = Intent(this, OrderConfirmedActivity::class.java)
            startActivity(intent)
            finish()
        }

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
    }
}
