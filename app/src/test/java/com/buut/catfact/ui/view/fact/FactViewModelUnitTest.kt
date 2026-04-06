package com.buut.catfact.ui.view.fact

import com.buut.catfact.domain.repository.FakeFactRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.Assert.assertTrue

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
    }

    @Test
    fun `given repository returns data when loading then state is Success`() = runTest {
        // when
        val viewModel = FactViewModel(repository)
        advanceUntilIdle()

        // then
        val state = viewModel.state.value
        val success = state as FactUiState.Success
        assertTrue(success.fact.fact.isNotEmpty())
    }
}