package com.buut.catfact.ui.view.fact

sealed class FactUiState {
    object Loading : FactUiState()
    data class Success(val fact: FactUiModel) : FactUiState()
    data class Error(val message: String) : FactUiState()
}