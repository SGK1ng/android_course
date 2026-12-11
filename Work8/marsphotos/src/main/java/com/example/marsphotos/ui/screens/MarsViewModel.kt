package com.example.marsphotos.ui.screens
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.marsphotos.MarsPhotosApplication
import com.example.marsphotos.data.MarsPhotosRepository
import com.example.marsphotos.model.MarsPhoto
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
sealed interface MarsUiState {
    data object Loading : MarsUiState
    data class Success(val items: List<MarsPhoto>) : MarsUiState
    data object Error : MarsUiState
}
class MarsViewModel(private val repository: MarsPhotosRepository) : ViewModel() {
    // Изменение состояния автоматически обновляет экран.
    var uiState: MarsUiState by mutableStateOf(MarsUiState.Loading)
        private set
    init { getMarsPhotos() }
    fun getMarsPhotos() {
        viewModelScope.launch {
            uiState = MarsUiState.Loading
            uiState = try {
                MarsUiState.Success(repository.getPhotos())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                MarsUiState.Error
            }
        }
    }
    companion object {
        val Factory = viewModelFactory {
            initializer {
                val application = this[APPLICATION_KEY] as MarsPhotosApplication
                MarsViewModel(application.container.repository)
            }
        }
    }
}
