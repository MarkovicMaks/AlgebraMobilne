package hr.maks.mobilne.data.api

import hr.maks.mobilne.domain.model.BooksResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BooksApi {

    @GET("volumes")
    suspend fun searchBooks(
        @Query("q") query: String,
        @Query("startIndex") startIndex: Int = 0,
        @Query("maxResults") maxResults: Int = 20,
        @Query("printType") printType: String = "books",
        @Query("orderBy") orderBy: String = "relevance"
    ): Response<BooksResponse>

    @GET("volumes/{id}")
    suspend fun getBookById(
        @Path("id") bookId: String
    ): Response<BooksResponse>

    @GET("volumes")
    suspend fun getBooksByCategory(
        @Query("q") category: String,
        @Query("startIndex") startIndex: Int = 0,
        @Query("maxResults") maxResults: Int = 20
    ): Response<BooksResponse>

    companion object {
        const val BASE_URL = "https://www.googleapis.com/books/v1/"

        // Popularne kategorije za pretraživanje
        const val CATEGORY_FICTION = "subject:fiction"
        const val CATEGORY_SCIENCE = "subject:science"
        const val CATEGORY_HISTORY = "subject:history"
        const val CATEGORY_BIOGRAPHY = "subject:biography"
        const val CATEGORY_TECHNOLOGY = "subject:technology"
        const val CATEGORY_COOKING = "subject:cooking"
        const val CATEGORY_TRAVEL = "subject:travel"
        const val CATEGORY_HEALTH = "subject:health"
    }
}