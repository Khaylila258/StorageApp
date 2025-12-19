package com.example.notesfileapp.ui

import androidx.lifecycle.ViewModel
import com.example.notesfileapp.data.StorageHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class NotesViewModel(private val storage: StorageHelper) : ViewModel() {

    private val _content = MutableStateFlow("")
    val content: StateFlow<String> = _content

    fun saveInternal(name: String, text: String) {
        storage.writeInternal(name, text)
    }

    fun loadInternal(name: String) {
        _content.value = storage.readInternal(name)
    }

    fun saveExternal(name: String, text: String) {
        storage.writeExternal(name, text)
    }

    fun loadExternal(name: String) {
        _content.value = storage.readExternal(name)
    }
}
