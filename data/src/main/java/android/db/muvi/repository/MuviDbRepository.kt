package android.db.muvi.repository

import android.db.muvi.core.model.DataResult
import android.db.muvi.model.Genre
import android.db.muvi.model.Muvi

interface MuviDbRepository {
    suspend fun fetchMuviList(genre: String) : DataResult<List<Muvi>>

    suspend fun fetchMuviGenre(language: String) : DataResult<List<Genre>>
}
