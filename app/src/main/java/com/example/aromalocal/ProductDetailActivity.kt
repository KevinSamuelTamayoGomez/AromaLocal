package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var ivProduct: ImageView
    private lateinit var tvName: TextView
    private lateinit var tvSubtitle: TextView
    private lateinit var tvDescription: TextView
    private lateinit var tvPrice: TextView

    private lateinit var tvQuantity: TextView
    private lateinit var btnMinus: Button
    private lateinit var btnPlus: Button
    private lateinit var btnAddToCart: Button

    private var quantity = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        // --- Views ---
        ivProduct = findViewById(R.id.ivProduct)
        tvName = findViewById(R.id.tvProductName)
        tvSubtitle = findViewById(R.id.tvProductSubtitle)
        tvDescription = findViewById(R.id.tvProductDescription)
        tvPrice = findViewById(R.id.tvProductPrice)

        tvQuantity = findViewById(R.id.tvQuantity)
        btnMinus = findViewById(R.id.btnMinus)
        btnPlus = findViewById(R.id.btnPlus)
        btnAddToCart = findViewById(R.id.btnAddToCart)

        val btnBack: ImageButton = findViewById(R.id.btnBack)

        // --- Bottom nav ---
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
            // TODO: abrir pantalla Perfil cuando la tengas
        }

        // --- Datos por Intent ---
        val imageRes = intent.getIntExtra("imageRes", R.drawable.cafe_mexicano_regular)
        val name = intent.getStringExtra("name") ?: "Café"
        val subtitle = intent.getStringExtra("subtitle") ?: ""
        val description = intent.getStringExtra("description") ?: ""
        val price = intent.getStringExtra("price") ?: ""

        ivProduct.setImageResource(imageRes)
        tvName.text = name
        tvSubtitle.text = subtitle
        tvDescription.text = description
        tvPrice.text = price

        // --- Cantidad inicial ---
        quantity = 1
        tvQuantity.text = quantity.toString()
        updateMinusState()

        btnPlus.setOnClickListener {
            quantity++
            tvQuantity.text = quantity.toString()
            updateMinusState()
        }

        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                tvQuantity.text = quantity.toString()
                updateMinusState()
            }
        }

        btnBack.setOnClickListener {
            finish()
        }

        // --- Al agregar al carrito abrimos la pantalla borrosa ---
        btnAddToCart.setOnClickListener {
            // Agregar al carrito (acumula cantidades si ya existe)
            CartManager.addItem(
                imageRes = imageRes,
                name = name,
                priceString = price,
                quantity = quantity
            )

            // Mostrar overlay
            val intent = Intent(this, CartAddedActivity::class.java)
            startActivity(intent)
        }
    }

    private fun updateMinusState() {
        val enabled = quantity > 1
        btnMinus.isEnabled = enabled
        btnMinus.alpha = if (enabled) 1f else 0.4f
    }
}
