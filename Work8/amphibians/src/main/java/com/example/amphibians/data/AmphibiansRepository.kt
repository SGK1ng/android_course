package com.example.amphibians.data
import com.example.amphibians.model.Amphibian
import com.example.amphibians.network.AmphibiansApiService
interface AmphibiansRepository {
    suspend fun getAmphibians(): List<Amphibian>
}
class NetworkAmphibiansRepository(private val api: AmphibiansApiService) : AmphibiansRepository {
    override suspend fun getAmphibians(): List<Amphibian> = api.getAmphibians()
}
