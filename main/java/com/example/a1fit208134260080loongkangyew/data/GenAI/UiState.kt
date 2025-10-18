package com.example.a1fit208134260080loongkangyew.data.GenAI

sealed interface UiState{
    object Initial: UiState
    object Loading: UiState
    data class Success(val outputText: String): UiState
    data class Error(val errorMessage: String): UiState
}