package com.android.data.source.dndSpell

import com.android.data.api.ApiCallHandler
import com.android.data.api.ApiResult
import com.android.data.api.DndSpellApi
import com.android.data.model.DndSpellDetailJson

class DndSpellRemoteDataSourceImpl(
    private val dndSpellApi: DndSpellApi,
    private val apiCallHandler: ApiCallHandler,
) : DndSpellRemoteDataSource {
    override suspend fun getRandomSpell(): ApiResult<DndSpellDetailJson> {
        return when (val listResult = apiCallHandler.safeApiCall { dndSpellApi.getSpells() }) {
            is ApiResult.Success -> {
                val spells = listResult.data.results
                if (spells.isEmpty()) return ApiResult.ApiError.EmptyResponse
                apiCallHandler.safeApiCall { dndSpellApi.getSpell(spells.random().index) }
            }
            is ApiResult.ApiError -> listResult
        }
    }
}
