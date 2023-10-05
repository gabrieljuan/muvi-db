package android.db.muvi.repository

import android.db.muvi.model.Muvi

interface MuviDbRepository {
    suspend fun fetchMuviList() : List<Muvi>
}