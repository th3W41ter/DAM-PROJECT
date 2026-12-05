package com.saul.proyectodam

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegistroUsuarioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro_usuario)

        val etNombre = findViewById<EditText>(R.id.etNombreReg)
        val etCorreo = findViewById<EditText>(R.id.etCorreoReg)
        val etPass = findViewById<EditText>(R.id.etPassReg)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val correo = etCorreo.text.toString().trim()
            val pass = etPass.text.toString().trim()

            if (nombre.isEmpty() || correo.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Thread {
                val conn = ConexionSQL.conectar()
                if (conn != null) {
                    try {
                        val stmt = conn.prepareStatement(
                            "INSERT INTO Usuarios (nombre, correo, password, rol) VALUES (?, ?, ?, 'usuario')"
                        )
                        stmt.setString(1, nombre)
                        stmt.setString(2, correo)
                        stmt.setString(3, pass)
                        stmt.executeUpdate()
                        conn.close()

                        runOnUiThread {
                            Toast.makeText(this, "Cuenta creada con éxito", Toast.LENGTH_SHORT).show()
                            finish() // Regresa al login
                        }
                    } catch (e: Exception) {
                        runOnUiThread {
                            Toast.makeText(this, "Error: el correo ya existe", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }.start()
        }
    }
}