package com.example.ejercicio1fotos

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import java.io.File

class FormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val rutaFoto = intent.getStringExtra("photo_path")

        if (rutaFoto != null) {
            findViewById<ImageView>(R.id.formPhotoPreview)
                .setImageURI(Uri.fromFile(File(rutaFoto)))
        }

        findViewById<Button>(R.id.btnCancelForm).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
            startActivity(intent)
            finish()
        }

        findViewById<Button>(R.id.btnSavePhoto).setOnClickListener {
            val nombre = findViewById<EditText>(R.id.inputPhotoName).text.toString().trim()
            val descripcion =
                findViewById<EditText>(R.id.inputPhotoDescription).text.toString().trim()

            if (nombre.isBlank() || descripcion.isBlank()) {
                Toast.makeText(this, "Completa el nombre y la descripción", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Formulario listo; luego lo guardamos en SQLite", Toast.LENGTH_SHORT).show()
            }
        }
    }
}