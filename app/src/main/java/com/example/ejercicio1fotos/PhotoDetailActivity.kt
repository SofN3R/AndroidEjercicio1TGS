package com.example.ejercicio1fotos

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.File

class PhotoDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_photo_detail)

        val photoId = intent.getLongExtra("photo_id", -1L)
        val photo = PhotoDatabaseHelper(this).getPhoto(photoId)

        if (photo == null) {
            Toast.makeText(this, "No se encontró esa foto", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        findViewById<ImageView>(R.id.detailPhoto)
            .setImageURI(Uri.fromFile(File(photo.imagePath)))

        findViewById<TextView>(R.id.detailName).text = photo.name
        findViewById<TextView>(R.id.detailDescription).text = photo.description

        findViewById<Button>(R.id.btnAcceptDetail).setOnClickListener {
            finish()
        }
    }
}