package com.example.aitranslatorbd

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class TranslatorViewModel : ViewModel() {
    var translatedText by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun translate(text: String, targetLanguage: String) {
        isLoading = true
        viewModelScope.launch {
            try {
                val prompt = "translate '$text' to $targetLanguage"
                translatedText = RetrofitInstance.api.translate(prompt)
            } catch (e: Exception) {
                translatedText = "Error: ${e.message}"
            } finally {
                isLoading = false
            }
        }
    }
}