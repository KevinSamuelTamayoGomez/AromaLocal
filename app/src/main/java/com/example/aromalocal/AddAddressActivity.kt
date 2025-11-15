package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddAddressActivity : AppCompatActivity() {

    private lateinit var etAddressName: EditText
    private lateinit var etContactName: EditText
    private lateinit var etStreet: EditText
    private lateinit var etNeighborhood: EditText
    private lateinit var etState: EditText
    private lateinit var etPostalCode: EditText
    private lateinit var etInstructions: EditText
    private lateinit var switchDefault: Switch

    private var editIndex: Int = -1   // -1 = agregar, >=0 = editar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_address)

        // Inputs
        etAddressName = findViewById(R.id.etAddressName)
        etContactName = findViewById(R.id.etContactName)
        etStreet = findViewById(R.id.etStreet)
        etNeighborhood = findViewById(R.id.etNeighborhood)
        etState = findViewById(R.id.etState)
        etPostalCode = findViewById(R.id.etPostalCode)
        etInstructions = findViewById(R.id.etInstructions)
        switchDefault = findViewById(R.id.switchDefault)

        // Header back
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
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

        // ¿Venimos a editar?
        editIndex = intent.getIntExtra("editIndex", -1)
        if (editIndex >= 0) {
            val addresses = AddressManager.getAddresses()
            if (editIndex in addresses.indices) {
                val a = addresses[editIndex]
                etAddressName.setText(a.label)
                etContactName.setText(a.contactName)
                etStreet.setText(a.street)
                etNeighborhood.setText(a.neighborhood)
                etState.setText(a.state)
                etPostalCode.setText(a.postalCode)
                etInstructions.setText(a.instructions)
                switchDefault.isChecked = a.isDefault
            }
        }

        // Guardar
        findViewById<Button>(R.id.btnSaveAddress).setOnClickListener {
            saveAddress()
        }
    }

    private fun saveAddress() {
        val label = etAddressName.text.toString().trim()
        val contact = etContactName.text.toString().trim()
        val street = etStreet.text.toString().trim()
        val neighborhood = etNeighborhood.text.toString().trim()
        val state = etState.text.toString().trim()
        val postal = etPostalCode.text.toString().trim()
        val instr = etInstructions.text.toString().trim()
        val isDefault = switchDefault.isChecked

        // Validación básica
        if (label.isEmpty() || street.isEmpty() || state.isEmpty() || postal.isEmpty()) {
            Toast.makeText(
                this,
                "Completa al menos: nombre, calle, estado y código postal.",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val newAddress = Address(
            label = label,
            contactName = contact,
            street = street,
            neighborhood = neighborhood,
            state = state,
            postalCode = postal,
            instructions = instr,
            isDefault = isDefault
        )

        if (editIndex >= 0) {
            AddressManager.updateAddress(editIndex, newAddress)
        } else {
            AddressManager.addAddress(newAddress)
        }

// Ahora mostramos el overlay de éxito, igual que con el perfil
        val intent = Intent(this, AddAddressSuccessActivity::class.java)
        startActivity(intent)
        finish()

    }
}
