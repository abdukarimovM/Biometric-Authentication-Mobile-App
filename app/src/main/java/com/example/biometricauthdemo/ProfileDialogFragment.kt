package com.example.biometricauthdemo

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.Window
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.DialogFragment

class ProfileDialogFragment : DialogFragment() {

    @SuppressLint("InflateParams", "SetTextI18n")
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

        val view = requireActivity().layoutInflater.inflate(R.layout.dialog_profile, null)

        val tvName = view.findViewById<TextView>(R.id.tvName)
        val tvEmail = view.findViewById<TextView>(R.id.tvEmail)
        val btnLogout = view.findViewById<Button>(R.id.btnLogout)

        val sharedPref = requireActivity().getSharedPreferences("auth_pref", Context.MODE_PRIVATE)
        val currentEmail = sharedPref.getString("currentEmail", null)
        val name = sharedPref.getString("$currentEmail.name", "Foydalanuvchi")

        tvName.text = "Ism: $name"
        tvEmail.text = "Email: $currentEmail"

        btnLogout.setOnClickListener {
            sharedPref.edit().apply {
                remove("currentEmail")
                putBoolean("isLoggedIn", false)
                apply()
            }

            val intent = Intent(requireActivity(), RegisterActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            requireActivity().finish()
        }

        dialog.setContentView(view)
        return dialog
    }
}
