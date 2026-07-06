package com.example.biometricauthdemo.utils

import android.content.Context
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

object LogUtils {
    fun writeLog(context: Context, method: String) {
        val logFile = File(context.filesDir, "login_logs.txt")
        val time = SimpleDateFormat("yyyy-MM-dd || HH:mm:ss", Locale.getDefault()).format(Date())
        val log = "$time - $method orqali kirildi\n"
        logFile.appendText(log)
    }

    fun readLogs(context: Context): String {
        val logFile = File(context.filesDir, "login_logs.txt")
        return if (logFile.exists()) logFile.readText() else "Loglar mavjud emas"
    }
}
