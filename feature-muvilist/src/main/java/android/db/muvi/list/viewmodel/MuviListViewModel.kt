package android.db.muvi.list.viewmodel

import android.db.muvi.core.base.ActionResult
import android.db.muvi.core.base.BaseViewModel
import android.db.muvi.model.Muvi
import android.db.muvi.usecase.FetchMuviListUseCase
import android.db.muvi.usecase.FetchMuviListUseCaseResult
import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
@HiltViewModel
class MuviListViewModel @Inject constructor(
    private val fetchMuviListUseCase: FetchMuviListUseCase,
) : BaseViewModel<MuviListViewState, MuviListViewAction>(MuviListViewState()) {
    lateinit var muviList: List<Muvi>
    override fun renderViewState(result: ActionResult?): MuviListViewState =
        when (result) {
            MuviListActionResult.ShowLoading -> getCurrentViewState().copy(isLoading = true)
            is FetchMuviListUseCaseResult -> result.mapFetchMuviListResult()
            else -> getCurrentViewState()
        }

    override fun handleAction(action: MuviListViewAction): LiveData<ActionResult> =
        liveData(viewModelDispatcher) {
            when (action) {
                is MuviListViewAction.Init -> {
                    emit(MuviListActionResult.ShowLoading)
                    emit(fetchMuviListUseCase.getResult(FetchMuviListUseCase.Param(action.genre)))
                }

                is MuviListViewAction.OnMuviClick -> TODO()
            }
        }

    private fun FetchMuviListUseCaseResult.mapFetchMuviListResult(): MuviListViewState =
        when (this) {
            is FetchMuviListUseCaseResult.Success -> getCurrentViewState().copy(muviList = muviList)
            is FetchMuviListUseCaseResult.Failed -> getCurrentViewState().copy(errorMessage = "Failed to fetch muvi list")
            else -> getCurrentViewState()
        }

}
