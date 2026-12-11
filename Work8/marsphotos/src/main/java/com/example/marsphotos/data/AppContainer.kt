package com.example.marsphotos.data
import com.example.marsphotos.network.MarsPhotosApiService
import retrofit2.Retrofit
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.converter.kotlinx.serialization.asConverterFactory
interface AppContainer {
    val repository: MarsPhotosRepository
}
class DefaultAppContainer : AppContainer {
    // Создаём Retrofit и репозиторий один раз, когда они понадобятся.
    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://android-kotlin-fun-mars-server.appspot.com/")
            .addConverterFactory(Json { ignoreUnknownKeys = true }.asConverterFactory("application/json".toMediaType()))
            .build()
    }
    override val repository: MarsPhotosRepository by lazy {
        NetworkMarsPhotosRepository(retrofit.create(MarsPhotosApiService::class.java))
    }
}
