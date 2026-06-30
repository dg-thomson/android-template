package com.android.data.source.creditScore

import com.android.data.api.ApiResult
import com.android.data.model.CreditScoreJson
import com.android.data.model.SpellsJson

interface SpellsListDataSource {
    suspend fun getSpellsList(): ApiResult<SpellsJson>
}