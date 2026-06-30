package com.android.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SpellsJson(
    val count: Int,
    val results: List<SpellsResults>,
)
@JsonClass(generateAdapter = true)
class SpellsResults (
    val index: String,
    val name: String,
    val level: Int,
    val url: String
)
