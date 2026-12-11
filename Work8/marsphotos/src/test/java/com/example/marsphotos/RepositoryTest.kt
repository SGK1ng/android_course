package com.example.marsphotos
import com.example.marsphotos.data.NetworkMarsPhotosRepository
import com.example.marsphotos.model.*
import com.example.marsphotos.network.MarsPhotosApiService
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
class RepositoryTest {
    @Test fun repositoryReturnsData() = runTest {
        val expected = listOf(MarsPhoto("1", "https://example.org/mars.jpg"))
        val fake = object : MarsPhotosApiService {
            override suspend fun getPhotos(): List<MarsPhoto> = expected
        }
        val repository = NetworkMarsPhotosRepository(fake)
        assertEquals(expected, repository.getPhotos())
    }
}
