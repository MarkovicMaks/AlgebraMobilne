package hr.maks.mobilne.data.repository

import hr.maks.mobilne.data.api.BooksApi
import hr.maks.mobilne.data.api.NetworkModule
import hr.maks.mobilne.domain.model.Book
import hr.maks.mobilne.domain.model.toBook

sealed class Result<out T> {
    data class Success<out T>(val data: T) : Result<T>()
    data class Error(val exception: Throwable) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

class BooksRepo{
    private val api: BooksApi = NetworkModule.booksApi

    suspend fun searchBooks(query: String): Result<List<Book>> {
        return try {
            val response = api.searchBooks(query)
            if (response.isSuccessful) {
                val books = response.body()?.items?.map { it.toBook() } ?: emptyList()
                Result.Success(books)
            } else {
                Result.Error(Exception("API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun getBooksByCategory(category: String): Result<List<Book>> {
        return try {
            val response = api.getBooksByCategory(category)
            if (response.isSuccessful) {
                val books = response.body()?.items?.map { it.toBook() } ?: emptyList()
                Result.Success(books)
            } else {
                Result.Error(Exception("API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun getPopularBooks(): Result<List<Book>> {
        return searchBooks("bestseller")
    }

    // Za sada mock data za favorite
    private val _favoriteBooks = mutableListOf<Book>()

    fun getFavoriteBooks(): List<Book> {
        return _favoriteBooks.toList()
    }

    fun addToFavorites(book: Book) {
        if (!_favoriteBooks.any { it.id == book.id }) {
            _favoriteBooks.add(book.copy(isFavorite = true))
        }
    }

    fun removeFromFavorites(bookId: String) {
        _favoriteBooks.removeAll { it.id == bookId }
    }

    fun isFavorite(bookId: String): Boolean {
        return _favoriteBooks.any { it.id == bookId }
    }
}