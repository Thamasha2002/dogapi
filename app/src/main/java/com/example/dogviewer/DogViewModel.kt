package com.example.dogviewer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogviewer.network.RetrofitClient
import com.example.dogviewer.ui.DogUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DogViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DogUiState(isLoading = false))
    val uiState: StateFlow<DogUiState> = _uiState

    init {
        fetchDogImages()
    }

    private fun fetchDogImages() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            try {
                val response = RetrofitClient.apiService.getRandomDogImages()
                if (response.status == "success") {
                    _uiState.value = DogUiState(images = response.message, isLoading = false)
                } else {
                    _uiState.value = DogUiState(
                        images = emptyList(),
                        isLoading = false,
                        errorMessage = "API returned status: ${response.status}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = DogUiState(
                    images = emptyList(),
                    isLoading = false,
                    errorMessage = e.localizedMessage ?: "Unknown error"
                )
            }
        }
    }

    // Optional: function to retry
    fun retry() {
        fetchDogImages()
    }
}
