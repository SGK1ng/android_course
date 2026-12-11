package com.example.flightsearch.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.io.IOException
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.flightPreferences by preferencesDataStore(name = "flight_preferences")

class FlightRepository(context: Context, private val dao: FlightDao) {
    private val store = context.applicationContext.flightPreferences
    private val queryKey = stringPreferencesKey("search_query")
    private val airportKey = stringPreferencesKey("departure_code")

    val savedSearch = store.data.catch {
        if (it is IOException) emit(emptyPreferences()) else throw it
    }.map { (it[queryKey] ?: "") to (it[airportKey] ?: "") }

    // Сохраняем текст и выбранный аэропорт одной транзакцией DataStore.
    suspend fun saveSearch(text: String, code: String) {
        store.edit { it[queryKey] = text; it[airportKey] = code }
    }

    fun search(text: String) = dao.search(text)
    suspend fun airport(code: String) = dao.airport(code)
    fun destinations(code: String) = dao.destinations(code)
    val favorites = dao.favorites()
    suspend fun toggle(departure: String, destination: String) = dao.toggle(departure, destination)
}
