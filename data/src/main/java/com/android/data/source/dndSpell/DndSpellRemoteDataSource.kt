package com.android.data.source.dndSpell

import com.android.data.api.ApiResult
import com.android.data.model.DndSpellDetailJson
import com.android.data.model.DndSpellListJson

interface DndSpellRemoteDataSource {
    suspend fun getSpells(): ApiResult<DndSpellListJson>
    suspend fun getSpell(index: String): ApiResult<DndSpellDetailJson>
}
