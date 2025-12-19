package com.example.notesfileapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notesfileapp.data.StorageHelper

@Composable
fun NotesScreen(storage: StorageHelper) {

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var output by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Notes File App", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Judul Catatan") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("Isi Catatan") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { storage.writeInternal(title, content) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save to Internal")
        }

        Button(
            onClick = { output = storage.readInternal(title) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Read from Internal")
        }

        Button(
            onClick = { storage.writeExternal(title, content) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save to External")
        }

        Button(
            onClick = { output = storage.readExternal(title) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Read from External")
        }

        if (output.isNotEmpty()) {
            Text(
                text = "Hasil:\n$output",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
