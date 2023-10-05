package android.db.muvi.datasource

import android.db.muvi.model.Muvi
import android.db.muvi.repository.MuviDbRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.android.Android
import io.ktor.client.request.get
import io.ktor.client.request.header

class MuviDbNetworkDatasource(
    private val httpClient: HttpClient = HttpClient(Android)
): MuviDbRepository {
    override suspend fun fetchMuviList(): List<Muvi> {
        return httpClient.get(urlString = "https://api.themoviedb.org/3/discover/movie").body()
    }

}