package com.example.bookshelf
import com.example.bookshelf.data.NetworkBookshelfRepository
import com.example.bookshelf.model.*
import com.example.bookshelf.network.BookshelfApiService
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
class RepositoryTest {
    @Test fun repositoryReturnsData() = runTest {
        val requestedIds = mutableListOf<String>()
        val fake = object : BookshelfApiService {
            override suspend fun searchBooks(query: String, limit: Int, key: String?) = BookSearchResponse(listOf(BookId("1")))
        override suspend fun getVolume(id: String, key: String?): BookVolume {
            requestedIds.add(id)
            return BookVolume(id, VolumeInfo("Jazz", ImageLinks("http://example.org/cover.png")))
        }
        }
        val repository = NetworkBookshelfRepository(fake)
        val result = repository.getBooks()
        assertEquals(listOf("1"), requestedIds)
        assertEquals(listOf(Book("1", "Jazz", "https://example.org/cover.png")), result)
    }
}
