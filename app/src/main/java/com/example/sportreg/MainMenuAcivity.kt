package com.example.sportreg

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import android.view.MenuItem

class MainMenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_menu)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        // Показываем первую вкладку при старте
        openFragment(TournamentsFragment())

        bottomNav.setOnItemSelectedListener { menuItem: MenuItem ->
            when (menuItem.itemId) {
                R.id.nav_tournaments -> openFragment(TournamentsFragment())
                R.id.nav_cart -> openFragment(CartFragment())
                R.id.nav_profile -> openFragment(ProfileFragment())
            }
            true
        }
    }

    // Функция для замены фрагментов
    private fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
