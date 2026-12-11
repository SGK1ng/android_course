package com.example.flightsearch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.flightsearch.data.FlightDatabase
import com.example.flightsearch.data.FlightRepository
import com.example.flightsearch.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val hasDatabase = assets.list("database")?.contains("flight_search.db") == true
        val factory = viewModelFactory {
            initializer { FlightViewModel(FlightRepository(applicationContext, FlightDatabase.get(applicationContext).flightDao())) }
        }
        setContent {
            FlightTheme {
                if (hasDatabase) {
                    val model: FlightViewModel = viewModel(factory = factory)
                    val state by model.uiState.collectAsStateWithLifecycle()
                    FlightScreen(state, model::changeText, model::select, model::toggle)
                } else {
                    Scaffold(Modifier.fillMaxSize()) { inner -> Text(stringResource(R.string.missing_db), Modifier.padding(inner)) }
                }
            }
        }
    }
}
