package hr.maks.mobilne.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Book(
    val id: String,
    val title: String,
    val authors: List<String>?,
    val description: String?,
    val imageUrl: String?,
    val publishedDate: String?,
    val categories: List<String>?,
    val averageRating: Double?,
    val ratingsCount: Int?,
    val pageCount: Int?,
    val language: String?,
    val previewLink: String?,
    val infoLink: String?,
    val isFavorite: Boolean = false
) : Parcelable

// API Response modeli
data class BooksResponse(
    val items: List<BookItem>?,
    val totalItems: Int
)

data class BookItem(
    val id: String,
    val volumeInfo: VolumeInfo
)

data class VolumeInfo(
    val title: String?,
    val authors: List<String>?,
    val description: String?,
    val imageLinks: ImageLinks?,
    val publishedDate: String?,
    val categories: List<String>?,
    val averageRating: Double?,
    val ratingsCount: Int?,
    val pageCount: Int?,
    val language: String?,
    val previewLink: String?,
    val infoLink: String?
)

data class ImageLinks(
    val thumbnail: String?,
    val small: String?,
    val medium: String?,
    val large: String?
)

// Extension za konverziju API modela u domain model
fun BookItem.toBook(): Book {
    return Book(
        id = id,
        title = volumeInfo.title ?: "Unknown Title",
        authors = volumeInfo.authors,
        description = volumeInfo.description,
        imageUrl = volumeInfo.imageLinks?.thumbnail?.replace("http://", "https://"),
        publishedDate = volumeInfo.publishedDate,
        categories = volumeInfo.categories,
        averageRating = volumeInfo.averageRating,
        ratingsCount = volumeInfo.ratingsCount,
        pageCount = volumeInfo.pageCount,
        language = volumeInfo.language,
        previewLink = volumeInfo.previewLink,
        infoLink = volumeInfo.infoLink
    )
}