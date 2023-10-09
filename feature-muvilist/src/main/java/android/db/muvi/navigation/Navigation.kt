package android.db.muvi.navigation

import android.db.muvi.genre.ui.GenreListRoute
import android.db.muvi.list.ui.MuviListRoute
import android.db.muvi.navigation.MuviListNavigationRoute.MUVI_GENRE_LIST_ROUTE
import android.db.muvi.navigation.MuviListNavigationRoute.MUVI_LIST_GENRE_ID_ARGS
import android.db.muvi.navigation.MuviListNavigationRoute.MUVI_LIST_NAV_GRAPH_ROUTE
import android.db.muvi.navigation.MuviListNavigationRoute.MUVI_LIST_ROUTE
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation


fun NavGraphBuilder.muviListNavGraph(navController: NavController) {
    navigation(
        startDestination = MUVI_GENRE_LIST_ROUTE,
        route = MUVI_LIST_NAV_GRAPH_ROUTE,
    ){
        composable(route = MUVI_GENRE_LIST_ROUTE) {
            GenreListRoute(navController = navController)
        }
        composable(route = MUVI_LIST_ROUTE) {backStackEntry ->
            val genreId = backStackEntry.arguments?.getString(MUVI_LIST_GENRE_ID_ARGS).orEmpty()
            MuviListRoute(genreId = genreId, navController = navController)
        }
    }
}
object MuviListNavigationRoute{
    const val MUVI_LIST_NAV_GRAPH_ROUTE = "muviListNavGraphRoute"
    const val MUVI_GENRE_LIST_ROUTE = "muviGenreListRoute"
    const val MUVI_LIST_ROUTE = "muviListRoute"
    const val MUVI_LIST_GENRE_ID_ARGS = "muviListGenreIdArgs"
    const val MUVI_DETAIL_ROUTE = "muviDetailRoute"
    const val MUVI_DETAIL_ID_ARGS = "muviDetailIdArgs"
}