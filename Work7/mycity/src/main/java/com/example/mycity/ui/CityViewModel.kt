package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.SavedStateHandle
import com.example.mycity.data.LocalPlacesDataProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CityUiState(val categoryId: String? = null, val placeId: String? = null)

class CityViewModel(private val savedStateHandle: SavedStateHandle = SavedStateHandle()) : ViewModel() {
    // Восстанавливаем выбранную категорию и место из сохранённого состояния.
    private val _uiState = MutableStateFlow(CityUiState(savedStateHandle["category"], savedStateHandle["place"]))
    val uiState = _uiState.asStateFlow()

    // При смене категории по умолчанию выбираем первое место.
    fun selectCategory(id: String) {
        val first = LocalPlacesDataProvider.places.firstOrNull { it.categoryId == id }
        savedStateHandle["category"] = id
        savedStateHandle["place"] = first?.id
        _uiState.value = CityUiState(id, first?.id)
    }

    fun selectPlace(id: String) {
        if (LocalPlacesDataProvider.places.none { it.id == id && it.categoryId == _uiState.value.categoryId }) return
        savedStateHandle["place"] = id
        // Обновляем только выбранное место, остальные поля не меняются.
        _uiState.update { it.copy(placeId = id) }
    }
}
