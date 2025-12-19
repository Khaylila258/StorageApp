package com.example.notesfileapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.notesfileapp.data.StorageHelper
import com.example.notesfileapp.ui.theme.NotesFileAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val storage = StorageHelper(this)

        setContent {
            NotesFileAppTheme {
                Surface {
                    NotesScreen(storage)
                }
            }
        }
    }
}
