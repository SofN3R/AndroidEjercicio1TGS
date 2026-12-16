package com.example.ejercicio1fotos

import android.Manifest
import android.content.pm.PackageManager
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.core.SessionConfig
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import java.io.File

class CameraActivity : AppCompatActivity() {

    private lateinit var previewView: PreviewView
    private var imageCapture: ImageCapture? = null

    private val pedirPermisoCamara =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { concedido ->
            if (concedido) {
                iniciarVistaPrevia()
            } else {
                Toast.makeText(this, "Se necesita permiso para usar la cámara", Toast.LENGTH_LONG).show()
                finish()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_camera)

        previewView = findViewById(R.id.previewView)

        findViewById<Button>(R.id.btnCancelPhoto).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnAcceptPhoto).setOnClickListener {
            tomarFoto()
        }

        val permisoConcedido = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED

        if (permisoConcedido) {
            iniciarVistaPrevia()
        } else {
            pedirPermisoCamara.launch(Manifest.permission.CAMERA)
        }
    }

    private fun iniciarVistaPrevia() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)

        cameraProviderFuture.addListener({
            try {
                val cameraProvider = cameraProviderFuture.get()
                val vistaPrevia = Preview.Builder().build()
                val captura = ImageCapture.Builder().build()

                vistaPrevia.setSurfaceProvider(previewView.surfaceProvider)
                imageCapture = captura

                val configuracion = SessionConfig(
                    useCases = listOf(vistaPrevia, captura)
                )

                cameraProvider.bindToLifecycle(
                    this,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    configuracion
                )
            } catch (error: Exception) {
                Toast.makeText(this, "No se pudo iniciar la cámara", Toast.LENGTH_LONG).show()
            }
        }, ContextCompat.getMainExecutor(this))
    }

    private fun tomarFoto() {
        val captura = imageCapture ?: return

        val archivo = File(
            cacheDir,
            "foto_${System.currentTimeMillis()}.jpg"
        )

        val opciones = ImageCapture.OutputFileOptions.Builder(archivo).build()

        captura.takePicture(
            opciones,
            ContextCompat.getMainExecutor(this),
            object : ImageCapture.OnImageSavedCallback {
                override fun onImageSaved(
                    resultado: ImageCapture.OutputFileResults
                ) {
                    val intent = Intent(
                        this@CameraActivity,
                        PhotoPreviewActivity::class.java
                    ).putExtra("photo_path", archivo.absolutePath)

                    startActivity(intent)
                    finish()
                }

                override fun onError(error: ImageCaptureException) {
                    Toast.makeText(
                        this@CameraActivity,
                        "No se pudo tomar la foto",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        )
    }
}