package com.example.aromalocal

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.setPadding

class AddressesActivity : AppCompatActivity() {

    private lateinit var cardHomeAddress: LinearLayout
    private lateinit var cardWorkAddress: LinearLayout

    private lateinit var tvAddressLabelHome: TextView
    private lateinit var tvAddressHome: TextView
    private lateinit var tvDefaultTag: TextView

    private lateinit var tvAddressLabelWork: TextView
    private lateinit var tvAddressWork: TextView

    private var handledSavedBanner = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_addresses)

        // Header back
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        // Cards
        cardHomeAddress = findViewById(R.id.cardHomeAddress)
        cardWorkAddress = findViewById(R.id.cardWorkAddress)

        tvAddressLabelHome = findViewById(R.id.tvAddressLabelHome)
        tvAddressHome = findViewById(R.id.tvAddressHome)
        tvDefaultTag = findViewById(R.id.tvDefaultTag)

        tvAddressLabelWork = findViewById(R.id.tvAddressLabelWork)
        tvAddressWork = findViewById(R.id.tvAddressWork)

        // Botones de las cards
        val btnEditHome: Button = findViewById(R.id.btnEditHome)
        val btnDeleteHome: ImageButton = findViewById(R.id.btnDeleteHome)
        val btnEditWork: Button = findViewById(R.id.btnEditWork)
        val btnDeleteWork: ImageButton = findViewById(R.id.btnDeleteWork)

        btnEditHome.setOnClickListener { openEditAddress(0) }
        btnDeleteHome.setOnClickListener {
            AddressManager.removeAt(0)
            afterDelete()
        }

        btnEditWork.setOnClickListener { openEditAddress(1) }
        btnDeleteWork.setOnClickListener {
            AddressManager.removeAt(1)
            afterDelete()
        }

        // Botón flotante +
        val btnAddAddress: FrameLayout = findViewById(R.id.btnAddAddress)
        btnAddAddress.setOnClickListener {
            openAddAddress()
        }

        // Bottom nav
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

    override fun onResume() {
        super.onResume()
        refreshUI()
        maybeShowSavedBanner()
    }

    private fun openAddAddress() {
        val intent = Intent(this, AddAddressActivity::class.java)
        startActivity(intent)
    }

    private fun openEditAddress(index: Int) {
        val addresses = AddressManager.getAddresses()
        if (index !in addresses.indices) return

        val intent = Intent(this, AddAddressActivity::class.java)
        intent.putExtra("editIndex", index)
        startActivity(intent)
    }

    private fun afterDelete() {
        val addresses = AddressManager.getAddresses()
        if (addresses.isEmpty()) {
            // SOLO cuando se elimina todo mandamos a AddressesEmptyActivity
            startActivity(Intent(this, AddressesEmptyActivity::class.java))
            finish()
        } else {
            refreshUI()
        }
    }

    private fun refreshUI() {
        val addresses = AddressManager.getAddresses()

        // Address 0 → cardHomeAddress
        if (addresses.size >= 1) {
            val a0 = addresses[0]
            cardHomeAddress.visibility = View.VISIBLE
            tvAddressLabelHome.text = a0.label
            tvAddressHome.text = a0.fullAddress
            tvDefaultTag.visibility = if (a0.isDefault) View.VISIBLE else View.GONE
        } else {
            cardHomeAddress.visibility = View.GONE
        }

        // Address 1 → cardWorkAddress
        if (addresses.size >= 2) {
            val a1 = addresses[1]
            cardWorkAddress.visibility = View.VISIBLE
            tvAddressLabelWork.text = a1.label
            tvAddressWork.text = a1.fullAddress
        } else {
            cardWorkAddress.visibility = View.GONE
        }
    }

    // ---------- OVERLAY / BANNER INFERIOR ----------

    private fun maybeShowSavedBanner() {
        if (handledSavedBanner) return

        val showBanner = intent.getBooleanExtra("EXTRA_ADDRESS_SAVED", false)
        if (!showBanner) return

        handledSavedBanner = true
        intent.removeExtra("EXTRA_ADDRESS_SAVED")

        showAddressSavedOverlay()
    }

    private fun showAddressSavedOverlay() {
        // Root del contenido de la Activity
        val root = findViewById<ViewGroup>(android.R.id.content)

        // Contenedor a pantalla completa
        val container = FrameLayout(this)
        val lpContainer = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT,
            FrameLayout.LayoutParams.MATCH_PARENT
        )
        root.addView(container, lpContainer)

        // Drawable redondeado estilo banner inferior
        val bg = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            // bien redondo tipo "pill"
            cornerRadius = dp(999).toFloat()
            setColor(ContextCompat.getColor(this@AddressesActivity, R.color.al_brown_dark))
        }

        // Banner
        val banner = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16))
            background = bg

            val icon = TextView(this@AddressesActivity).apply {
                text = "✓"
                setTextColor(Color.WHITE)
                textSize = 16f
                setPadding(0, 0, dp(8), 0)
            }

            val tvMessage = TextView(this@AddressesActivity).apply {
                text = "Dirección guardada con éxito   "
                setTextColor(Color.WHITE)
                textSize = 14f
            }

            val tvAction = TextView(this@AddressesActivity).apply {
                text = "Ver direcciones"
                setTextColor(Color.WHITE)
                textSize = 14f
                setTypeface(typeface, Typeface.BOLD)
                setOnClickListener {
                    // Simplemente cerramos el overlay; ya estamos en direcciones
                    root.removeView(container)
                }
            }

            addView(icon)
            addView(tvMessage)
            addView(tvAction)
        }

        val lpBanner = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT,
            FrameLayout.LayoutParams.WRAP_CONTENT,
            Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL
        ).apply {
            bottomMargin = dp(16)
        }

        container.addView(banner, lpBanner)

        // Auto ocultar después de 2 segundos
        banner.postDelayed({
            root.removeView(container)
        }, 2000)
    }

    private fun dp(value: Int): Int {
        val scale = resources.displayMetrics.density
        return (value * scale).toInt()
    }
}
