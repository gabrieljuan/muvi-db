package android.db.muvi.list.viewmodel

import android.db.muvi.repository.MuviDbRepository
import androidx.lifecycle.LiveData
import com.template.core.base.ActionResult
import com.template.core.base.BaseViewModel
import javax.inject.Inject

class MuviListViewModel @Inject constructor(
    private val muviDbRepository: MuviDbRepository
): BaseViewModel<MuviListViewState, MuviListViewAction>(MuviListViewState()) {
    override fun renderViewState(result: ActionResult?): MuviListViewState {
        TODO("Not yet implemented")
    }

    override fun handleAction(action: MuviListViewAction): LiveData<ActionResult> {
        TODO("Not yet implemented")
    }

}