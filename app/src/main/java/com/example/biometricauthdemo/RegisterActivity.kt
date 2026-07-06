package com.example.biometricauthdemo

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val sharedPref = getSharedPreferences("auth_pref", Context.MODE_PRIVATE)

        // Foydalanuvchi tizimga kirgan bo'lsa, uni HomeActivityga yuboring
        val currentEmail = sharedPref.getString("currentEmail", null)
        if (currentEmail != null) {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnRegister.setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Bo‘sh maydonlar tekshiruvi
            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Iltimos, barcha maydonlarni to'ldiring", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Email formatini tekshirish
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Email formati noto‘g‘ri", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Parol uzunligi tekshiruvi
            if (password.length < 6) {
                Toast.makeText(this, "Parol kamida 6 ta belgidan iborat bo‘lishi kerak", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Email bo‘yicha oldingi ro‘yxatdan o‘tgan foydalanuvchini tekshirish
            if (sharedPref.contains(email)) {
                Toast.makeText(this, "Bu email allaqachon ro‘yxatdan o‘tgan", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Ma'lumotlarni saqlash
            sharedPref.edit().apply {
                putString("$email.name", name) // TO‘G‘RI usul
                putString("email", email)
                putString("password", password)
                putString("currentEmail", email) // Yangi foydalanuvchi emaili
                putBoolean("isLoggedIn", false) // hali login qilmagan
                apply()
            }

            Toast.makeText(this, "✅ Ro'yxatdan muvaffaqiyatli o'tdingiz!", Toast.LENGTH_SHORT).show()

            // HomeActivity ga o‘tish
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
