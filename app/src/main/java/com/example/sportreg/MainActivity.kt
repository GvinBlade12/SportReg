package com.example.sportreg

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnClear = findViewById<Button>(R.id.btnClear)

        btnLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        btnClear.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Удалить все данные")
                .setMessage("Вы уверены, что хотите удалить все аккаунты и покупки? Действие необратимо.")
                .setPositiveButton("Удалить") { _, _ ->
                    // Удаляем всё
                    AccountStorage.clearAll(this)
                    CartStorage.clear(this)
                    ProfileStorage.clearPurchased(this)

                    Toast.makeText(this, "Все данные успешно удалены", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Отмена", null)
                .show()
        }

    }
}
