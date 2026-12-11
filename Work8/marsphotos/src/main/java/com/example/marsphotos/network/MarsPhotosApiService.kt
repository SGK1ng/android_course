package com.example.marsphotos.network
import com.example.marsphotos.model.MarsPhoto
import retrofit2.http.GET
interface MarsPhotosApiService {
    @GET("photos")
    suspend fun getPhotos(): List<MarsPhoto>
}
