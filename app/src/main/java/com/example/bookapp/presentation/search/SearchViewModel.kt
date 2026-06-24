package com.example.bookapp.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookapp.domain.model.Book
import com.example.bookapp.domain.usecase.AddToLibraryUseCase
import com.example.bookapp.domain.usecase.SearchBooksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class SearchUiState {
    object Idle : SearchUiState()
    object Loading : SearchUiState()
    data class Success(
        val books: List<Book>
    ) : SearchUiState()
    data class Error(
        val message: String
    ) : SearchUiState()
}

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchBooksUseCase: SearchBooksUseCase,
    private val addToLibraryUseCase: AddToLibraryUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow<SearchUiState>(SearchUiState.Idle)
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    fun searchBooks(query: String) {
        if (query.isBlank()) {
            _uiState.value = SearchUiState.Idle
            return
        }
        viewModelScope.launch {
            _uiState.value = SearchUiState.Loading
            searchBooksUseCase(query)
                .onSuccess { books ->
                    _uiState.value = if (books.isEmpty()) {
                        SearchUiState.Error("No books found")
                    } else {
                        SearchUiState.Success(books)
                    }
                }
                .onFailure { error ->
                    _uiState.value = SearchUiState.Error(
                        error.message ?: "Unknown error"
                    )
                }
        }
    }
    fun addToLibrary(book: Book) {
        viewModelScope.launch {
            addToLibraryUseCase(book)
        }
    }
}