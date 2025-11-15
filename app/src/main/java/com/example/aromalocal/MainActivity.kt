package com.example.aromalocal

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.aromalocal.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1) Inflar el binding y poner el layout
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2) Clicks en cada tarjeta de café
        // 1) El Café–Tal Apan
        binding.itemCafeTalApan.setOnClickListener {
            val i = Intent(this, ProductDetailActivity::class.java)
            i.putExtra("imageRes", R.drawable.cafe_tal_apan)
            i.putExtra("name", "El Café–Tal Apan")
            i.putExtra("subtitle", "Café de Grano cosecha")
            i.putExtra(
                "description",
                "Café de altura 100% arábica.\n" +
                        "Notas a chocolate y caramelo.\n" +
                        "Tueste medio ideal para cafetera de filtro o prensa francesa."
            )
            i.putExtra("price", "$410.00 MXN")
            startActivity(i)
        }

        // 2) Café Mexicano Regular
        binding.itemCafeMexicano.setOnClickListener {
            val i = Intent(this, ProductDetailActivity::class.java)
            i.putExtra("imageRes", R.drawable.cafe_mexicano_regular)
            i.putExtra("name", "Café Mexicano Regular")
            i.putExtra("subtitle", "Café Mexicano")
            i.putExtra(
                "description",
                "Café 100% puro tostado y molido.\n" +
                        "Mezcla especial y única de granos.\n" +
                        "Kosher.\n" +
                        "Explora nuestra gama de productos.\n" +
                        "Una vez abierto, conservar en lugar fresco y seco."
            )
            i.putExtra("price", "$264.00 MXN")
            startActivity(i)
        }

        // 3) Café Monte Grande
        binding.itemCafeMonteGrande.setOnClickListener {
            val i = Intent(this, ProductDetailActivity::class.java)
            i.putExtra("imageRes", R.drawable.cafe_monte_grande)
            i.putExtra("name", "Café Monte Grande")
            i.putExtra("subtitle", "Tueste americano")
            i.putExtra(
                "description",
                "Mezcla de granos seleccionados con tueste americano.\n" +
                        "Perfil balanceado, ideal para espresso y bebidas con leche."
            )
            i.putExtra("price", "$420.00 MXN")
            startActivity(i)
        }

        // 4) TRESSO Café de Chiapas
        binding.itemCafeTresso.setOnClickListener {
            val i = Intent(this, ProductDetailActivity::class.java)
            i.putExtra("imageRes", R.drawable.tresso_chiapas)
            i.putExtra("name", "TRESSO Café de Chiapas")
            i.putExtra("subtitle", "1 Kg en grano")
            i.putExtra(
                "description",
                "Café de Chiapas de altura.\n" +
                        "Aromas frutales y dulces, acidez brillante.\n" +
                        "Presentación de 1 kg ideal para cafeterías y amantes del café."
            )
            i.putExtra("price", "$576.52 MXN")
            startActivity(i)
        }

        // 3) BottomNav: Home seleccionado por defecto
        setSelectedTab(Tab.HOME)

        binding.navHome.setOnClickListener {
            setSelectedTab(Tab.HOME)
            // Aquí ya estás en Home, así que solo cambiamos el highlight
        }

        binding.navCart.setOnClickListener {
            setSelectedTab(Tab.CART)
            startActivity(Intent(this, CartActivity::class.java))
        }

        binding.navProfile.setOnClickListener {
            setSelectedTab(Tab.PROFILE)
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun setSelectedTab(tab: Tab) {
        // Reset: quitar fondo y poner colores apagados
        binding.navHome.background = null
        binding.navCart.background = null
        binding.navProfile.background = null

        val normalTextColor = ContextCompat.getColor(this, R.color.al_beige_light)
        val selectedTextColor = ContextCompat.getColor(this, R.color.al_brown_main)

        binding.tvHome.setTextColor(normalTextColor)
        binding.tvCart.setTextColor(normalTextColor)
        binding.tvProfile.setTextColor(normalTextColor)

        binding.ivHome.setColorFilter(normalTextColor)
        binding.ivCart.setColorFilter(normalTextColor)
        binding.ivProfile.setColorFilter(normalTextColor)

        // Activar solo la pestaña seleccionada
        when (tab) {
            Tab.HOME -> {
                binding.navHome.background =
                    ContextCompat.getDrawable(this, R.drawable.bg_nav_selected)
                binding.tvHome.setTextColor(selectedTextColor)
                binding.ivHome.setColorFilter(selectedTextColor)
            }
            Tab.CART -> {
                binding.navCart.background =
                    ContextCompat.getDrawable(this, R.drawable.bg_nav_selected)
                binding.tvCart.setTextColor(selectedTextColor)
                binding.ivCart.setColorFilter(selectedTextColor)
            }
            Tab.PROFILE -> {
                binding.navProfile.background =
                    ContextCompat.getDrawable(this, R.drawable.bg_nav_selected)
                binding.tvProfile.setTextColor(selectedTextColor)
                binding.ivProfile.setColorFilter(selectedTextColor)
            }
        }
    }

    private enum class Tab {
        HOME, CART, PROFILE
    }
}
