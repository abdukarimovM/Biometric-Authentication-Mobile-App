package com.example.biometricauthdemo

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.biometricauthdemo.utils.LogUtils

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val sharedPref = getSharedPreferences("auth_pref", Context.MODE_PRIVATE)

        // Foydalanuvchining emailini olish
        val currentEmail = sharedPref.getString("currentEmail", null)

        // Agar foydalanuvchi tizimga kirgan bo'lsa
        if (currentEmail != null) {
            // Foydalanuvchi nomini olish
            val name = sharedPref.getString("$currentEmail.name", "Foydalanuvchi")

            // Xush kelibsiz matni + loglar
            val logs = LogUtils.readLogs(this)
            val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
            tvWelcome.text = "Xush kelibsiz, $name!\n\nSo‘nggi kirishlar:\n$logs"

            // Profil tugmasi
            val btnProfile = findViewById<Button>(R.id.btnProfile)
            btnProfile.setOnClickListener {
                // Profilni ko'rsatish uchun dialog ochish
                val dialog = ProfileDialogFragment().apply {
                    // Foydalanuvchi ma'lumotlarini fragmentga yuborish
                    arguments = Bundle().apply {
                        putString("name", name)
                        putString("email", currentEmail)
                    }
                }
                dialog.show(supportFragmentManager, "ProfileDialog")
            }
        } else {
            // Agar foydalanuvchi tizimga kirgan bo'lmasa, login sahifasiga qaytish
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
