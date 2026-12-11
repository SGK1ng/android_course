package com.example.flightsearch.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.flightsearch.R
import com.example.flightsearch.data.Airport

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlightScreen(state: FlightUiState, onText: (String) -> Unit, onAirport: (Airport) -> Unit, onFavorite: (String, String) -> Unit) {
    val padding = dimensionResource(R.dimen.padding_medium)
    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) }) { inner ->
        Column(Modifier.fillMaxSize().padding(inner).padding(horizontal = padding)) {
            OutlinedTextField(
                value = state.text, onValueChange = onText, enabled = state.ready,
                label = { Text(stringResource(R.string.search)) }, singleLine = true,
                trailingIcon = { if (state.text.isNotEmpty()) IconButton(onClick = { onText("") }) { Icon(Icons.Filled.Clear, stringResource(R.string.clear)) } },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(padding))
            // Пустой запрос показывает избранное, выбранный аэропорт — маршруты.
            when {
                !state.ready -> Text(stringResource(R.string.loading))
                state.text.isBlank() -> {
                    Text(stringResource(R.string.favorites), style = MaterialTheme.typography.titleLarge)
                    if (state.favorites.isEmpty()) Text(stringResource(R.string.empty_favorites))
                    LazyColumn { items(state.favorites, key = { it.id }) { favorite ->
                        FlightCard(favorite.departureCode, "", favorite.destinationCode, "", true) { onFavorite(favorite.departureCode, favorite.destinationCode) }
                    } }
                }
                state.selected != null -> {
                    val from = state.selected
                    Text(stringResource(R.string.results, from.iataCode), style = MaterialTheme.typography.titleLarge)
                    LazyColumn { items(state.destinations, key = { it.id }) { to ->
                        val saved = state.favorites.any { it.departureCode == from.iataCode && it.destinationCode == to.iataCode }
                        FlightCard(from.iataCode, from.name, to.iataCode, to.name, saved) { onFavorite(from.iataCode, to.iataCode) }
                    } }
                }
                else -> {
                    Text(stringResource(R.string.suggestions), style = MaterialTheme.typography.titleLarge)
                    if (state.suggestions.isEmpty()) Text(stringResource(R.string.no_results))
                    LazyColumn { items(state.suggestions, key = { it.id }) { airport ->
                        Row(Modifier.fillMaxWidth().clickable { onAirport(airport) }.padding(vertical = padding)) {
                            Text(airport.iataCode, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(end = padding))
                            Text(airport.name)
                        }
                        HorizontalDivider()
                    } }
                }
            }
        }
    }
}

@Composable
fun FlightCard(fromCode: String, fromName: String, toCode: String, toName: String, favorite: Boolean, onFavorite: () -> Unit) {
    val small = dimensionResource(R.dimen.padding_small)
    Card(Modifier.fillMaxWidth().padding(vertical = small)) {
        Row(Modifier.fillMaxWidth().padding(small), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(stringResource(R.string.depart), style = MaterialTheme.typography.labelSmall)
                Text("$fromCode $fromName", style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(small))
                Text(stringResource(R.string.arrive), style = MaterialTheme.typography.labelSmall)
                Text("$toCode $toName", style = MaterialTheme.typography.bodyLarge)
            }
            IconButton(onClick = onFavorite) {
                Icon(if (favorite) Icons.Filled.Star else Icons.Outlined.StarBorder,
                    stringResource(if (favorite) R.string.remove else R.string.save))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FlightPreview() {
    FlightTheme { FlightScreen(FlightUiState(text = "HEL", suggestions = listOf(Airport(1, "HEL", "Helsinki Airport", 0)), ready = true), {}, {}, { _, _ -> }) }
}
