package com.example.biometricauthdemo

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.biometric.BiometricPrompt.PromptInfo
import androidx.core.content.ContextCompat
import com.example.biometricauthdemo.utils.LogUtils

class MainActivity : AppCompatActivity() {

    private val sharedPrefs by lazy { getSharedPreferences("auth_pref", Context.MODE_PRIVATE) }

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Ro‘yxatdan o‘tmagan foydalanuvchi → RegisterActivity
        if (!sharedPrefs.contains("email") || !sharedPrefs.contains("password")) {
            startActivity(Intent(this, RegisterActivity::class.java))
            finish()
            return
        }

        // 2. Tizimga allaqachon kirgan foydalanuvchi → HomeActivity
        if (isUserLoggedIn()) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        // 3. Kirish UI'sini ko‘rsatish
        setContentView(R.layout.activity_main)

        // 4. Biometrik autentifikatsiyani tekshirish
        val biometricManager = BiometricManager.from(this)
        when (biometricManager.canAuthenticate(
            BiometricManager.Authenticators.BIOMETRIC_WEAK or BiometricManager.Authenticators.DEVICE_CREDENTIAL)) {
            BiometricManager.BIOMETRIC_SUCCESS -> {
                // Biometrik autentifikatsiya mavjud
            }
            else -> {
                // Biometrik mavjud emas → PIN orqali kirish
                Toast.makeText(this, "Biometrik mavjud emas, PIN orqali kiring", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, PinActivity::class.java))
                finish()
            }
        }

        // 5. Biometrik kirish
        val btnBiometric = findViewById<Button>(R.id.btnBiometric)
        btnBiometric.setOnClickListener {
            showBiometricPrompt()
        }

        // 6. PIN orqali kirish
        val btnPinLogin = findViewById<Button>(R.id.btnPinLogin)
        btnPinLogin.setOnClickListener {
            startActivity(Intent(this, PinActivity::class.java))
        }
    }

    private fun isUserLoggedIn(): Boolean {
        return sharedPrefs.getBoolean("isLoggedIn", false)
    }

    private fun setUserLoggedIn(loggedIn: Boolean) {
        sharedPrefs.edit().putBoolean("isLoggedIn", loggedIn).apply()
    }

    private fun showBiometricPrompt() {
        val executor = ContextCompat.getMainExecutor(this)

        val biometricPrompt = BiometricPrompt(this, executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)

                    LogUtils.writeLog(this@MainActivity, "Biometrik")

                    setUserLoggedIn(true)

                    startActivity(Intent(this@MainActivity, HomeActivity::class.java))
                    finish()
                    Toast.makeText(this@MainActivity, "✅ Muvaffaqiyatli autentifikatsiya!", Toast.LENGTH_SHORT).show()
                }

                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    Toast.makeText(this@MainActivity, "❌ Autentifikatsiya muvaffaqiyatsiz", Toast.LENGTH_SHORT).show()
                }
            })

        val promptInfo = PromptInfo.Builder()
            .setTitle("Biometrik autentifikatsiya")
            .setSubtitle("Barmoq izi yoki yuz orqali kirish")
            .setNegativeButtonText("Bekor qilish")
            .build()

        biometricPrompt.authenticate(promptInfo)
    }
}
