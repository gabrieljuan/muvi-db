package android.db.muvi.repository

import android.db.muvi.core.model.DataResult
import android.db.muvi.model.Muvi

interface MuviDbRepository {
    suspend fun fetchMuviList() : DataResult<List<Muvi>>
}
