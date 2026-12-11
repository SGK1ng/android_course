package com.example.flightsearch.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flightsearch.data.Airport
import com.example.flightsearch.data.Favorite
import com.example.flightsearch.data.FlightRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class FlightUiState(
    val text: String = "",
    val selected: Airport? = null,
    val suggestions: List<Airport> = emptyList(),
    val destinations: List<Airport> = emptyList(),
    val favorites: List<Favorite> = emptyList(),
    val ready: Boolean = false
)

private data class Search(val text: String = "", val selected: Airport? = null, val ready: Boolean = false)

@OptIn(ExperimentalCoroutinesApi::class)
class FlightViewModel(private val repository: FlightRepository) : ViewModel() {
    private val search = MutableStateFlow(Search())
    private val writes = Channel<Search>(Channel.CONFLATED)

    // При изменении запроса отменяем прежний поиск.
    val uiState = combine(search.flatMapLatest { s ->
        when {
            !s.ready || s.text.isBlank() -> flowOf(FlightUiState(text = s.text, ready = s.ready))
            s.selected != null -> repository.destinations(s.selected.iataCode).map {
                FlightUiState(text = s.text, selected = s.selected, destinations = it, ready = true)
            }.onStart { emit(FlightUiState(text = s.text, selected = s.selected, ready = true)) }
            else -> repository.search(s.text.trim()).map {
                FlightUiState(text = s.text, suggestions = it, ready = true)
            }.onStart { emit(FlightUiState(text = s.text, ready = true)) }
        }
    }, repository.favorites) { state, favorites -> state.copy(favorites = favorites) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), FlightUiState())

    init {
        viewModelScope.launch {
            val (text, code) = repository.savedSearch.first()
            val selected = if (code.isBlank()) null else repository.airport(code)
            search.value = Search(text, selected, true)
            for (value in writes) repository.saveSearch(value.text, value.selected?.iataCode.orEmpty())
        }
    }

    fun changeText(text: String) = setSearch(Search(text = text, ready = true))
    fun select(airport: Airport) = setSearch(Search(airport.iataCode, airport, true))

    private fun setSearch(value: Search) {
        search.value = value
        writes.trySend(value)
    }

    fun toggle(departure: String, destination: String) {
        viewModelScope.launch { repository.toggle(departure, destination) }
    }
}
