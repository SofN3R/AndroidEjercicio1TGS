package com.example.ejercicio1fotos

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<android.widget.Button>(R.id.btnTakePhoto).setOnClickListener {
            Toast.makeText(this, "Aquí abriremos la cámara", Toast.LENGTH_SHORT).show()
        }

        findViewById<android.widget.Button>(R.id.btnOpenGallery).setOnClickListener {
            Toast.makeText(this, "Aquí mostraremos tus fotos", Toast.LENGTH_SHORT).show()
        }
    }
}