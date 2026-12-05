package com.saul.proyectodam

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class InicioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio)

        val nombre = intent.getStringExtra("NOMBRE_USUARIO") ?: "Usuario"
        findViewById<TextView>(R.id.tvBienvenida).text = "Hola, $nombre"

        findViewById<Button>(R.id.btnCerrarSesionUser).setOnClickListener {
            startActivity(Intent(this, LoginUsuarioActivity::class.java))
            finish()
        }
    }
}