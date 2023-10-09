@file:OptIn(ExperimentalMaterial3Api::class)

package android.db.muvi.list.ui

import android.db.muvi.list.viewmodel.MuviListViewAction
import android.db.muvi.list.viewmodel.MuviListViewModel
import android.db.muvi.list.viewmodel.MuviListViewState
import android.db.muvi.model.Muvi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.template.core.ui.theme.AppColor
import com.template.core.ui.widget.AppBar

@Composable
fun MuviListRoute(
    genreId: String,
    navController: NavController,
    modifier: Modifier = Modifier,
) {
    val viewModel: MuviListViewModel = hiltViewModel()
    val viewState: MuviListViewState by viewModel.viewState.observeAsState(initial = MuviListViewState())

    LaunchedEffect(Unit) {
        viewModel.onAction(MuviListViewAction.Init(genreId))
    }

    MuviListScreen(
        modifier = modifier,
        muviList = viewState.muviList,
        onMuviClick = {
            viewModel.onAction(MuviListViewAction.OnMuviClick(it))
        },
    )
}

@Composable
private fun MuviListScreen(
    muviList: List<Muvi>,
    modifier: Modifier = Modifier,
    onMuviClick: (Long) -> Unit,
    listState: LazyListState = rememberLazyListState(),
) {
    Scaffold(
        containerColor = AppColor.mist20,
        topBar = {
            AppBar(
                title = "Muvi List",
            )
        }
    ) {
        Box(
            modifier = modifier.padding(it)
        ) {
            LazyColumn(
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .fillMaxWidth(),
                state = listState,
            ) {
                items(items = muviList) { muvi ->
                    MuviCardItem(
                        muviName = muvi.title,
                        muviReleaseDate = muvi.releaseDate,
                        muviPosterURL = muvi.fullPosterURL,
                        onCardClick = { onMuviClick(muvi.id) },
                    )
                }
            }
        }
    }
}