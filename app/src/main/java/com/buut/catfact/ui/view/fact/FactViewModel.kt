package com.buut.catfact.ui.view.fact

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.buut.catfact.domain.repository.FactRepository
import com.buut.catfact.ui.mapper.FactUiMapper.toUi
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

    internal fun getFact() {
        viewModelScope.launch {
            try {
                val result = repository.getFact()
                _state.value = FactUiState.Success(result.toUi())
            } catch (e: Exception) {
                _state.value = FactUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}