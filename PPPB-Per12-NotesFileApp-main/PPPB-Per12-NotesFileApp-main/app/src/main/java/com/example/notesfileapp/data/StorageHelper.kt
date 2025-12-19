package com.example.notesfileapp.data

import android.content.Context
import java.io.File

class StorageHelper(private val context: Context) {

    fun writeInternal(name: String, content: String) {
        context.openFileOutput("$name.txt", Context.MODE_PRIVATE)
            .use { it.write(content.toByteArray()) }
    }

    fun readInternal(name: String): String =
        try {
            context.openFileInput("$name.txt").bufferedReader().readText()
        } catch (e: Exception) {
            "Internal file tidak ditemukan"
        }

    fun writeExternal(name: String, content: String) {
        val dir = context.getExternalFilesDir(null)
        File(dir, "$name.txt").writeText(content)
    }

    fun readExternal(name: String): String {
        val dir = context.getExternalFilesDir(null)
        val file = File(dir, "$name.txt")
        return if (file.exists()) file.readText()
        else "External file tidak ditemukan"
    }
}
