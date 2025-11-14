package com.example.dogviewer.ui

data class DogUiState(
    val images: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
