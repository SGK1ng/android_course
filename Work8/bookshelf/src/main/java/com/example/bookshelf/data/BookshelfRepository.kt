package com.example.bookshelf.data
import com.example.bookshelf.model.Book
import com.example.bookshelf.network.BookshelfApiService
interface BookshelfRepository {
    suspend fun getBooks(): List<Book>
}
class NetworkBookshelfRepository(private val api: BookshelfApiService, private val apiKey: String? = null) : BookshelfRepository {
    override suspend fun getBooks(): List<Book> {
        // Сначала ищем книги, затем получаем сведения и обложку каждой книги.
        val ids = api.searchBooks("jazz history", key = apiKey).items.orEmpty().distinctBy { it.id }
        return ids.map { item ->
            val volume = api.getVolume(item.id, apiKey)
            val info = volume.volumeInfo
            val url = info?.imageLinks?.thumbnail ?: info?.imageLinks?.smallThumbnail
            Book(volume.id, info?.title.orEmpty(), url?.replaceFirst("http://", "https://"))
        }
    }
}
