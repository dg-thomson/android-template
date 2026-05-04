package com.android.data.source.dndSpell

import com.android.data.api.ApiResult
import com.android.data.model.DndSpellDetailJson

interface DndSpellRemoteDataSource {
    suspend fun getRandomSpell(): ApiResult<DndSpellDetailJson>
}
