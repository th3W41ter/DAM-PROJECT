package com.saul.proyectodam

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginAdminActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_admin)

        val etCorreo = findViewById<EditText>(R.id.etCorreoAdmin)
        val etPass = findViewById<EditText>(R.id.etPassAdmin)
        val btnEntrar = findViewById<Button>(R.id.btnEntrarAdmin)

        btnEntrar.setOnClickListener {
            val correo = etCorreo.text.toString().trim()
            val pass = etPass.text.toString().trim()

            Thread {
                val conn = ConexionSQL.conectar()
                if (conn != null) {
                    val stmt = conn.prepareStatement(
                        "SELECT id FROM Usuarios WHERE correo = ? AND password = ? AND rol = 'admin'"
                    )
                    stmt.setString(1, correo)
                    stmt.setString(2, pass)
                    val rs = stmt.executeQuery()

                    if (rs.next()) {
                        runOnUiThread {
                            startActivity(Intent(this, AdminUsuariosActivity::class.java))
                            finish()
                        }
                    } else {
                        runOnUiThread {
                            Toast.makeText(this, "Acceso denegado: no eres administrador", Toast.LENGTH_SHORT).show()
                        }
                    }
                    conn.close()
                }
            }.start()
        }
    }
}