package com.example.marsphotos.data
import com.example.marsphotos.model.MarsPhoto
import com.example.marsphotos.network.MarsPhotosApiService
interface MarsPhotosRepository {
    suspend fun getPhotos(): List<MarsPhoto>
}
class NetworkMarsPhotosRepository(private val api: MarsPhotosApiService) : MarsPhotosRepository {
    override suspend fun getPhotos(): List<MarsPhoto> = api.getPhotos()
}
