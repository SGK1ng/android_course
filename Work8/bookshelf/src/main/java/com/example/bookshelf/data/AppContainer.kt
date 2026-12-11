package com.example.bookshelf.data
import com.example.bookshelf.network.BookshelfApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.bookshelf.BuildConfig
interface AppContainer {
    val repository: BookshelfRepository
}
class DefaultAppContainer : AppContainer {
    // Создаём Retrofit и репозиторий один раз, когда они понадобятся.
    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://www.googleapis.com/books/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    override val repository: BookshelfRepository by lazy {
        NetworkBookshelfRepository(retrofit.create(BookshelfApiService::class.java), BuildConfig.BOOKS_API_KEY.takeIf { it.isNotBlank() })
    }
}
