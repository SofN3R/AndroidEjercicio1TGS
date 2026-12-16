package com.example.ejercicio1fotos

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class PhotoListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_photo_list)

        val database = PhotoDatabaseHelper(this)
        val photos = database.getAllPhotos()

        val listView = findViewById<ListView>(R.id.photosList)
        val emptyMessage = findViewById<View>(R.id.emptyPhotos)

        listView.emptyView = emptyMessage

        listView.adapter = ArrayAdapter(
            this,
            R.layout.item_photo,
            R.id.photoItemName,
            photos.map { it.name }
        )

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, PhotoDetailActivity::class.java)
            intent.putExtra("photo_id", photos[position].id)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnClosePhotoList).setOnClickListener {
            finish()
        }
    }
}