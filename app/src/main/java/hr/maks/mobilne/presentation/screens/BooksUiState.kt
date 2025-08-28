package hr.maks.mobilne.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import hr.maks.mobilne.data.api.BooksApi
import hr.maks.mobilne.data.repository.BooksRepo
import hr.maks.mobilne.data.repository.Result
import hr.maks.mobilne.domain.model.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class BooksUiState(
    val books: List<Book> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val selectedCategory: String = "All"
)

class BooksViewModel : ViewModel() {
    private val repository = BooksRepo()

    private val _uiState = MutableStateFlow(BooksUiState())
    val uiState: StateFlow<BooksUiState> = _uiState.asStateFlow()

    init {
        loadPopularBooks()
    }

    fun searchBooks(query: String) {
        if (query.isBlank()) {
            loadPopularBooks()
            return
        }

        _uiState.value = _uiState.value.copy(
            isLoading = true,
            error = null,
            searchQuery = query
        )

        viewModelScope.launch {
            when (val result = repository.searchBooks(query)) {
                is Result.Success -> {
                    _uiState.value = _uiState.value.copy(
                        books = result.data,
                        isLoading = false
                    )
                }
                is Result.Error -> {
                    _uiState.value = _uiState.value.copy(
                        books = emptyList(),
                        isLoading = false,
                        error = result.exception.message ?: "Unknown error occurred"
                    )
                }
                is Result.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true)
                }
            }
        }
    }

    fun loadBooksByCategory(category: String) {
        _uiState.value = _uiState.value.copy(
            isLoading = true,
            error = null,
            selectedCategory = category
        )

        val query = when (category) {
            "Fiction" -> BooksApi.CATEGORY_FICTION
            "Science" -> BooksApi.CATEGORY_SCIENCE
            "History" -> BooksApi.CATEGORY_HISTORY
            "Biography" -> BooksApi.CATEGORY_BIOGRAPHY
            "Technology" -> BooksApi.CATEGORY_TECHNOLOGY
            "Cooking" -> BooksApi.CATEGORY_COOKING
            else -> "popular books"
        }

        viewModelScope.launch {
            when (val result = repository.getBooksByCategory(query)) {
                is Result.Success -> {
                    _uiState.value = _uiState.value.copy(
                        books = result.data,
                        isLoading = false
                    )
                }
                is Result.Error -> {
                    _uiState.value = _uiState.value.copy(
                        books = emptyList(),
                        isLoading = false,
                        error = result.exception.message ?: "Unknown error occurred"
                    )
                }
                is Result.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true)
                }
            }
        }
    }

    private fun loadPopularBooks() {
        _uiState.value = _uiState.value.copy(isLoading = true, error = null)

        viewModelScope.launch {
            when (val result = repository.getPopularBooks()) {
                is Result.Success -> {
                    _uiState.value = _uiState.value.copy(
                        books = result.data,
                        isLoading = false
                    )
                }
                is Result.Error -> {
                    _uiState.value = _uiState.value.copy(
                        books = emptyList(),
                        isLoading = false,
                        error = result.exception.message ?: "Failed to load books"
                    )
                }
                is Result.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true)
                }
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun addToFavorites(book: Book) {
        repository.addToFavorites(book)
    }

    fun removeFromFavorites(bookId: String) {
        repository.removeFromFavorites(bookId)
    }

    fun isFavorite(bookId: String): Boolean {
        return repository.isFavorite(bookId)
    }
}