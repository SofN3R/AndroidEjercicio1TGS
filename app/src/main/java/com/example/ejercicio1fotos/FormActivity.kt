package com.example.ejercicio1fotos

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.File
import java.io.IOException

class FormActivity : AppCompatActivity() {

    private lateinit var database: PhotoDatabaseHelper
    private var photoPath: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        database = PhotoDatabaseHelper(this)
        photoPath = intent.getStringExtra("photo_path")

        if (photoPath != null) {
            findViewById<ImageView>(R.id.formPhotoPreview)
                .setImageURI(Uri.fromFile(File(photoPath!!)))
        }

        findViewById<Button>(R.id.btnCancelForm).setOnClickListener {
            volverAlInicio()
        }

        findViewById<Button>(R.id.btnSavePhoto).setOnClickListener {
            guardarFoto()
        }
    }

    private fun guardarFoto() {
        val name = findViewById<EditText>(R.id.inputPhotoName)
            .text.toString().trim()

        val description = findViewById<EditText>(R.id.inputPhotoDescription)
            .text.toString().trim()

        if (name.isBlank() || description.isBlank()) {
            Toast.makeText(
                this,
                "Completa el nombre y la descripción",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val temporaryPath = photoPath
        if (temporaryPath.isNullOrBlank()) {
            Toast.makeText(this, "No se encontró la foto", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val temporaryPhoto = File(temporaryPath)
            if (!temporaryPhoto.exists()) {
                throw IOException("El archivo temporal de la foto ya no existe")
            }

            val photosFolder = File(filesDir, "photos")
            if (!photosFolder.exists() && !photosFolder.mkdirs()) {
                throw IOException("No se pudo crear la carpeta de fotos")
            }

            val permanentPhoto = File(
                photosFolder,
                "photo_${System.currentTimeMillis()}.jpg"
            )

            temporaryPhoto.copyTo(permanentPhoto)

            val rowId = database.savePhoto(
                name,
                description,
                permanentPhoto.absolutePath
            )

            if (rowId == -1L) {
                permanentPhoto.delete()
                throw IOException("SQLite no pudo guardar los datos")
            }

            Toast.makeText(this, "Recuerdo guardado", Toast.LENGTH_SHORT).show()
            volverAlInicio()

        } catch (error: Exception) {
            Toast.makeText(
                this,
                "No se pudo guardar: ${error.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun volverAlInicio() {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        startActivity(intent)
        finish()
    }
}