package com.android.data.source.creditScore

import com.android.data.api.ApiCallHandler
import com.android.data.api.ApiResult
import com.android.data.api.SpellsApi
import com.android.data.model.SpellsJson

class SpellsListDataSourceImp(
    private val spellsApi: SpellsApi,
    private val apiCallHandler: ApiCallHandler,
) : SpellsListDataSource {
    override suspend fun getSpellsList(): ApiResult<SpellsJson> = apiCallHandler.safeApiCall { spellsApi.getSpells() }
}