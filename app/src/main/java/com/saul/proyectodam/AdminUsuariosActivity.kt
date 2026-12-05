package com.saul.proyectodam

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class AdminUsuariosActivity : AppCompatActivity() {

    private lateinit var lvUsuarios: ListView
    private val listaTextos = mutableListOf<String>()
    private val listaIds = mutableListOf<Int>()
    private val listaRoles = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_usuarios)

        lvUsuarios = findViewById(R.id.lvUsuarios)
        cargarUsuarios()

        // Menú de opciones al tocar un usuario de la lista
        lvUsuarios.setOnItemClickListener { _, _, position, _ ->
            val idUsuario = listaIds[position]
            val rolActual = listaRoles[position]
            val nuevoRol = if (rolActual == "admin") "usuario" else "admin"

            AlertDialog.Builder(this)
                .setTitle("Gestionar Usuario")
                .setMessage(listaTextos[position])
                .setPositiveButton("Cambiar rol a '$nuevoRol'") { _, _ ->
                    cambiarRol(idUsuario, nuevoRol)
                }
                .setNegativeButton("Eliminar usuario") { _, _ ->
                    eliminarUsuario(idUsuario)
                }
                .setNeutralButton("Cancelar", null)
                .show()
        }

        findViewById<Button>(R.id.btnSalirAdmin).setOnClickListener {
            startActivity(Intent(this, LoginUsuarioActivity::class.java))
            finish()
        }
    }

    private fun cargarUsuarios() {
        Thread {
            val conn = ConexionSQL.conectar()
            if (conn != null) {
                val stmt = conn.createStatement()
                val rs = stmt.executeQuery("SELECT id, nombre, correo, rol FROM Usuarios")
                listaTextos.clear()
                listaIds.clear()
                listaRoles.clear()

                while (rs.next()) {
                    val id = rs.getInt("id")
                    val nombre = rs.getString("nombre")
                    val correo = rs.getString("correo")
                    val rol = rs.getString("rol")

                    listaIds.add(id)
                    listaRoles.add(rol)
                    listaTextos.add("[$rol] $nombre\n$correo")
                }
                conn.close()

                runOnUiThread {
                    val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, listaTextos)
                    lvUsuarios.adapter = adapter
                }
            }
        }.start()
    }

    private fun cambiarRol(id: Int, nuevoRol: String) {
        Thread {
            val conn = ConexionSQL.conectar()
            if (conn != null) {
                val stmt = conn.prepareStatement("UPDATE Usuarios SET rol = ? WHERE id = ?")
                stmt.setString(1, nuevoRol)
                stmt.setInt(2, id)
                stmt.executeUpdate()
                conn.close()

                runOnUiThread {
                    Toast.makeText(this, "Rol actualizado", Toast.LENGTH_SHORT).show()
                    cargarUsuarios()
                }
            }
        }.start()
    }

    private fun eliminarUsuario(id: Int) {
        Thread {
            val conn = ConexionSQL.conectar()
            if (conn != null) {
                val stmt = conn.prepareStatement("DELETE FROM Usuarios WHERE id = ?")
                stmt.setInt(1, id)
                stmt.executeUpdate()
                conn.close()

                runOnUiThread {
                    Toast.makeText(this, "Usuario eliminado", Toast.LENGTH_SHORT).show()
                    cargarUsuarios()
                }
            }
        }.start()
    }
}