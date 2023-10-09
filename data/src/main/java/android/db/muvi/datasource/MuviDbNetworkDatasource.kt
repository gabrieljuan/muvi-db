package android.db.muvi.datasource

import android.db.muvi.constant.MuviDbApiQueryParam
import android.db.muvi.constant.MuviDbApiUrl
import android.db.muvi.core.model.DataResult
import android.db.muvi.model.Genre
import android.db.muvi.model.GenreList
import android.db.muvi.model.Muvi
import android.db.muvi.model.MuviList
import android.db.muvi.repository.MuviDbRepository
import android.db.muvi.util.tryGetDataCall
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.android.Android
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import javax.inject.Inject

class MuviDbNetworkDatasource @Inject constructor(
    private val httpClient: HttpClient
) : MuviDbRepository {
    override suspend fun fetchMuviList(genre: String): DataResult<MuviList> = tryGetDataCall {
        httpClient.get(urlString = MuviDbApiUrl.MUVI_DISCOVER_LIST_API_URL) {
            parameter(MuviDbApiQueryParam.MUVI_GENRE_LANGUAGE_ID, genre)
        }.body()
    }

    override suspend fun fetchMuviGenre(language: String): DataResult<GenreList> = tryGetDataCall {
            httpClient.get(urlString = MuviDbApiUrl.MUVI_GENRE_LIST_API_URL) {
                parameter(MuviDbApiQueryParam.MUVI_GENRE_LANGUAGE_ID, language)
            }.body()
        }
}
