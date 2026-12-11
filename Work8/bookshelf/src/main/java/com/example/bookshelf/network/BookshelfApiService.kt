package com.example.bookshelf.network
import com.example.bookshelf.model.BookSearchResponse
import com.example.bookshelf.model.BookVolume
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
interface BookshelfApiService {
    @GET("volumes")
    suspend fun searchBooks(@Query("q") query: String, @Query("maxResults") limit: Int = 10,
                            @Query("key") key: String? = null): BookSearchResponse
    @GET("volumes/{id}")
    suspend fun getVolume(@Path("id") id: String, @Query("key") key: String? = null): BookVolume
}
