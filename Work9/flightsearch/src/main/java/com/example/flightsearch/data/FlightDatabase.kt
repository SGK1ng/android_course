package com.example.flightsearch.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "airport")
data class Airport(
    @PrimaryKey val id: Int,
    @ColumnInfo(name = "iata_code") val iataCode: String,
    val name: String,
    val passengers: Int
)

@Entity(tableName = "favorite")
data class Favorite(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "departure_code") val departureCode: String,
    @ColumnInfo(name = "destination_code") val destinationCode: String
)

@Dao
interface FlightDao {
    // Поиск выполняется в SQLite, а не в списке всех аэропортов в памяти.
    @Query("SELECT * FROM airport WHERE iata_code LIKE '%' || :text || '%' OR name LIKE '%' || :text || '%' ORDER BY passengers DESC")
    fun search(text: String): Flow<List<Airport>>

    @Query("SELECT * FROM airport WHERE iata_code = :code LIMIT 1")
    suspend fun airport(code: String): Airport?

    @Query("SELECT * FROM airport WHERE iata_code != :code ORDER BY passengers DESC")
    fun destinations(code: String): Flow<List<Airport>>

    @Query("SELECT * FROM favorite ORDER BY id DESC")
    fun favorites(): Flow<List<Favorite>>

    @Query("SELECT COUNT(*) FROM favorite WHERE departure_code = :departure AND destination_code = :destination")
    suspend fun countFavorite(departure: String, destination: String): Int

    @Insert
    suspend fun insert(favorite: Favorite)

    @Query("DELETE FROM favorite WHERE departure_code = :departure AND destination_code = :destination")
    suspend fun delete(departure: String, destination: String)

    @Transaction
    suspend fun toggle(departure: String, destination: String) {
        if (countFavorite(departure, destination) > 0) delete(departure, destination)
        else insert(Favorite(departureCode = departure, destinationCode = destination))
    }
}

// Room использует подготовленную базу из assets.
@Database(entities = [Airport::class, Favorite::class], version = 1, exportSchema = false)
abstract class FlightDatabase : RoomDatabase() {
    abstract fun flightDao(): FlightDao

    companion object {
        @Volatile private var instance: FlightDatabase? = null
        fun get(context: Context): FlightDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(context.applicationContext, FlightDatabase::class.java, "flight_search.db")
                .createFromAsset("database/flight_search.db")
                .build().also { instance = it }
        }
    }
}
