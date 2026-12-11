package com.example.marsphotos

import com.example.marsphotos.data.MarsPhotosRepository
import com.example.marsphotos.model.MarsPhoto
import com.example.marsphotos.ui.screens.MarsUiState
import com.example.marsphotos.ui.screens.MarsViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class MarsViewModelTest {
    @Test fun successUpdatesState() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val photos = listOf(MarsPhoto("1", "https://example.org/mars.jpg"))
            val repository = object : MarsPhotosRepository {
                override suspend fun getPhotos() = photos
            }
            val model = MarsViewModel(repository)
            assertEquals(MarsUiState.Loading, model.uiState)
            advanceUntilIdle()
            assertEquals(MarsUiState.Success(photos), model.uiState)
        } finally {
            Dispatchers.resetMain()
        }
    }
    @Test fun failureUpdatesState() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        try {
            val repository = object : MarsPhotosRepository {
                override suspend fun getPhotos(): List<MarsPhoto> = throw IOException("Test")
            }
            val model = MarsViewModel(repository)
            advanceUntilIdle()
            assertEquals(MarsUiState.Error, model.uiState)
        } finally {
            Dispatchers.resetMain()
        }
    }
}
