package com.saul.proyectodam

import android.util.Log
import java.sql.Connection
import java.sql.DriverManager

object ConexionSQL {
    // 10.0.2.2 apunta al localhost de tu PC desde el emulador Android.
    // Si usas un celular físico por Wi-Fi, cambia 10.0.2.2 por la IPv4 de tu PC.
    private const val IP = "10.0.2.2"
    private const val PUERTO = "1433"
    private const val BD = "AppUsuariosDB"
    private const val USUARIO = "sa"
    private const val PASSWORD = "PasswordFuerte123!"

    fun conectar(): Connection? {
        return try {
            Class.forName("net.sourceforge.jtds.jdbc.Driver")
            val url = "jdbc:jtds:sqlserver://$IP:$PUERTO/$BD"
            DriverManager.getConnection(url, USUARIO, PASSWORD)
        } catch (e: Exception) {
            Log.e("SQL_ERROR", "Error de conexión: ${e.message}")
            null
        }
    }
}