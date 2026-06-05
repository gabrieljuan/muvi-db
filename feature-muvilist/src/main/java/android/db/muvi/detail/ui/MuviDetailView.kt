@file:OptIn(ExperimentalMaterial3Api::class)

package android.db.muvi.detail.ui

import android.db.muvi.R
import android.db.muvi.detail.viewmodel.MuviDetailViewAction
import android.db.muvi.detail.viewmodel.MuviDetailViewModel
import android.db.muvi.detail.viewmodel.MuviDetailViewState
import android.db.muvi.model.Muvi
import android.db.muvi.model.MuviTrailer
import android.db.muvi.model.Review
import android.db.muvi.ui.theme.AppColor
import android.db.muvi.ui.theme.AppTypography
import android.db.muvi.ui.widget.AppBar
import android.db.muvi.ui.widget.LoadingState
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import kotlinx.coroutines.launch

@Composable
fun MuviDetailRoute(
    muvi: Muvi,
    navController: NavController,
    modifier: Modifier = Modifier,
) {
    val viewModel: MuviDetailViewModel = hiltViewModel()
    val viewState: MuviDetailViewState by viewModel.viewState.observeAsState(initial = MuviDetailViewState())

    LaunchedEffect(Unit) {
        viewModel.onAction(MuviDetailViewAction.Init(muvi))
    }

    MuviDetailScreen(
        modifier = modifier,
        muvi = viewState.muvi,
        trailer = viewState.trailer,
        reviewList = viewState.reviewList,
        isLoading = viewState.isLoading,
        onBackClick = {
            navController.navigateUp()
        }
    )
}

@Composable
private fun MuviDetailScreen(
    muvi: Muvi,
    trailer: MuviTrailer?,
    reviewList: List<Review>,
    isLoading: Boolean,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val coroutineScope = rememberCoroutineScope()
    val reviewListBottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    Scaffold(
        modifier = modifier,
        containerColor = AppColor.mist20,
        topBar = {
            AppBar(
                title = muvi.title,
                navigationIcon = R.drawable.ic_back,
                onClickNavigationIcon = onBackClick,
            )
        },
    ) {
        if (isLoading) {
            LoadingState(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(it)
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(it),
            ) {
                AsyncImage(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.778f),
                    model = muvi.fullBackdropURL,
                    contentDescription = "muvi backdrop",
                )
                Text(
                    modifier = Modifier.padding(
                        horizontal = 16.dp,
                        vertical = 8.dp,
                    ),
                    text = muvi.title,
                    style = AppTypography.titleMediumBold,
                    color = Color.Black,
                )
                Text(
                    modifier = Modifier.padding(
                        horizontal = 16.dp,
                    ),
                    text = muvi.releaseDate,
                    style = AppTypography.contentMediumRegular,
                    color = AppColor.mist80,
                )
                Text(
                    modifier = Modifier.padding(
                        start = 16.dp,
                        end = 16.dp,
                        top = 8.dp,
                    ),
                    text = "Rating : ${muvi.voteAverage} / 10",
                    style = AppTypography.contentMediumRegular,
                    color = AppColor.mist80,
                )
                Text(
                    modifier = Modifier.padding(
                        start = 16.dp,
                        end = 16.dp,
                        top = 8.dp,
                    ),
                    text = muvi.overview,
                    style = AppTypography.contentSmallRegular,
                    color = AppColor.mist100,
                )
                if (trailer != null) {
                    Text(
                        modifier = Modifier.padding(
                            start = 16.dp,
                            end = 16.dp,
                            top = 8.dp,
                        ),
                        text = stringResource(R.string.trailer_label),
                        style = AppTypography.contentSmallRegular,
                        color = AppColor.mist100,
                    )
                    YoutubePlayerView(
                        modifier = Modifier.padding(
                            start = 16.dp,
                            end = 16.dp,
                            top = 16.dp,
                        ),
                        videoId = trailer.key,
                    )
                }
                if (reviewList.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        onClick = { coroutineScope.launch { reviewListBottomSheetState.show() } }
                    ) {
                        Text(
                            text = stringResource(R.string.see_review_button),
                            style = AppTypography.contentMediumRegular,
                            color = AppColor.mist80,
                        )
                    }
                }
            }
        }
        ReviewListBottomSheet(
            sheetState = reviewListBottomSheetState,
            reviewList = reviewList,
        )
        BackHandler(onBack = onBackClick)
    }
}