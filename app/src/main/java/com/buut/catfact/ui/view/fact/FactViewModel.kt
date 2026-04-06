package com.buut.catfact.ui.view.fact

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.buut.catfact.domain.repository.FactRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FactViewModel @Inject constructor(private val repository: FactRepository) : ViewModel() {

    private val _state = MutableStateFlow<FactUiState>(FactUiState.Loading)
    val state = _state.asStateFlow()

    init {
        getFact()
    }

    private fun getFact() {
        viewModelScope.launch {
            repository.getFact()
                .onSuccess { fact ->
                    val uiModel = FactUiModel(fact.fact, fact.length)
                    _state.value = FactUiState.Success(uiModel)
                }
                .onFailure { exception ->
                    _state.value = FactUiState.Error(exception.message ?: "Unknown error")
                }
        }
    }
}