package com.android.data.api

import com.android.data.model.DndSpellDetailJson
import com.android.data.model.DndSpellListJson
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface DndSpellApi {
    @GET("2014/spells")
    suspend fun getSpells(): Response<DndSpellListJson>

    @GET("2014/spells/{index}")
    suspend fun getSpell(@Path("index") index: String): Response<DndSpellDetailJson>

    companion object {
        const val BASE_URL = "https://www.dnd5eapi.co/api/"
    }
}
