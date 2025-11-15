package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.RadioButton
import androidx.appcompat.app.AppCompatActivity

class ChangePaymentMethodActivity : AppCompatActivity() {

    private lateinit var rbCurrentCard: RadioButton
    private lateinit var rbAddNewCard: RadioButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Usa el layout que hicimos antes
        setContentView(R.layout.activity_change_payment_method)

        // ----------- Header back -----------
        val btnBack: ImageButton = findViewById(R.id.btnBack)
        btnBack.setOnClickListener {
            // Solo regresamos al checkout
            finish()
        }

        // ----------- Radio buttons -----------
        rbCurrentCard = findViewById(R.id.rbCurrentCard)
        rbAddNewCard = findViewById(R.id.rbAddNewCard)

        // Que se comporten como un grupo manualmente
        rbCurrentCard.setOnClickListener {
            rbCurrentCard.isChecked = true
            rbAddNewCard.isChecked = false
        }

        rbAddNewCard.setOnClickListener {
            rbCurrentCard.isChecked = false
            rbAddNewCard.isChecked = true
        }

        // ----------- Botón Guardar cambios -----------
        val btnSave: Button = findViewById(R.id.btnSavePaymentMethod)
        btnSave.setOnClickListener {
            // Aquí podrías guardar el método seleccionado en preferencias, etc.
            // De momento solo regresamos al checkout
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
    }
}
