package com.example.ejercicio1fotos

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class PhotoDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "memories.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE photos (
                _id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                description TEXT NOT NULL,
                image_path TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // For future upgrade option, is necesarry have this functions 'cause of implement
    }

    fun savePhoto(name: String, description: String, imagePath: String): Long {
        val values = ContentValues().apply {
            put("name", name)
            put("description", description)
            put("image_path", imagePath)
        }

        return writableDatabase.insert("photos", null, values)
    }

    fun getAllPhotos(): List<PhotoRecord> {
        val photos = mutableListOf<PhotoRecord>()

        readableDatabase.rawQuery(
            "SELECT _id, name, description, image_path FROM photos ORDER BY _id DESC",
            null
        ).use { cursor ->
            while (cursor.moveToNext()) {
                photos.add(
                    PhotoRecord(
                        id = cursor.getLong(0),
                        name = cursor.getString(1),
                        description = cursor.getString(2),
                        imagePath = cursor.getString(3)
                    )
                )
            }
        }

        return photos
    }

    fun getPhoto(id: Long): PhotoRecord? {
        readableDatabase.rawQuery(
            "SELECT _id, name, description, image_path FROM photos WHERE _id = ?",
            arrayOf(id.toString())
        ).use { cursor ->
            if (cursor.moveToFirst()) {
                return PhotoRecord(
                    id = cursor.getLong(0),
                    name = cursor.getString(1),
                    description = cursor.getString(2),
                    imagePath = cursor.getString(3)
                )
            }
        }

        return null
    }

    data class PhotoRecord(
        val id: Long,
        val name: String,
        val description: String,
        val imagePath: String
    )

}