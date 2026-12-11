package com.example.amphibians.ui.screens
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.amphibians.AmphibiansApplication
import com.example.amphibians.data.AmphibiansRepository
import com.example.amphibians.model.Amphibian
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
sealed interface AmphibiansUiState {
    data object Loading : AmphibiansUiState
    data class Success(val items: List<Amphibian>) : AmphibiansUiState
    data object Error : AmphibiansUiState
}
class AmphibiansViewModel(private val repository: AmphibiansRepository) : ViewModel() {
    // Изменение состояния автоматически обновляет экран.
    var uiState: AmphibiansUiState by mutableStateOf(AmphibiansUiState.Loading)
        private set
    init { getAmphibians() }
    fun getAmphibians() {
        viewModelScope.launch {
            uiState = AmphibiansUiState.Loading
            uiState = try {
                AmphibiansUiState.Success(repository.getAmphibians())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                AmphibiansUiState.Error
            }
        }
    }
    companion object {
        val Factory = viewModelFactory {
            initializer {
                val application = this[APPLICATION_KEY] as AmphibiansApplication
                AmphibiansViewModel(application.container.repository)
            }
        }
    }
}
