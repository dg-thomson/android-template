package com.android.data.api

import com.android.data.model.SpellsJson
import retrofit2.Response
import retrofit2.http.GET

interface SpellsApi {
    @GET(ENDPOINT)
    suspend fun getSpells(): Response<SpellsJson>

    companion object {
        const val BASE_URL = "https://www.dnd5eapi.co/"
        const val ENDPOINT = "api/2014/spells"
    }
}