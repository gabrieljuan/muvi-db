package android.db.muvi.testing

import android.db.muvi.core.base.BaseViewModel
import android.db.muvi.core.base.ViewState
import io.mockk.clearAllMocks
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before

abstract class BaseViewModelTest<VM : BaseViewModel<VS, *>, VS : ViewState> {

    protected val testScope = TestScope()

    private val testDispatcher = UnconfinedTestDispatcher(testScope.testScheduler)

    protected abstract val viewModel: VM

    @Before
    open fun setup() {
        Dispatchers.setMain(testDispatcher)
        clearAllMocks()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
}