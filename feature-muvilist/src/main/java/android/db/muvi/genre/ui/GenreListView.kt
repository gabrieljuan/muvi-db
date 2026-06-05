@file:OptIn(ExperimentalMaterial3Api::class)

package android.db.muvi.genre.ui

import android.db.muvi.R
import android.db.muvi.genre.viewmodel.GenreListViewAction
import android.db.muvi.genre.viewmodel.GenreListViewModel
import android.db.muvi.genre.viewmodel.GenreListViewState
import android.db.muvi.model.Genre
import android.db.muvi.navigation.MuviListNavigationRoute
import android.db.muvi.ui.navigation.navigate
import android.db.muvi.ui.theme.AppColor
import android.db.muvi.ui.widget.AppBar
import android.db.muvi.ui.widget.CustomSnackbarHost
import android.db.muvi.ui.widget.CustomSnackbarVisuals
import android.db.muvi.ui.widget.LoadingState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.os.bundleOf
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun GenreListRoute(
    navController: NavController,
    modifier: Modifier = Modifier,
) {
    val viewModel: GenreListViewModel = hiltViewModel()
    val viewState: GenreListViewState by viewModel.viewState.observeAsState(GenreListViewState())

    LaunchedEffect(Unit) {
        viewModel.onAction(GenreListViewAction.Init("en"))
    }

    GenreListScreen(
        modifier = modifier,
        genreList = viewState.genreList,
        errorMessage = viewState.errorMessage,
        isLoading = viewState.isLoading,
        onGenreClick = {
            val args = bundleOf(MuviListNavigationRoute.MUVI_LIST_GENRE_ARGS to it)
            navController.navigate(
                route = MuviListNavigationRoute.MUVI_LIST_ROUTE,
                args = args,
            )
        },
    )
}

@Composable
private fun GenreListScreen(
    genreList: List<Genre>,
    errorMessage: String,
    isLoading: Boolean,
    modifier: Modifier = Modifier,
    onGenreClick: (String) -> Unit,
    listState: LazyListState = rememberLazyListState(),
) {
    val snackBarHostState = remember { SnackbarHostState() }
    LaunchedEffect(errorMessage) {
        if (errorMessage.isNotEmpty()) {
            snackBarHostState.showSnackbar(
                CustomSnackbarVisuals(
                    message = errorMessage,
                    isError = true,
                )
            )
        }
    }
    Scaffold(
        modifier = modifier,
        containerColor = AppColor.mist20,
        topBar = {
            AppBar(
                title = stringResource(id = R.string.genre_list_title),
            )
        },
        snackbarHost = { CustomSnackbarHost(hostState = snackBarHostState) },
    ) {
        if (isLoading) {
            LoadingState(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(it)
            )
        } else {
            Box(
                modifier = Modifier.padding(it)
            ) {
                LazyColumn(
                    modifier = Modifier
                        .padding(vertical = 8.dp)
                        .fillMaxWidth(),
                    state = listState,
                ) {
                    items(items = genreList) { genre ->
                        GenreCardItem(
                            genreName = genre.name,
                            onCardClick = { onGenreClick(genre.id.toString()) },
                        )
                    }
                }
            }
        }
    }
}