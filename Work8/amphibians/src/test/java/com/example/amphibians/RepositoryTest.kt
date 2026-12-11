package com.example.amphibians
import com.example.amphibians.data.NetworkAmphibiansRepository
import com.example.amphibians.model.*
import com.example.amphibians.network.AmphibiansApiService
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
class RepositoryTest {
    @Test fun repositoryReturnsData() = runTest {
        val expected = listOf(Amphibian("Frog", "Frog", "Test", "https://example.org/frog.jpg"))
        val fake = object : AmphibiansApiService {
            override suspend fun getAmphibians(): List<Amphibian> = expected
        }
        val repository = NetworkAmphibiansRepository(fake)
        assertEquals(expected, repository.getAmphibians())
    }
}
