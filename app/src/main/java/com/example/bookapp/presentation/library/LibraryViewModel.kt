package com.example.bookapp.presentation.library

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookapp.domain.model.Book
import com.example.bookapp.domain.model.ReadingStatus
import com.example.bookapp.domain.usecase.GetLibraryBooksUseCase
import com.example.bookapp.domain.usecase.UpdateReadingStatusUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LibraryViewModel @Inject constructor(
    private val getLibraryBooksUseCase: GetLibraryBooksUseCase,
    private val updateReadingStatusUseCase: UpdateReadingStatusUseCase
) : ViewModel() {

    private val _selectedStatus = MutableStateFlow<ReadingStatus?>(null)
    val selectedStatus: StateFlow<ReadingStatus?> = _selectedStatus.asStateFlow()

    val books: StateFlow<List<Book>> = selectedStatus
        .flatMapLatest { status ->
            getLibraryBooksUseCase(status)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    fun filterByStatus(status: ReadingStatus?) {
        _selectedStatus.value = status
    }

    fun updateStatus(bookId: String, status: ReadingStatus) {
        viewModelScope.launch {
            updateReadingStatusUseCase(bookId, status)
        }
    }
}