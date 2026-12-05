package com.saul.proyectodam

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginUsuarioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_usuario)

        val etCorreo = findViewById<EditText>(R.id.etCorreoUser)
        val etPass = findViewById<EditText>(R.id.etPassUser)
        val btnEntrar = findViewById<Button>(R.id.btnEntrarUser)
        val btnIrRegistro = findViewById<Button>(R.id.btnIrRegistro)
        val btnIrAdmin = findViewById<Button>(R.id.btnIrAdmin)

        btnEntrar.setOnClickListener {
            val correo = etCorreo.text.toString().trim()
            val pass = etPass.text.toString().trim()

            if (correo.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Thread {
                val conn = ConexionSQL.conectar()
                if (conn != null) {
                    val stmt = conn.prepareStatement(
                        "SELECT nombre FROM Usuarios WHERE correo = ? AND password = ? AND rol = 'usuario'"
                    )
                    stmt.setString(1, correo)
                    stmt.setString(2, pass)
                    val rs = stmt.executeQuery()

                    if (rs.next()) {
                        val nombre = rs.getString("nombre")
                        runOnUiThread {
                            val intent = Intent(this, InicioActivity::class.java)
                            intent.putExtra("NOMBRE_USUARIO", nombre)
                            startActivity(intent)
                            finish()
                        }
                    } else {
                        runOnUiThread {
                            Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
                        }
                    }
                    conn.close()
                } else {
                    runOnUiThread {
                        Toast.makeText(this, "Sin conexión a SQL Server", Toast.LENGTH_SHORT).show()
                    }
                }
            }.start()
        }

        btnIrRegistro.setOnClickListener {
            startActivity(Intent(this, RegistroUsuarioActivity::class.java))
        }

        btnIrAdmin.setOnClickListener {
            startActivity(Intent(this, LoginAdminActivity::class.java))
        }
    }
}