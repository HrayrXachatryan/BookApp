package com.example.bookapp.presentation.search

import com.example.bookapp.domain.usecase.AddToLibraryUseCase
import com.example.bookapp.domain.usecase.SearchBooksUseCase
import com.example.bookapp.fake.FakeBookRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {

    private lateinit var viewModel: SearchViewModel
    private lateinit var fakeRepository: FakeBookRepository
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        fakeRepository = FakeBookRepository()
        viewModel = SearchViewModel(
            searchBooksUseCase = SearchBooksUseCase(fakeRepository),
            addToLibraryUseCase = AddToLibraryUseCase(fakeRepository)
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state is Idle`() {
        assertTrue(viewModel.uiState.value is SearchUiState.Idle)
    }

    @Test
    fun `searchBooks with valid query updates state to Success`() = runTest {
        viewModel.searchBooks("Clean Code")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is SearchUiState.Success)
        assertEquals(2, (state as SearchUiState.Success).books.size)
    }

    @Test
    fun `searchBooks with error updates state to Error`() = runTest {
        fakeRepository.shouldReturnError = true
        viewModel.searchBooks("Clean Code")
        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(viewModel.uiState.value is SearchUiState.Error)
    }

    @Test
    fun `searchBooks with blank query stays Idle`() = runTest {
        viewModel.searchBooks("")
        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(viewModel.uiState.value is SearchUiState.Idle)
    }
}