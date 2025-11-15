package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (CartManager.isEmpty()) {
            setContentView(R.layout.activity_cart_empty)
            setupEmptyCartUI()
        } else {
            setContentView(R.layout.activity_cart_items)
            setupCartWithItemsUI()
        }
    }

    // --------- CARRITO VACÍO ---------
    private fun setupEmptyCartUI() {
        val btnExplore: Button = findViewById(R.id.btnExploreCoffees)
        val navHome: LinearLayout = findViewById(R.id.navHome)
        val navCart: LinearLayout = findViewById(R.id.navCart)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        btnExplore.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        navHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        navCart.setOnClickListener { /* ya estamos aquí */ }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }

    // --------- CARRITO CON ITEMS ---------
    private fun setupCartWithItemsUI() {
        val container: LinearLayout = findViewById(R.id.cartItemsContainer)
        val tvSubtotal: TextView = findViewById(R.id.tvSummarySubtotal)
        val tvTotal: TextView = findViewById(R.id.tvSummaryTotal)
        val btnCheckout: Button = findViewById(R.id.btnCheckout)

        val navHome: LinearLayout = findViewById(R.id.navHome)
        val navCart: LinearLayout = findViewById(R.id.navCart)
        val navProfile: LinearLayout = findViewById(R.id.navProfile)

        fun refreshSummary() {
            val subtotal = CartManager.subtotal()
            val total = CartManager.total()
            tvSubtotal.text = "Subtotal: ${CartManager.formatPrice(subtotal)}"
            tvTotal.text = "Total: ${CartManager.formatPrice(total)}"
        }

        fun refreshOrShowEmpty() {
            if (CartManager.isEmpty()) {
                // Cambiamos a layout vacío
                CartManager.clear() // por si acaso
                recreate()
            } else {
                refreshSummary()
            }
        }

        container.removeAllViews()
        val inflater = LayoutInflater.from(this)

        CartManager.items.forEach { item ->
            val itemView = inflater.inflate(R.layout.item_cart_product, container, false)

            val ivProduct = itemView.findViewById<ImageView>(R.id.ivCartProduct)
            val tvName = itemView.findViewById<TextView>(R.id.tvCartProductName)
            val tvPrice = itemView.findViewById<TextView>(R.id.tvCartProductPrice)
            val tvQuantity = itemView.findViewById<TextView>(R.id.tvCartQuantity)
            val btnMinus = itemView.findViewById<TextView>(R.id.btnCartMinus)
            val btnPlus  = itemView.findViewById<TextView>(R.id.btnCartPlus)
            val ivDelete = itemView.findViewById<ImageView>(R.id.ivDeleteItem)

            ivProduct.setImageResource(item.imageRes)
            tvName.text = item.name
            tvPrice.text = CartManager.formatPrice(item.unitPrice)
            tvQuantity.text = item.quantity.toString()
            updateMinusState(btnMinus, item.quantity)

            btnPlus.setOnClickListener {
                item.quantity++
                tvQuantity.text = item.quantity.toString()
                updateMinusState(btnMinus, item.quantity)
                refreshSummary()
            }

            btnMinus.setOnClickListener {
                if (item.quantity > 1) {
                    item.quantity--
                    tvQuantity.text = item.quantity.toString()
                    updateMinusState(btnMinus, item.quantity)
                    refreshSummary()
                }
            }

            ivDelete.setOnClickListener {
                CartManager.removeItem(item)
                container.removeView(itemView)
                refreshOrShowEmpty()
            }

            container.addView(itemView)
        }

        // Inicializar resumen
        refreshSummary()

        // Checkout
        btnCheckout.setOnClickListener {
            startActivity(Intent(this, CheckoutActivity::class.java))
        }

        // Bottom nav
        navHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        navCart.setOnClickListener { /* ya aquí */ }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }

    private fun updateMinusState(btnMinus: TextView, quantity: Int) {
        val enabled = quantity > 1
        btnMinus.isEnabled = enabled
        btnMinus.alpha = if (enabled) 1f else 0.4f
    }

}
