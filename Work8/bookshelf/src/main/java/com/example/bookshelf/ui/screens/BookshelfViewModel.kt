package com.example.bookshelf.ui.screens
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.bookshelf.BookshelfApplication
import com.example.bookshelf.data.BookshelfRepository
import com.example.bookshelf.model.Book
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
sealed interface BookshelfUiState {
    data object Loading : BookshelfUiState
    data class Success(val items: List<Book>) : BookshelfUiState
    data object Error : BookshelfUiState
}
class BookshelfViewModel(private val repository: BookshelfRepository) : ViewModel() {
    // Изменение состояния автоматически обновляет экран.
    var uiState: BookshelfUiState by mutableStateOf(BookshelfUiState.Loading)
        private set
    init { getBooks() }
    fun getBooks() {
        viewModelScope.launch {
            uiState = BookshelfUiState.Loading
            uiState = try {
                BookshelfUiState.Success(repository.getBooks())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                BookshelfUiState.Error
            }
        }
    }
    companion object {
        val Factory = viewModelFactory {
            initializer {
                val application = this[APPLICATION_KEY] as BookshelfApplication
                BookshelfViewModel(application.container.repository)
            }
        }
    }
}
