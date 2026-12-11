package com.example.flightsearch

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.flightsearch.data.FlightDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FlightDaoTest {
    private lateinit var db: FlightDatabase
    @Before fun setup() {
        db = Room.inMemoryDatabaseBuilder(InstrumentationRegistry.getInstrumentation().targetContext, FlightDatabase::class.java).build()
    }
    @After fun close() { db.close() }
    @Test fun favoriteToggle() = runBlocking {
        val dao = db.flightDao()
        dao.toggle("HEL", "ARN")
        assertEquals(1, dao.favorites().first().size)
        dao.toggle("HEL", "ARN")
        assertTrue(dao.favorites().first().isEmpty())
    }
}
