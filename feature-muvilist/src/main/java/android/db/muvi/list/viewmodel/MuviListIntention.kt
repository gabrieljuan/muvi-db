package android.db.muvi.list.viewmodel

import android.db.muvi.model.Muvi
import com.template.core.base.ActionResult
import com.template.core.base.ViewAction
import com.template.core.base.ViewState

data class MuviListViewState(
    val isLoading: Boolean = false,
    val muviList: List<Muvi> = emptyList(),
    val errorMessage: String = "",
): ViewState
sealed interface MuviListViewAction : ViewAction {
    object Init: MuviListViewAction
    data class OnFilterClick(val filterId: Int): MuviListViewAction
}

sealed interface MuviListActionResult : ActionResult {
    object ShowLoading: MuviListActionResult
    data class OnFetchMuviSuccess(val ticketList: List<Muvi>): MuviListActionResult
    data class OnFilterApplied(val ticketList: List<Muvi>): MuviListActionResult
}