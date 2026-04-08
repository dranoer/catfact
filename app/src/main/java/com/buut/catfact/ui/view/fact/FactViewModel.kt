package com.buut.catfact.ui.view.fact

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.buut.catfact.domain.repository.FactRepository
import com.buut.catfact.ui.mapper.FactUiMapper.toDomain
import com.buut.catfact.ui.mapper.FactUiMapper.toUi
import com.buut.catfact.ui.model.FactUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FactViewModel @Inject constructor(private val repository: FactRepository) : ViewModel() {

    private val _state = MutableStateFlow<FactUiState>(FactUiState.Loading)
    val state = _state.asStateFlow()

    private val _favs = MutableStateFlow<List<FactUiModel>>(emptyList())
    val favs = _favs.asStateFlow()

    init {
        getFact()
        getFavs()
    }

    internal fun getFact() {
        viewModelScope.launch {
            _state.value = FactUiState.Loading
            try {
                val result = repository.getFact()
                _state.value = FactUiState.Success(result.toUi())
            } catch (e: Exception) {
                _state.value = FactUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    internal fun saveFav() {
        val current = (_state.value as? FactUiState.Success)?.fact ?: return
        if (current.isFav == true) return

        viewModelScope.launch {
            repository.saveFav(current.toDomain())
            _state.value = FactUiState.Success(current.copy(isFav = true))
            getFavs()
        }
    }

    internal fun getFavs() {
        viewModelScope.launch {
            val result = repository.getFavs()
            _favs.value = result.map { it.toUi() }
        }
    }
}