package com.example.bookshelf.model

data class BookSearchResponse(val items: List<BookId>? = null)
data class BookId(val id: String)
data class BookVolume(val id: String, val volumeInfo: VolumeInfo? = null)
data class VolumeInfo(val title: String? = null, val imageLinks: ImageLinks? = null)
data class ImageLinks(val thumbnail: String? = null, val smallThumbnail: String? = null)
data class Book(val id: String, val title: String, val imgSrc: String?)
