package com.example.biometricauthdemo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.biometricauthdemo.utils.LogUtils


class PinActivity : AppCompatActivity() {

    private val correctPin = "1234"  // Bu yerga test uchun PIN yoziladi

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pin)

        val pinInput = findViewById<EditText>(R.id.pinEditText)
        val loginBtn = findViewById<Button>(R.id.btnLogin)

        loginBtn.setOnClickListener {
            val enteredPin = pinInput.text.toString()
            if (enteredPin == correctPin) {

                LogUtils.writeLog(this, "PIN")

                val sharedPref = getSharedPreferences("auth_pref", MODE_PRIVATE)
                sharedPref.edit().putBoolean("isLoggedIn", true).apply()

                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "❌ PIN noto‘g‘ri", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
