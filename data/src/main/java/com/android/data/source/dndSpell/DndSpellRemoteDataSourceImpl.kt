package com.android.data.source.dndSpell

import com.android.data.api.ApiCallHandler
import com.android.data.api.ApiResult
import com.android.data.api.DndSpellApi
import com.android.data.model.DndSpellDetailJson
import com.android.data.model.DndSpellListJson

class DndSpellRemoteDataSourceImpl(
    private val dndSpellApi: DndSpellApi,
    private val apiCallHandler: ApiCallHandler,
) : DndSpellRemoteDataSource {
    override suspend fun getSpells(): ApiResult<DndSpellListJson> =
        apiCallHandler.safeApiCall { dndSpellApi.getSpells() }

    override suspend fun getSpell(index: String): ApiResult<DndSpellDetailJson> =
        apiCallHandler.safeApiCall { dndSpellApi.getSpell(index) }
}
