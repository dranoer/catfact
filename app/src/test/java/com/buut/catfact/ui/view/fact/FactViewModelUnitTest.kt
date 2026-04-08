package com.buut.catfact.ui.view.fact

import com.buut.catfact.domain.repository.FakeFactRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class FactViewModelUnitTest {

    private lateinit var repository: FakeFactRepository
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
        repository = FakeFactRepository()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `given loading state initially when viewModel is created then state is Loading`() =
        runTest {
            // when
            val viewModel = FactViewModel(repository)

            // then
            val state = viewModel.state.value
            assertTrue(state is FactUiState.Loading)
        }

    @Test
    fun `given repository throw invalid exception when loading then state Error`() = runTest {
        // given
        repository.shouldThrowError = true

        // when
        val viewModel = FactViewModel(repository)
        advanceUntilIdle()

        // then
        val state = viewModel.state.value
        assertTrue(state is FactUiState.Error)
        assertEquals("Network Error", (state as FactUiState.Error).message)
    }

    @Test
    fun `given repository returns data when loading then state is Success`() = runTest {
        // when
        val viewModel = FactViewModel(repository)
        advanceUntilIdle()

        // then
        val state = viewModel.state.value
        assertTrue(state is FactUiState.Success)
        val success = state as FactUiState.Success
        assertTrue(success.fact.fact.isNotEmpty())
    }

    @Test
    fun `given a fact when saveFav is called then it is added to favs`() = runTest {
        // given
        val viewModel = FactViewModel(repository)
        advanceUntilIdle()

        // when
        viewModel.saveFav()
        advanceUntilIdle()

        // then
        val state = viewModel.state.value
        assertTrue((state as FactUiState.Success).fact.isFav == true)
        assertEquals(1, viewModel.favs.value.size)
    }

    @Test
    fun `given error state when getFact is called then it tries to load again`() = runTest {
        // given
        repository.shouldThrowError = true
        val viewModel = FactViewModel(repository)
        advanceUntilIdle()
        assertTrue(viewModel.state.value is FactUiState.Error)

        // when
        repository.shouldThrowError = false
        viewModel.getFact()
        advanceUntilIdle()

        // then
        assertTrue(viewModel.state.value is FactUiState.Success)
    }
}