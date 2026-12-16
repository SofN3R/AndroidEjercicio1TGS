package com.example.ejercicio1fotos

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import java.io.File

class PhotoPreviewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_photo_preview)

        val rutaFoto = intent.getStringExtra("photo_path")

        if (rutaFoto != null) {
            findViewById<ImageView>(R.id.photoPreview)
                .setImageURI(Uri.fromFile(File(rutaFoto)))
        }

        findViewById<Button>(R.id.btnCancelPreview).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnAcceptPreview).setOnClickListener {
            val rutaFoto = intent.getStringExtra("photo_path")

            if (rutaFoto.isNullOrBlank()) {
                Toast.makeText(this, "No se encontró la foto", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val siguiente = Intent(this, FormActivity::class.java)
            siguiente.putExtra("photo_path", rutaFoto)
            startActivity(siguiente)
            finish()
        }
    }
}