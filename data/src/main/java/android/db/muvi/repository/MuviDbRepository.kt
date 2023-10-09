package android.db.muvi.repository

import android.db.muvi.core.model.DataResult
import android.db.muvi.model.Genre
import android.db.muvi.model.GenreList
import android.db.muvi.model.Muvi
import android.db.muvi.model.MuviList

interface MuviDbRepository {
    suspend fun fetchMuviList(genre: String) : DataResult<MuviList>

    suspend fun fetchMuviGenre(language: String) : DataResult<GenreList>
}
