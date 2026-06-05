package android.db.muvi.list

import android.db.muvi.list.viewmodel.MuviListViewAction
import android.db.muvi.list.viewmodel.MuviListViewModel
import android.db.muvi.list.viewmodel.MuviListViewState
import android.db.muvi.model.Muvi
import android.db.muvi.testing.BaseViewModelTest
import android.db.muvi.usecase.FetchMuviListUseCase
import android.db.muvi.usecase.FetchMuviListUseCaseResult
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test

class MuviListViewModelTest: BaseViewModelTest<MuviListViewModel, MuviListViewState>() {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private val fetchMuviUseCase: FetchMuviListUseCase = mockk()

    override val viewModel: MuviListViewModel = MuviListViewModel(fetchMuviUseCase)

    @Test
    fun `when action Init return success it should update the muvi list`() = runTest {
        // GIVEN
        val movieGenre = "action"
        val muviList = listOf<Muvi>(mockk())
        coEvery { fetchMuviUseCase.getResult(any()) } returns
                FetchMuviListUseCaseResult.Success(muviList)

        // WHEN
        viewModel.onAction(MuviListViewAction.Init(movieGenre))

        // THEN
        viewModel.viewState.value?.apply {
            assertEquals(muviList, this.muviList)
            assertFalse(isLoading)
        }
    }

    @Test
    fun `when action Init return network failure it should display error message`() = runTest {
        // GIVEN
        val movieGenre = "action"
        val muviList = listOf<Muvi>(mockk())
        coEvery { fetchMuviUseCase.getResult(any()) } returns
                FetchMuviListUseCaseResult.Failed

        // WHEN
        viewModel.onAction(MuviListViewAction.Init(movieGenre))

        // THEN
        viewModel.viewState.value?.apply {
            assertEquals(0, this.muviList.size)
            assertEquals("Failed to fetch muvi list", errorMessage)
            assertFalse(isLoading)
        }
    }

    @Test
    fun `when action LoadMore return success it append muvi list`() = runTest {
        // GIVEN
        val movieGenre = "action"
        val muviList = listOf<Muvi>(mockk())
        coEvery { fetchMuviUseCase.getResult(any()) } returns
                FetchMuviListUseCaseResult.Success(muviList)

        // WHEN
        viewModel.onAction(MuviListViewAction.Init("action"))
        viewModel.onAction(MuviListViewAction.LoadMore)

        // THEN
        viewModel.viewState.value?.apply {
            assertEquals(2, muviList.size)
        }
    }
}