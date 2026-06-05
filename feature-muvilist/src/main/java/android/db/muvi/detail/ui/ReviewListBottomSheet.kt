@file:OptIn(ExperimentalMaterial3Api::class)

package android.db.muvi.detail.ui

import android.db.muvi.R
import android.db.muvi.model.Review
import android.db.muvi.ui.theme.AppColor
import android.db.muvi.ui.theme.AppTypography
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun ReviewListBottomSheet(
    modifier: Modifier = Modifier,
    sheetState: SheetState,
    reviewList: List<Review>,
) {
    if (sheetState.isVisible && reviewList.isNotEmpty()) {
        ModalBottomSheet(
            modifier = modifier,
            onDismissRequest = {},
            sheetState = sheetState,
            containerColor = Color.White,
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                item {
                    Text(
                        modifier = Modifier.padding(
                            horizontal = 16.dp,
                            vertical = 8.dp,
                        ),
                        text = stringResource(id = R.string.review_label),
                        style = AppTypography.titleLargeBold,
                        color = AppColor.mist100,
                    )
                }
                items(reviewList) {
                    Column(
                        modifier = Modifier.padding(
                            start = 16.dp,
                            end = 16.dp,
                            top = 8.dp,
                        )
                    ) {
                        Text(
                            modifier = Modifier.padding(
                                top = 8.dp,
                            ),
                            text = it.author,
                            style = AppTypography.titleSmallRegular,
                            color = AppColor.mist100,
                        )
                        Text(
                            modifier = Modifier.padding(
                                top = 8.dp,
                            ),
                            text = it.content,
                            style = AppTypography.contentSmallRegular,
                            color = AppColor.mist70,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Divider(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                        )
                    }
                }
            }
        }
    }
}