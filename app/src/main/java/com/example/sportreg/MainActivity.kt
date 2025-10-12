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
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        btnRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        btnClear.setOnClickListener {
            // Диалог подтверждения
            AlertDialog.Builder(this)
                .setTitle("Удалить все аккаунты")
                .setMessage("Вы уверены, что хотите удалить все аккаунты? Действие необратимо.")
                .setPositiveButton("Удалить") { _, _ ->
                    AccountStorage.clearAll(this)
                    Toast.makeText(this, "Все аккаунты удалены", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Отмена", null)
                .show()
        }
    }
}